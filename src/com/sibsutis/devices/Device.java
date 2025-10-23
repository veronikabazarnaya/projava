package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    private int id;
    private int price;
    private String ip;

    protected Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    protected Device(int id, int price) {
        this(id, price, NULL);
    }

    public int getId() {
        return price;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    @Override
    public String print() {
        String ipInfo =  ? ", IP: " + ip: "";
        return "Device{ID: " + id + ", Price: " + price + ipInfo + "}";
    }

    public abstract String getDeviceType();
}
