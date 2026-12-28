package it.unisa.wondervault.web;

import it.unisa.wondervault.esterni.EmailServiceSimulato;
import it.unisa.wondervault.esterni.PagamentoSimulato;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * ServletContextListener: all'avvio legge la configurazione esterna, crea il
 * DataSource (pool), verifica la connessione al database, carica i parametri
 * applicativi e registra i servizi esterni. Se il database non è
 * raggiungibile, l'applicazione parte comunque e mostra una pagina 503.
 */
@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        var ctx = sce.getServletContext();
        AppConfig config = AppConfig.getInstance();
        ctx.setAttribute("appConfig", config);

        // Registra servizi esterni (Bridge/Adapter)
        PagamentoSimulato pagamento = new PagamentoSimulato();
        pagamento.setNonDisponibile(config.isPagamentoNonDisponibile());
        ctx.setAttribute("pagamentoBoundary", pagamento);

        EmailServiceSimulato email = new EmailServiceSimulato();
        ctx.setAttribute("emailService", email);

        // DataSource via JNDI (configurato in META-INF/context.xml)
        boolean dbOk = false;
        try {
            InitialContext initCtx = new InitialContext();
            DataSource ds = (DataSource) initCtx.lookup("java:comp/env/jdbc/wondervault_db");
            DataSourceProvider.setDataSource(ds);
            try (Connection conn = ds.getConnection()) {
                dbOk = conn.isValid(5);
            }
        } catch (Exception e) {
            ctx.setAttribute("dbErrore", e.getMessage());
            // Fallback: DataSource diretto leggendo da AppConfig
            try {
                com.mysql.cj.jdbc.MysqlDataSource mds = new com.mysql.cj.jdbc.MysqlDataSource();
                mds.setUrl(config.getDbUrl());
                mds.setUser(config.getDbUser());
                mds.setPassword(config.getDbPassword());
                DataSourceProvider.setDataSource(mds);
                try (Connection conn = mds.getConnection()) {
                    dbOk = conn.isValid(5);
                }
            } catch (Exception ex) {
                ctx.setAttribute("dbErroreFallback", ex.getMessage());
            }
        }
        ctx.setAttribute("dbDisponibile", dbOk);

        // Parametri applicativi visibili alle JSP
        ctx.setAttribute("sogliaSpedizione", config.getSogliaSpedizione());
        ctx.setAttribute("costoSpedizione", config.getCostoSpedizione());
        ctx.setAttribute("cartellaImmagini", config.getCartellaImmagini());

        System.out.println("[WonderVault] Avvenuto avvio. DB disponibile: " + dbOk);
        if (!dbOk) {
            System.out.println("[WonderVault] ATTENZIONE: database non raggiungibile. Verrà mostrata la pagina 503.");
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("[WonderVault] Shutdown dell'applicazione.");
    }
}
