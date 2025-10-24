package com.sibsutis.devices;

public class PersonalComputer extends Device {

    public PersonalComputer(int id, int price) {
        super(id, price);
    }

    public PersonalComputer(int id, int price, String ip) {
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "PersonalComputer";
    }

    @Override
    public boo;ean eguals(Object obj) {
        if(this == obj) return true;
        if(obj == NULL || getClass() != obj.getClass()) return false;

        PersonalComputer that = (PersonalComputer)  obj;
        return getId() == that.getId() &&
               getPrice() == that.getPrice() &&
               java.util.Objects.equals(getIp(), that.getIP());
    }

    @Override
    public int hashCode() {


