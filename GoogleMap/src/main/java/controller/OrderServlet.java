/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.OrderDAO;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Order;

/**
 *
 * @author DELL
 */
@WebServlet(name = "OrderServlet", urlPatterns = {"/orders"})
public class OrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("id"));
        OrderDAO dao = new OrderDAO();
        Order selectedOrder = dao.getOrderById(orderId); // ➤ cần viết thêm hàm này

        if (selectedOrder != null) {
            request.setAttribute("pickupLat", selectedOrder.getPickupLocation().getLatitude());
            request.setAttribute("pickupLng", selectedOrder.getPickupLocation().getLongitude());
            request.setAttribute("deliveryLat", selectedOrder.getDeliveryLocation().getLatitude());
            request.setAttribute("deliveryLng", selectedOrder.getDeliveryLocation().getLongitude());

            request.getRequestDispatcher("map.jsp").forward(request, response);
        } else {
            response.getWriter().println("Order not found.");
        }
    }
}
