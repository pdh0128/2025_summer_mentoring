package 클래스;

public class Main {
    public static void main(String[] args) {
        KoreanCat cat1 = new KoreanCat("나비", 3);
        cat1.introduce();
        cat1.meow();
        cat1.eatKimchi();

        System.out.println("--------------------------------------------------------");

        AmericanCat cat2 = new AmericanCat("nabi", 3);
        cat2.introduce();
        cat2.meow();
        cat2.eatBurger();
    }
}
