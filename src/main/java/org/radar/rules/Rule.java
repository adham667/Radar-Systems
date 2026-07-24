package org.radar.rules;

import org.radar.radar_info.RadarInfo;

public interface Rule {

    Violation check(RadarInfo radarInfo);
    String getRuleName();

}
