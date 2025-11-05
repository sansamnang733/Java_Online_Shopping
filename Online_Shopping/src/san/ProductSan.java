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
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ProductSan {

    Connection con = MyConnection.getConnection();
    PreparedStatement ps;
    Statement st;
    ResultSet rs;

    //get Product table max row
    public int getMaxRow() {
        int row = 0;
        try {
            st = con.createStatement();
            rs = st.executeQuery("select  max(pid)  from  product");
            while (rs.next()) {
                row = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return row + 1;
    }

    public int countCategories() {
        int total = 0;
        try {
            st = con.createStatement();
            rs = st.executeQuery("select  count(*)  as   'total'   from   category");
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return total;
    }

    public String[] getCat() {
        String[] categories = new String[countCategories()];
        try {
            st = con.createStatement();
            rs = st.executeQuery("select * from category");
            int i = 0;
            while (rs.next()) {
                categories[i] = rs.getString(2);
                i++;
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return categories;
    }

    //check product id is exists
    public boolean isIDExist(int pid) {
        try {
            ps = con.prepareStatement("select * from product where pid=?");
            ps.setInt(1, pid);
            rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //check product and Cateogry  existed
    public boolean isProCatExist(String pro, String cid) {
        try {
            ps = con.prepareStatement("select * from product where pname = ? and cid = ?");
            ps.setString(1, pro);
            ps.setString(2, cid);
            rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //insert data into product table
    public void insert(int pid, String pname, int cid, int pqty, double pprice) {
        String sql = "insert into product values(?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, pid);
            ps.setString(2, pname);
            ps.setInt(3, cid);
            ps.setInt(4, pqty);
            ps.setDouble(5, pprice);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Product added successfully");
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // update product data
    public void update(int pid, String pname, int cid, int pqty, double pprice) {
        String sql = "update product set pname=?,  cid=?   pqty=?, pprice=?, where pid=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, pid);
            ps.setString(2, pname);
            ps.setInt(3, cid);
            ps.setInt(4, pqty);
            ps.setDouble(5, pprice);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Product successfully updated");
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // delete product
    public void delete(int pid) {
        int x = JOptionPane.showConfirmDialog(null, "Are you sure to delete this category?", "Delete Category", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        if (x == JOptionPane.OK_OPTION) {
            try {
                ps = con.prepareStatement("delete from category where pid=?");
                ps.setInt(1, pid);
                if (ps.executeUpdate() > 0) {
                    JOptionPane.showMessageDialog(null, "Product deleted");
                }
            } catch (SQLException ex) {
                Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    //get product data
    public void getProductsValue(JTable table, String search) {
        String sql = "select * from product where concat (pid, pname, cid ) like ? order by pid desc";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + search + "%");
            rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[5];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getInt(4);
                row[4] = rs.getDouble(5);
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductSan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
