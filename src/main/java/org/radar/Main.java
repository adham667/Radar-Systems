package org.radar;

import org.radar.radar_info.CarType;
import org.radar.radar_info.RadarInfo;
import org.radar.rules.Rule;
import org.radar.rules.RulesManager;
import org.radar.rules.SeatbeltRule;
import org.radar.rules.SpeedRule;

import java.util.Date;
import java.util.Map;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        RulesManager rulesManager = new RulesManager();

        rulesManager.addRule(new SpeedRule(CarType.PRIVATE, 80, 300));
        rulesManager.addRule(new SpeedRule(CarType.TRUCK, 60, 400));
        rulesManager.addRule(new SeatbeltRule(100));

        RadarInfo radarInfo = new RadarInfo("ABC1234", CarType.PRIVATE, new Date(), 94, false);

        rulesManager.checkRadarInfo(radarInfo);

        for (Map.Entry<String, Integer> entry : rulesManager.getViolationsCount().entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}