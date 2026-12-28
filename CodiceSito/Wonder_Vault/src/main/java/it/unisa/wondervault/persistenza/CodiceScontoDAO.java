package it.unisa.wondervault.persistenza;

import it.unisa.wondervault.bean.CodiceSconto;
import it.unisa.wondervault.bean.TipoSconto;
import it.unisa.wondervault.web.DataSourceProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

/** Accesso a CODICE_SCONTO. Solo PreparedStatement. */
public class CodiceScontoDAO {

    public CodiceSconto trovaPerCodice(String codice) throws PersistenzaException {
        String sql = "SELECT id_codice, codice, tipo, valore, data_scadenza, attivo FROM CODICE_SCONTO WHERE codice=?";
        try (Connection conn = DataSourceProvider.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codice);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    CodiceSconto cs = new CodiceSconto();
                    cs.setId(rs.getInt("id_codice"));
                    cs.setCodice(rs.getString("codice"));
                    cs.setTipo(TipoSconto.valueOf(rs.getString("tipo")));
                    cs.setValore(rs.getBigDecimal("valore"));
                    cs.setDataScadenza(rs.getDate("data_scadenza").toLocalDate());
                    cs.setAttivo(rs.getBoolean("attivo"));
                    return cs;
                }
            }
        } catch (SQLException e) {
            throw new PersistenzaException("Errore trovaPerCodice: " + e.getMessage(), e);
        }
        return null;
    }
}
