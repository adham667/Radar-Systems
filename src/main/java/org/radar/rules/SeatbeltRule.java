package org.radar.rules;

import org.radar.radar_info.CarType;
import org.radar.radar_info.RadarInfo;

public class SeatbeltRule implements Rule{

    private final int fineAmount;

    public SeatbeltRule(int fineAmount) {
        this.fineAmount = fineAmount;
    }
    @Override
    public Violation check(RadarInfo radarInfo) {
        if (!radarInfo.isSeatbeltStatus()) {
            return new Violation(
                    "Seatbelt not fastned",
                    fineAmount
            );
        }
        return null;
    }
    @Override
    public String getRuleName() {
        return "Seatbelt Rule";
    }
}
