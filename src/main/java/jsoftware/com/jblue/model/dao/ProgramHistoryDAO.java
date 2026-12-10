/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import jsoftware.com.jblue.model.dto.ProgramHistoryDTO;
import jsoftware.com.jblue.model.exp.imp.CorruptInsertionException;
import jsoftware.com.jblue.model.exp.imp.KeyNotGenerateException;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;

/**
 *
 * @author juanp
 */
public class ProgramHistoryDAO extends AbstractDAO {

    public ProgramHistoryDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    public boolean insert(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 1);
    }

    public boolean update(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 2);
    }

    public boolean select(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 4);
    }

    public boolean exports(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 5);
    }

    public boolean imports(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 6);
    }

    public boolean login(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 7);
    }

    public boolean logout(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 8);
    }

    public boolean delete(JDBConnection connection, ProgramHistoryDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        return insert(connection, dto, 9);
    }

    private boolean insert(JDBConnection connection, ProgramHistoryDTO dto, int type_mov) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        boolean res;
        String query = """
                       INSERT INTO hys_program_history 
                       (transaction_id, type_mov, affected_table, enty_id, description, db_user, committee_id, office_id, employee_id) 
                       VALUES(?,?,?,?,?,USER(),?,?,?)
                       """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            if (dto.getTransaction_id() != -1) {
                ps.setInt(1, dto.getTransaction_id());
            } else {
                ps.setNull(1, Types.INTEGER);
            }
            ps.setInt(2, type_mov);
            ps.setInt(3, dto.getAffected_table());
            ps.setInt(4, dto.getEnty_id());
            ps.setString(5, dto.getDescription());
            ps.setInt(6, dto.getCommittee_id());
            ps.setInt(7, dto.getOffice_id());
            ps.setInt(8, dto.getEmployee_id());
            res = ps.executeUpdate() == 1;
            if (!res) {
                throw new CorruptInsertionException();
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                res = rs.next();
                if (!res) {
                    throw new KeyNotGenerateException();
                }
                dto.setId(rs.getInt(1));
                res = true;
            }
        }
        return res;
    }

    /**
     * Obtiene el nombre del usuario autenticado actualmente en la sesión de
     * base de datos. Ejecuta la función nativa {@code SELECT CURRENT_USER()}
     * sobre la conexión activa.
     *
     * @param connection Enlace a la conexión de base de datos activa.
     * @return El nombre del usuario de la BD (ej.
     * {@code "user_jblue@localhost"}) o {@code "UNKNOWN"} si ocurre un error.
     */
    public String getCurrentDBUser(JDBConnection connection) throws SQLException {
        if (connection == null) {
            return null;
        }
        String sql = "SELECT CURRENT_USER()";
        try (PreparedStatement ps = connection.getNewPreparedStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String dbUser = rs.getString(1);
                return (dbUser != null && !dbUser.isBlank()) ? dbUser : "UNKNOWN";
            }
        }
        return null;
    }

    public int getCount(JDBConnection connection) throws SQLException {
        int res = 0;
        String query = """
                            SELECT COUNT(*) FROM vwh_program_history
                       """;
        DefaultTableModel model;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query); ResultSet rs = ps.executeQuery();) {
            if (rs.next()) {
                res = rs.getInt(1);
            }
        }
        return res;

    }

    public int getSearchCount(JDBConnection connection, int min, int max) throws SQLException {
        int res = 0;
        String query = """
                            SELECT COUNT(*) FROM vwh_program_history WHERE id BETWEEN ? AND ?
                       """;
        DefaultTableModel model;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query);) {
            ps.setInt(1, min);
            ps.setInt(2, max);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    res = rs.getInt(1);
                }
            }
        }
        return res;

    }

    public DefaultTableModel getModel(JDBConnection connection, int min, int max) throws SQLException {
        String query = """
                            SELECT ID, ID_TRANSACCIONAL, TIPO_MOV, MOVIMIENTO, EMPLEADO, FECHA_REGISTRO FROM vwh_program_history WHERE id BETWEEN ? AND ?
                       """;
        DefaultTableModel model;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query);) {
            ps.setInt(1, min);
            ps.setInt(2, max);
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                model = new DefaultTableModel();
                int size = md.getColumnCount();
                String aux[] = new String[size];
                for (int i = 0; i < md.getColumnCount(); i++) {
                    model.addColumn(md.getColumnLabel(i + 1));
                    aux[i] = md.getColumnLabel(i + 1);
                }
                while (rs.next()) {
                    List<String> v = new ArrayList<>(size);
                    for (String i : aux) {
                        v.add(rs.getString(i));
                    }
                    model.addRow(v.toArray(Object[]::new));
                }
            }
        }
        return model;
    }
}
