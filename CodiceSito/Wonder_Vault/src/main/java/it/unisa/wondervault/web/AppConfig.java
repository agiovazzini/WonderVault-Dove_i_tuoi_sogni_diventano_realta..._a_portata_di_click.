package it.unisa.wondervault.web;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Properties;

/**
 * Lettura della configurazione esterna (file properties sul classpath).
 * Parametri: connessione DB, soglia/costo spedizione, cartella immagini,
 * SMTP, modalità pagamento non disponibile.
 */
public class AppConfig {

    private final Properties props = new Properties();

    private static AppConfig instance;

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    private AppConfig() {
        try (InputStream is = AppConfig.class.getResourceAsStream("/wondervault.properties")) {
            if (is != null) props.load(is);
        } catch (IOException ignored) {
        }
    }

    public String get(String key, String def) {
        String v = props.getProperty(key);
        return v != null ? v : def;
    }

    public BigDecimal getBigDecimal(String key, BigDecimal def) {
        try {
            return new BigDecimal(get(key, def == null ? "0" : def.toString()));
        } catch (Exception e) {
            return def;
        }
    }

    public boolean getBoolean(String key, boolean def) {
        return Boolean.parseBoolean(get(key, Boolean.toString(def)));
    }

    public String getDbUrl() { return get("db.url", "jdbc:mysql://localhost:3306/wondervault_db"); }
    public String getDbUser() { return get("db.user", "root"); }
    public String getDbPassword() { return get("db.password", "ROOT"); }
    public BigDecimal getSogliaSpedizione() { return getBigDecimal("soglia.spedizione", new BigDecimal("50.00")); }
    public BigDecimal getCostoSpedizione() { return getBigDecimal("costo.spedizione", new BigDecimal("5.90")); }
    public String getCartellaImmagini() { return get("cartella.immagini", "WebContent/images/prodotti"); }
    public boolean isPagamentoNonDisponibile() { return getBoolean("pagamento.non.disponibile", false); }
}
