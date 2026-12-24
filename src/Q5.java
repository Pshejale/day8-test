public class Q5 {
    static void level3() {
        System.out.println("L3 start");
        int x = 5 / 0;
        System.out.println("L3 end");
    }
    static void level2() {
        System.out.println("L2 start");
        level3();
        System.out.println("L2 end");
    }
    public static void main(String[] args) {
        try {
            level2();
        } catch (ArithmeticException e) {
            System.out.println("Caught in main");
        }
        System.out.println("Done");
    }
}
