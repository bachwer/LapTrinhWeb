package vn.yourorg.worker.server.dao;

import vn.yourorg.worker.common.model.Province;
import java.sql.*; import java.util.*;

public class ProvinceDao {
    private final String url="jdbc:mysql://localhost:3306/workerdb";
    private final String user="root"; private final String pass="123456";
    private Connection getConn() throws SQLException { return DriverManager.getConnection(url, user, pass); }

    public List<Province> findAll() throws SQLException {
        try(Connection c=getConn();
            PreparedStatement ps=c.prepareStatement("SELECT code,name FROM provinces ORDER BY name");
            ResultSet rs=ps.executeQuery()){
            List<Province> list=new ArrayList<>();
            while(rs.next()){
                Province p=new Province();
                p.setCode(rs.getString("code")); p.setName(rs.getString("name"));
                list.add(p);
            }
            return list;
        }
    }
}