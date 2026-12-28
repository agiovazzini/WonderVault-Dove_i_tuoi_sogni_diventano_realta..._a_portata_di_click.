package it.unisa.wondervault.web;

import it.unisa.wondervault.eccezioni.WonderVaultException.PersistenzaException;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Transazione di persistenza (livello SS8). Incapsula una connessione JDBC
 * con autoCommit disabilitato. Metodi: inizia(), commit(), rollback().
 * Dopo commit o rollback la transazione non è più aperta.
 */
public class Transazione {

    private final Connection conn;
    private boolean aperta = false;

    private Transazione(Connection conn) {
        this.conn = conn;
    }

    public static Transazione inizia() throws PersistenzaException {
        try {
            Connection conn = DataSourceProvider.getDataSource().getConnection();
            conn.setAutoCommit(false);
            Transazione tx = new Transazione(conn);
            tx.aperta = true;
            return tx;
        } catch (SQLException e) {
            throw new PersistenzaException("Impossibile aprire la transazione: " + e.getMessage(), e);
        }
    }

    public boolean isAperta() {
        return aperta;
    }

    public Connection getConnection() {
        return conn;
    }

    public void commit() throws PersistenzaException {
        if (!aperta) {
            throw new IllegalStateException("Transazione non aperta");
        }
        try {
            conn.commit();
        } catch (SQLException e) {
            throw new PersistenzaException("Errore durante il commit: " + e.getMessage(), e);
        } finally {
            aperta = false;
            chiudi();
        }
    }

    public void rollback() throws PersistenzaException {
        if (!aperta) {
            return;
        }
        try {
            conn.rollback();
        } catch (SQLException e) {
            throw new PersistenzaException("Errore durante il rollback: " + e.getMessage(), e);
        } finally {
            aperta = false;
            chiudi();
        }
    }

    private void chiudi() {
        try {
            conn.close();
        } catch (SQLException e) {
            // ignore
        }
    }
}
