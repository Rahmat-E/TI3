package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class table {

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            st = con.createStatement();
//            st.executeUpdate("create table appuser(appuser_pk int AUTO_INCREMENT primary key,userRole varchar(50),nama varchar(200),mobilenumber varchar(50),email varchar(200),password varchar(50),address varchar(200),status varchar(50))");
//            st.executeUpdate("insert into appuser (userRole,nama,mobilenumber,email,password,address,status) values ('Admin', 'Admin', '123456', 'Admin@testemail.com', 'admin', 'Indonesia', 'Active')");
//            st.executeUpdate("create table category(category_pk int AUTO_INCREMENT primary key, nama varchar(200))");
//            st.executeUpdate("create table product(product_pk int AUTO_INCREMENT primary key, nama varchar(200), quantity int, price int, deskripsi varchar(500),category_fk int)");
//            st.executeUpdate("create table customer(customer_pk int AUTO_INCREMENT primary key, nama varchar(200), MobileNumber varchar(50), email varchar(200))");
            st.executeUpdate("create table orderDetail(order_pk int AUTO_INCREMENT primary key, orderId varchar(200), customer_fk int, orderDate varchar(200), totalpaid int)");
            JOptionPane.showConfirmDialog(null, "table berasil dibuat");
        } catch (Exception e) {
            JOptionPane.showConfirmDialog(null, e);
        } finally {
            try {
                con.close();
                st.close();
            } catch (Exception e) {
            }
        }
    }
}
