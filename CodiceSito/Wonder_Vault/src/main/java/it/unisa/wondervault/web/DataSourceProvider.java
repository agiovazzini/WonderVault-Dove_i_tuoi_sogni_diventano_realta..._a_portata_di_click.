package it.unisa.wondervault.web;

import javax.sql.DataSource;

/**
 * Holder del DataSource dell'applicazione, impostato dal ServletContextListener
 * in fase di avvio leggendo la configurazione esterna.
 */
public class DataSourceProvider {

    private static DataSource dataSource;

    private DataSourceProvider() {
    }

    public static DataSource getDataSource() {
        if (dataSource == null) {
            throw new IllegalStateException("DataSource non inizializzato: il ServletContextListener non è stato eseguito");
        }
        return dataSource;
    }

    public static void setDataSource(DataSource ds) {
        dataSource = ds;
    }
}
