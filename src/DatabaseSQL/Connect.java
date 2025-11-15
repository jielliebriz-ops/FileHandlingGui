package DatabaseSQL;

import java.sql.Connection;
import javax.swing.JOptionPane;

public class Connect {
    public static void main(String[] args) {
        Connection con = DBconnect.connect();
        if (con != null) {
            JOptionPane.showMessageDialog(null, "Database connected successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Database connection failed!");
        }
    }
}








