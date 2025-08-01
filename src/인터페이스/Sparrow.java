package 인터페이스;

public class Sparrow implements Swimmable, Flyable {
    @Override
    public void fly() {
        System.out.println("날아요.");
    }

    @Override
    public void swim() {
        System.out.println("수영해요.");
    }
}
