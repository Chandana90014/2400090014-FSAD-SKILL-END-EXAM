package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "shipment_table")
public class Shipment {

    @Id
    private int shipmentId;   // manual ID (NOT NULL)

    private String name;
    private String date;
    private String status;
    private double weight;
    private String destination;

    public Shipment() {}

    public Shipment(int shipmentId, String name, String date, String status, double weight, String destination) {
        this.shipmentId = shipmentId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.weight = weight;
        this.destination = destination;
    }

    // Getters & Setters
    public int getShipmentId() { return shipmentId; }
    public void setShipmentId(int shipmentId) { this.shipmentId = shipmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}