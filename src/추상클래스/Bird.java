package 추상클래스;

public abstract class Bird {
    String name;

    public Bird(String name) {
        this.name = name;
    }

    public abstract void sing();

    public abstract void fly();
}
