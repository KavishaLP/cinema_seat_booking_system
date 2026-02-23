/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cinemaseatbooking;

import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class Update_Delete_Class {

    static void updateData(String Query, String msg) {
        Connection con = null;
        Statement st = null;

        try {
            con = DatabaseConnection.getCon();
            st = con.createStatement();
            st.executeUpdate(Query);
            if (!msg.equals("")) {
                JOptionPane.showMessageDialog(null, msg);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, msg);
        } finally {
            try {
            } catch (Exception e) {
            }
        }
    }

}
