package vn.yourorg.worker.server.dao;

import vn.yourorg.worker.common.model.Worker;
import java.sql.*;
import java.util.*;

public class WorkerDao {
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL JDBC driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private final String url = "jdbc:mysql://localhost:3306/workerdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private final String user = "root";
    private final String pass = "123456";

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    public Long insert(Worker w) throws SQLException {
        String sql = "INSERT INTO workers(full_name, yob, province_code, salary) VALUES (?,?,?,?)";
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, w.getFullName());
            ps.setInt(2, w.getYob());
            ps.setString(3, w.getProvinceCode());
            ps.setDouble(4, w.getSalary());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getLong(1);
            }
        }
        return null;
    }

    public List<Worker> search(String province, Integer fromY, Integer toY, Double minS, Double maxS) throws SQLException {
        StringBuilder sb = new StringBuilder("SELECT * FROM workers WHERE 1=1");
        List<Object> params = new ArrayList<>();
        if (province != null && !province.trim().isEmpty()) { sb.append(" AND province_code=?"); params.add(province); }
        if (fromY != null) { sb.append(" AND yob>=?"); params.add(fromY); }
        if (toY != null)   { sb.append(" AND yob<=?"); params.add(toY); }
        if (minS != null)  { sb.append(" AND salary>=?"); params.add(minS); }
        if (maxS != null)  { sb.append(" AND salary<=?"); params.add(maxS); }

        try (Connection c = getConn(); PreparedStatement ps = c.prepareStatement(sb.toString())) {
            for (int i = 0; i < params.size(); i++) ps.setObject(i+1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                List<Worker> list = new ArrayList<>();
                while (rs.next()) {
                    Worker w = new Worker();
                    w.setId(rs.getLong("id"));
                    w.setFullName(rs.getString("full_name"));
                    w.setYob(rs.getInt("yob"));
                    w.setProvinceCode(rs.getString("province_code"));
                    w.setSalary(rs.getDouble("salary"));
                    list.add(w);
                }
                return list;
            }
        }
    }

    public boolean update(Worker w) throws SQLException {
        String sql = "UPDATE workers SET full_name=?, yob=?, province_code=?, salary=? WHERE id=?";
        try (Connection c = getConn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, w.getFullName());
            ps.setInt(2, w.getYob());
            ps.setString(3, w.getProvinceCode());
            ps.setDouble(4, w.getSalary());
            ps.setLong(5, w.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(Long id) throws SQLException {
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement("DELETE FROM workers WHERE id=?")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}