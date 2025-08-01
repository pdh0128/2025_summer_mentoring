package 인터페이스;

public class Penguin implements Swimmable {

    @Override
    public void swim() {
        System.out.println("헤엄쳐요.");
    }
}
