/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package config;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static sun.security.jgss.GSSUtil.login;

/**
 *
 * @author bryan
 */
public class session {
    private static int userId;
    private static String email;
    private static String role;
    private static String status;
    private static String fullname;
    private static int guest_id;  // only assign if you have guest id to set
    private static String username;
   public static int sessionTotalGuests = 0;
   public static double sessionTotalRevenue = 0.0;
    public static int currentCashierId;
    public static String currentCashierName;

    public static void setSession(int id, String userFullname, String userEmail, String userRole, String userStatus) {
        userId = id;
        fullname = userFullname;
        email = userEmail;
        role = userRole;
        status = userStatus;
        // guest_id = ??? only if you have guest id to set
    }

    public static int getUserId() {
        return userId;
    }

    public static String getFullname() {
        return fullname != null ? fullname : "";
    }

    public static String getEmail() {
        return email;
    }

    public static String getRole() {
        return role;
    }

    public static String getStatus() {
        return status;
    }

    public static String getUsername() {
        return username;
    }

    public static int getGuestID() {
        return guest_id;
    }

    public static boolean isLoggedIn() {
        return userId != 0;
    }

    public static void clearSession() {
        userId = 0;
        email = null;
        role = null;
        status = null;
        fullname = null;
        username = null;
        guest_id = 0;
      
    }

   
    
    public static boolean requireLogin(JFrame currentForm) {
    if (!isLoggedIn()) {
        JOptionPane.showMessageDialog(currentForm, "Please log in first!");
        new login().setVisible(true);
        currentForm.dispose();
        return false;
    }
    return true;
}
}
     
     

     
  
  
   



