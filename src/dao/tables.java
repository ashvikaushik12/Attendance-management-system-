/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
public class tables {
    public static void main(String[] args)
    {
        Connection con=null;
        Statement st=null;
        try
        {
            con=ConnectionProvider.getCon();
            st=con.createStatement();
            if(!tableExists(st,"userdetails"))
            {
              st.executeUpdate("CREATE TABLE userdetails ("
        + "id INT AUTO_INCREMENT PRIMARY KEY, "
        + "name VARCHAR(255) NOT NULL, "
        + "gender VARCHAR(50) NOT NULL, "
        + "email VARCHAR(255) NOT NULL, "
        + "contact VARCHAR(20) NOT NULL, "
        + "address VARCHAR(500), "
        + "state VARCHAR(100), "
        + "country VARCHAR(100), "
        + "uniqueregid VARCHAR(100) NOT NULL, "
        + "imagename VARCHAR(100))");

                
            }
            if(!tableExists(st,"userattendance"))
            {
                st.executeUpdate("CREATE TABLE userattendance(userid int not null,date DATE not null, checkin datetime,checkout datetime,workduration varchar(100));");
            }
            JOptionPane.showMessageDialog(null,"Tables Checked/Created Successfully");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,e);
        }
        finally
        {
            try
            {
                if(con!=null)
                {
                    con.close();
                }
                if(st!=null)
                {
                    st.close();
                }
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
    }
    private static boolean tableExists(Statement st,String tableName) throws Exception
    {
        ResultSet rs=st.executeQuery("SHOW TABLES LIKE '"+tableName+"'");
        return rs.next();
    }
}
