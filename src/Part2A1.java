public class Part2A1 {

    // A1. Electricity Bill
    static double calculateBill(int units) {

        if (units <= 100) {
            return 0.0;
        } else if (units <= 200) {
            return (units - 100) * 2.25;
        } else if (units <= 400) {
            return 100 * 2.25 + (units - 200) * 4.50;
        } else {
            return 100 * 2.25 + 200 * 4.50
                    + (units - 400) * 6.00;
        }
    }

    public static void main(String[] args) {

        int[] readings = {80, 150, 350, 500, -20};

        for (int units : readings) {

            if (units < 0) {
                System.out.println(units + " units -> Invalid reading");
            } else {
                System.out.println(units + " units -> Rs "
                        + calculateBill(units));
            }
        }
    }
}