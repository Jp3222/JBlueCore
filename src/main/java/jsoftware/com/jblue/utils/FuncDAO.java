/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.utils;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author juanp
 */
public class FuncDAO {

    public static void setIntNull(PreparedStatement ps, int index, int value) throws SQLException {
        if (ConstValues.INT_NULL == value) {
            ps.setNull(index, Types.INTEGER);
        } else {
            ps.setInt(index, value);
        }
    }

    public static void setStringNull(PreparedStatement ps, int index, String value) throws SQLException {
        if (value == null || value.isEmpty() || value.isBlank()) {
            ps.setNull(index, Types.VARCHAR);
        } else {
            ps.setString(index, value);
        }
    }

    public static void setBigDecimalNull(PreparedStatement ps, int index, BigDecimal value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.DECIMAL);
        } else {
            ps.setBigDecimal(index, value);
        }
    }

    public static void setDateNull(PreparedStatement ps, int index, LocalDate value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.DATE);
        } else {
            ps.setDate(index, Date.valueOf(value));
        }
    }

    public static void setTimestampOrNull(PreparedStatement pstmt, int index, LocalDateTime value) throws SQLException {
        if (value != null) {
            pstmt.setTimestamp(index, Timestamp.valueOf(value));
        } else {
            pstmt.setNull(index, Types.TIMESTAMP);
        }
    }

    public static LocalDateTime getLocalDateTime(Timestamp timestamp) {
        return timestamp != null ? timestamp.toLocalDateTime() : null;
    }
}
