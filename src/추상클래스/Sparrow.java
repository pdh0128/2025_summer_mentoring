package 추상클래스;

public class Sparrow extends Bird {

    public Sparrow(String name) {
        super(name);
    }

    @Override
    public void sing() {
        System.out.println(name + "가 짹짹 울어요!");
    }

    @Override
    public void fly() {
        System.out.println(name + "가 높이 날아올라요!");
    }
}
