package 인터페이스;

public class Main {
    public static void main(String[] args) {
        System.out.println("--펭귄--");
        Swimmable penguin = new Penguin();
        penguin.swim();

        System.out.println("--참새--");
        Swimmable sparrowAsSwimmer = new Sparrow();
        sparrowAsSwimmer.swim();

        System.out.println("--참새2--");
        Flyable sparrowAsFlyer = new Sparrow();
        sparrowAsFlyer.fly();

    }
}
