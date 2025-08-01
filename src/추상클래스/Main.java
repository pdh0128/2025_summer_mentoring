package 추상클래스;

public class Main {
    public static void main(String[] args) {

        Bird sparrow = new Sparrow("참새");
        Bird penguin = new Penguin("펭귄");

        Bird[] birds = {sparrow, penguin};

        for (Bird bird : birds) {
            System.out.println("=== " + bird.name + " ===");
            bird.sing();
            bird.fly();

            System.out.println();
        }

    }
}
