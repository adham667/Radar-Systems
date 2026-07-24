package org.radar.radar_info;

import java.util.Date;

public class RadarInfo {
    private final String plateNumber;
    private final CarType carType;
    private final Date date;
    private final int speed;
    private final boolean seatbeltStatus;

    public RadarInfo(String plateNumber, CarType carType, Date date, int speed, boolean seatbeltStatus) {
        this.plateNumber = plateNumber;
        this.carType = carType;
        this.date = date;
        this.speed = speed;
        this.seatbeltStatus = seatbeltStatus;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public CarType getCarType() {
        return carType;
    }

    public Date getDate() {
        return date;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltStatus() {
        return seatbeltStatus;
    }

}
