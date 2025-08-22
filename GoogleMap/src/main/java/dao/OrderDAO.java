/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Order;
import model.PickupLocation;
import model.DeliveryLocation;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.DBContext;

public class OrderDAO extends DBContext {

    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT o.order_id, "
                + "pl.pickup_id, pl.name AS pickup_name, pl.address AS pickup_address, pl.latitude AS pickup_lat, pl.longitude AS pickup_lng, "
                + "dl.delivery_id, dl.recipient_name, dl.address AS delivery_address, dl.latitude AS delivery_lat, dl.longitude AS delivery_lng "
                + "FROM orders o "
                + "JOIN pickup_locations pl ON o.pickup_id = pl.pickup_id "
                + "JOIN delivery_locations dl ON o.delivery_id = dl.delivery_id";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PickupLocation pl = new PickupLocation();
                pl.setPickupId(rs.getInt("pickup_id"));
                pl.setName(rs.getString("pickup_name"));
                pl.setAddress(rs.getString("pickup_address"));
                pl.setLatitude(rs.getDouble("pickup_lat"));
                pl.setLongitude(rs.getDouble("pickup_lng"));

                DeliveryLocation dl = new DeliveryLocation();
                dl.setDeliveryId(rs.getInt("delivery_id"));
                dl.setRecipientName(rs.getString("recipient_name"));
                dl.setAddress(rs.getString("delivery_address"));
                dl.setLatitude(rs.getDouble("delivery_lat"));
                dl.setLongitude(rs.getDouble("delivery_lng"));

                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setPickupLocation(pl);
                order.setDeliveryLocation(dl);

                list.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insertNewOrder(String pickupAddr, double pickupLat, double pickupLng,
            String deliveryAddr, double deliveryLat, double deliveryLng) {
        try {
            // Tạo địa điểm lấy hàng
            String sql1 = "INSERT INTO pickup_locations (name, address, latitude, longitude) VALUES (?, ?, ?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
            ps1.setString(1, "Shop XYZ");
            ps1.setString(2, pickupAddr);
            ps1.setDouble(3, pickupLat);
            ps1.setDouble(4, pickupLng);
            ps1.executeUpdate();
            ResultSet rs1 = ps1.getGeneratedKeys();
            rs1.next();
            int pickupId = rs1.getInt(1);

            // Tạo địa điểm giao hàng
            String sql2 = "INSERT INTO delivery_locations (recipient_name, address, latitude, longitude) VALUES (?, ?, ?, ?)";
            PreparedStatement ps2 = conn.prepareStatement(sql2, Statement.RETURN_GENERATED_KEYS);
            ps2.setString(1, "Khách hàng");
            ps2.setString(2, deliveryAddr);
            ps2.setDouble(3, deliveryLat);
            ps2.setDouble(4, deliveryLng);
            ps2.executeUpdate();
            ResultSet rs2 = ps2.getGeneratedKeys();
            rs2.next();
            int deliveryId = rs2.getInt(1);

            // Tạo đơn hàng
            String sql3 = "INSERT INTO orders (pickup_id, delivery_id) VALUES (?, ?)";
            PreparedStatement ps3 = conn.prepareStatement(sql3);
            ps3.setInt(1, pickupId);
            ps3.setInt(2, deliveryId);
            ps3.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Order getOrderById(int orderId) {
        String sql = "SELECT o.order_id, "
                + "pl.pickup_id, pl.name AS pickup_name, pl.address AS pickup_address, pl.latitude AS pickup_lat, pl.longitude AS pickup_lng, "
                + "dl.delivery_id, dl.recipient_name, dl.address AS delivery_address, dl.latitude AS delivery_lat, dl.longitude AS delivery_lng "
                + "FROM orders o "
                + "JOIN pickup_locations pl ON o.pickup_id = pl.pickup_id "
                + "JOIN delivery_locations dl ON o.delivery_id = dl.delivery_id "
                + "WHERE o.order_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                PickupLocation pl = new PickupLocation(
                        rs.getInt("pickup_id"),
                        rs.getString("pickup_name"),
                        rs.getString("pickup_address"),
                        rs.getDouble("pickup_lat"),
                        rs.getDouble("pickup_lng")
                );

                DeliveryLocation dl = new DeliveryLocation(
                        rs.getInt("delivery_id"),
                        rs.getString("recipient_name"),
                        rs.getString("delivery_address"),
                        rs.getDouble("delivery_lat"),
                        rs.getDouble("delivery_lng")
                );

                return new Order(orderId, pl, dl);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}
