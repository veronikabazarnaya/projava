package com.sibsutis.devices;

public class Phone extends Device {
    public Phone (int id, int price){
        super(id, price);
    }

    public Phone(int id, int price, String ip){
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if(obj == NULL || getClass() != obj.getClass()) return false;

        Phone that = (Phone) obj;
        return getId() == that.getId() &&
               getPrice() == that.getPrice &&
               java.util.Objects.equals(getIp(), that.getIp());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(getId(), getPrice(), getIp());
    }

    @Override
    public String print() {
        return "Phone" + super.print().substring(6);
    }
}
