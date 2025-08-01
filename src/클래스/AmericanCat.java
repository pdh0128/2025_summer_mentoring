package 클래스;

public class AmericanCat extends Cat {

    public AmericanCat(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("Hi! I'm " + this.name + ", an American cat. I'm " + this.age + " years old.");
    }

    public void eatBurger() {
        System.out.println(this.name + " eats a burger");
    }
}
