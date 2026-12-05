/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.model.dao;

import jsoftware.com.jblue.model.dto.InstanceAuthDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;

/**
 *
 * @author juanp
 */
public class InstanceAuthDAO extends AbstractDAO {

    private static final long serialVersionUID = 1L;

    public InstanceAuthDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    public Optional<InstanceAuthDTO> getInstance(JDBConnection connection, String uuid) throws SQLException {
        Optional<InstanceAuthDTO> res = Optional.empty();
        String query = """
                    SELECT 
                        *
                    FROM 
                        sys_instance_auth 
                    WHERE 
                        status = 1 
                        AND uuid = ?
                        AND INSTR(db_user, SUBSTRING_INDEX(CURRENT_USER(), '@', 1)) > 0;
                   """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query);) {
            ps.setString(1, uuid);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    InstanceAuthDTO o = get(rs);
                    res = Optional.of(o);
                }
            }
        }
        return res;
    }

    private InstanceAuthDTO get(ResultSet rs) throws SQLException {
        InstanceAuthDTO dto = new InstanceAuthDTO();
        dto.setId(rs.getInt("id"));
        dto.setUuid(rs.getString("uuid"));
        dto.setCommittee_id(rs.getInt("committee_id"));
        dto.setOffice_id(rs.getInt("office_id"));
        dto.setColony_id(rs.getInt("colony_id"));
        dto.setMunicipality_id(rs.getInt("municipality_id"));
        dto.setState_id(rs.getInt("state_id"));
        dto.setOffice_sys_name(rs.getString("office_sys_name"));
        dto.setMaster_user(rs.getString("master_user"));
        dto.setPassword_user(rs.getString("password_user"));
        dto.setOwner_id(rs.getInt("owner_id"));
        dto.setOwner_name(rs.getString("owner_name"));
        dto.setEmployee_default(rs.getInt("employee_default"));
        dto.setName_employee_default(rs.getString("name_employee_default"));
        dto.setDb_user(rs.getString("db_user"));
        dto.setEmployee_id(rs.getInt("employee_id"));
        dto.setLast_employee_update(rs.getInt("last_employee_update"));
        dto.setStatus(rs.getInt("status"));

        Timestamp a = rs.getTimestamp("date_update");
        dto.setDate_update(a == null ? null : a.toLocalDateTime());

        Timestamp b = rs.getTimestamp("date_register");
        dto.setDate_register(b == null ? null : b.toLocalDateTime());

        Timestamp c = rs.getTimestamp("date_end");
        dto.setDate_end(c == null ? null : c.toLocalDateTime());
        return dto;
    }
}
