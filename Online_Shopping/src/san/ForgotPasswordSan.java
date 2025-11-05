package san;

import connection.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import user.ForgotPassword;

public class ForgotPasswordSan {

    Connection con = MyConnection.getConnection();
    PreparedStatement ps;
    Statement st;
    ResultSet rs;

    public boolean isEmailExist(String email) {
        try {
            ps = con.prepareStatement("select * from user where uemail = ?");
            ps.setString(1, email);
            rs = ps.executeQuery();
            if (rs.next()) {
                ForgotPassword.txtSecuirtyQuestion.setText(rs.getString(6));
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Email  address  doesn't  exists");
            }
        } catch (SQLException ex) {
            Logger.getLogger(ForgotPasswordSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public boolean getAns(String email, String newAns) {
        try {
            ps = con.prepareStatement("select * from user where uemail = ?");
            ps.setString(1, email);
            rs = ps.executeQuery();
            if (rs.next()) {
                String oldAns = rs.getString(7);
                if (newAns.equals(oldAns)) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Security  answer didn't match");
                    return false;
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(ForgotPasswordSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //set new password
    public void setPassword(String email, String password) {
        String sql = "update use set password = ? where uemail = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Password successfully updated");
            }
        } catch (SQLException ex) {
            Logger.getLogger(ForgotPasswordSan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
