package quanlythuvien;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class KetNoiSQL {
    public static Connection layKetNoiSach() {
        Connection ketNoi = null;
        String url = "jdbc:sqlserver://localhost:1433;databaseName=QLSACH;encrypt=true;trustServerCertificate=true;";
        String userName = "sa";
        String password = "123";
        
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            ketNoi = DriverManager.getConnection(url, userName, password);
            System.out.println("Ket noi CSDL SACH thanh cong");
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Khong the ket noi den CSDL SACH");
        }
        
        return ketNoi;
    }
    
    public static Connection layKetNoiHocVien() {
        Connection ketNoi = null;
        String url = "jdbc:sqlserver://localhost:1433;databaseName=QLHOCVIEN;encrypt=true;trustServerCertificate=true;";
        String userName = "sa";
        String password = "123";
        
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            ketNoi = DriverManager.getConnection(url, userName, password);
            System.out.println("Ket noi CSDL HOCVIEN thanh cong");
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Khong the ket noi den CSDL HOCVIEN");
        }
        
        return ketNoi;
    }
    
    public static void main(String[] args) {
        layKetNoiSach();
        layKetNoiHocVien();
    }
}

