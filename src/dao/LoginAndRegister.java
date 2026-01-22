package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import ddo.user;

public class LoginAndRegister {

    public void register(user u) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/user";
        String uname = "root";
        String pwd = "root";

        Connection con = DriverManager.getConnection(url, uname, pwd);

        String sql =
            "INSERT INTO users(user_name, user_email, password, gender) VALUES (?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, u.getUser_name());
        ps.setString(2, u.getUser_email());
        ps.setString(3, u.getPassword());
        ps.setString(4, String.valueOf(u.getGender()));

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("User Registered Successfully");
        } else {
            System.out.println("Registration Failed");
        }

        con.close();
    }
}
