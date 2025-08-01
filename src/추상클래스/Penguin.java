package 추상클래스;

public class Penguin extends Bird {

    public Penguin(String name) {
        super(name);
    }

    @Override
    public void sing() {
        System.out.println(name + "가 꿱꿱 울어요!");
    }

    @Override
    public void fly() {
        System.out.println(name + "는 날지 못해요. 대신 수영을 잘해요!");
    }

    public void swim() {
        System.out.println(name + "가 차가운 바다를 헤엄쳐요!");
    }
}
