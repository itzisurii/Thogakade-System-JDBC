/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package icet.icp2025.jdbc.thogaKade.controller;

import icet.icp2025.jdbc.thogaKade.db.DBConnection;
import icet.icp2025.jdbc.thogaKade.model.Item;
import java.util.ArrayList;
import java.sql.*;

/**
 *
 * @author pc
 */
public class ItemController {

    public static boolean addItem(Item item) throws ClassNotFoundException, SQLException {
        String SQL = "Insert into Item Values(?,?,?,?)";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement stm = connection.prepareStatement(SQL);
        stm.setObject(1, item.getCode());
        stm.setObject(2, item.getDescription());
        stm.setObject(3, item.getUnitPrice());
        stm.setObject(4, item.getQtyOnHand());
        int res = stm.executeUpdate();
        return res > 0;
    }

    public static Item searchItem(String code) throws ClassNotFoundException, SQLException {
        String SQL = "Select * From Item where code='" + code + "'";
        Connection connection = DBConnection.getInstance().getConnection();
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery(SQL);
        if (rst.next()) {
            String description  = rst.getString("description");
            double qtyOnHand = rst.getDouble("qtyOnHand");
            double unitPrice = rst.getDouble("unitPrice");
            return new Item(code, description, unitPrice, qtyOnHand);
        }
        return null;
    }

    public static boolean deleteItem(String code) throws ClassNotFoundException, SQLException {
        String SQL = "Delete From Item where code='" + code + "'";
        Statement stm = DBConnection.getInstance().getConnection().createStatement();
        return stm.executeUpdate(SQL) > 0;
    }

    public static boolean updateItem(Item item) throws ClassNotFoundException, SQLException {
        String SQL = "Update Item set code=?, description=?, unitPrice=? where code=?";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement stm = connection.prepareStatement(SQL);
        stm.setObject(4, item.getCode());
        stm.setObject(1, item.getDescription());
        stm.setObject(2, item.getUnitPrice());
        stm.setObject(3, item.getQtyOnHand());
        return stm.executeUpdate() > 0;
    }

    public static ArrayList<Item> getAllItem() throws ClassNotFoundException, SQLException {
        String SQL = "Select * From Item";
        Connection connection = DBConnection.getInstance().getConnection();
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery(SQL);
        ArrayList<Item> itemList = new ArrayList<>();
        while (rst.next()) {
            itemList.add(new Item(rst.getString("code"), rst.getString("description"), rst.getDouble("unitPrice"), rst.getDouble("qtyOnHand")));
        }
        return itemList;
    }
}
