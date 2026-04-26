/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.vendor.inventory;
import com.vendor.inventory.ui.ViewProductsFrame;
import com.vendor.inventory.ui.HomeFrame;
/**
 *
 * @author Sudha Kumari
 */
import com.vendor.inventory.db.DBConnection;
import com.vendor.inventory.ui.AddProductFrame;
import java.sql.Connection;

public class Main {
   public static void main(String[] args) {
    new HomeFrame().setVisible(true);
}
}
