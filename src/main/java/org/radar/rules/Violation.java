package org.radar.rules;

public class Violation {
    public String violationMessage;
    public int fineAmount;

    public Violation(String violationMessage, int fineAmount) {
        this.violationMessage = violationMessage;
        this.fineAmount = fineAmount;
    }
}
