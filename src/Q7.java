class Animal { String sound() { return "..."; } }
class Dog extends Animal {
    @Override String sound() { return "Woof"; }
    void fetch() { System.out.println("Fetching!"); }
}

public class Q7 {
    public static void  main(String[] args){
    Animal a = new Dog();
    System.out.println(a.sound());
//    a.fetch();
        if (a instanceof Dog) {
            ((Dog) a).fetch();
        }
    }
}
