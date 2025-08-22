/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class DeliveryLocation {
    private int deliveryId;
    private String recipientName;
    private String address;
    private double latitude;
    private double longitude;

    // Getters & Setters

    public DeliveryLocation(int deliveryId, String recipientName, String address, double latitude, double longitude) {
        this.deliveryId = deliveryId;
        this.recipientName = recipientName;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public DeliveryLocation() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(int deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return "DeliveryLocation{" + "deliveryId=" + deliveryId + ", recipientName=" + recipientName + ", address=" + address + ", latitude=" + latitude + ", longitude=" + longitude + '}';
    }
    
}
