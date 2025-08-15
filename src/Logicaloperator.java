// AND (&&) OPERATOR
/*public class Logicaloperator {
    public static void main(String[] args) {
        int age = 20;
        boolean hasLicense = true;

        // Both must be true to print this
        if (age >= 18 && hasLicense) {
            System.out.println("You can drive a car.");
        } else {
            System.out.println("You are not allowed to drive.");
        }
    }
} */
//--------------------------------------------------------------
// Logical (||) OPERATOR
/* public class Logicaloperator {
    public static void main(String[] args) {
        boolean isWeekend = false;
        boolean isHoliday = true;

        // At least one must be true
        if (isWeekend || isHoliday) {
            System.out.println("You can take a rest today!");
        } else {
            System.out.println("It's a regular workday.");
        }
    }
} */
//------------------------------------------------------------
// LOGICAL (NOT) OPERATOR
public class Logicaloperator {
    public static void main(String[] args) {
        boolean isRaining = false;

        // !isRaining means "NOT raining"
        if (!isRaining) {
            System.out.println("You can go for a walk!");
        } else {
            System.out.println("Stay inside, it's raining.");
        }
    }
}

