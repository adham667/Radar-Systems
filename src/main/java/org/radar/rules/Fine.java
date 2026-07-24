package org.radar.rules;
import java.util.ArrayList;
import java.util.List;
public class Fine {
    private String plateNumber;
    private List<Violation> violations;
    private int totalAmount=0;

    public List<Violation> getViolations() {
        return violations;
    }

    public Fine(String plateNumber) {
        this.plateNumber = plateNumber;
        this.violations = new ArrayList<Violation>();
    }

    public void addViolation(Violation violation){
        violations.add(violation);
        totalAmount+=violation.fineAmount;
    }

    public void printFine(){

        System.out.println(
                "Traffic fine for " + plateNumber + "\n"
        );

        System.out.println("Total amount: " + totalAmount + " EGP\n");
        System.out.println("Violations:\n");
        for (Violation violation:violations){
            System.out.println("- " + violation.violationMessage + " : " + violation.fineAmount + " EGP\n");
        }
    }
}
