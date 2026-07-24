package org.radar.rules;

import org.radar.radar_info.CarType;
import org.radar.radar_info.RadarInfo;

public class SpeedRule implements Rule{
    private final CarType carType;
    private final int maxSpeed;
    private final int fineAmount;

    public SpeedRule(CarType carType, int maxSpeed, int fineAmount) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fineAmount = fineAmount;
    }

    @Override
    public Violation check(RadarInfo radarInfo) {
        if (radarInfo.getCarType() == carType && radarInfo.getSpeed() > maxSpeed) {
            return new Violation(
                    "Speed of " + radarInfo.getSpeed() +
                            " exceeded max allowed " + maxSpeed,
                    fineAmount
            );
        }
        return null;
    }

    @Override
    public String getRuleName() {
        return carType + " speed <= " + maxSpeed;
    }
}
