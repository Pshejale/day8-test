public class Q4 {

    static int check() {
        try {
            System.out.println("A");
            return 1;
        } catch (Exception e) {
            System.out.println("B");
            return 2;
        } finally {
            System.out.println("C");
        }
    }

    public static void main(String[] args) {
        System.out.println(check());
    }
}