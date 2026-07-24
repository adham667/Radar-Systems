package org.radar.rules;

import org.radar.radar_info.RadarInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RulesManager {
    private List<Rule> rules = new ArrayList<>();
    private List<Fine>fines = new ArrayList<>();
    Map<String, Integer> violationsCount = new HashMap<>();

    public Map<String, Integer> getViolationsCount() {
        return violationsCount;
    }

    public void addRule(Rule rule){
        rules.add(rule);
    }

    public void checkRadarInfo(RadarInfo radarInfo){
        Fine fine = new Fine(radarInfo.getPlateNumber());
        for (Rule rule:rules){
            Violation violation = rule.check(radarInfo);

            if(violation!=null){
                violationsCount.merge(rule.getRuleName(), 1, Integer::sum);
                fine.addViolation(violation);
            }
        }
        if(!fine.getViolations().isEmpty()){
            fine.printFine();
            fines.add(fine);
        }
    }


    public List<Fine> getFines() {
        return fines;
    }
}
