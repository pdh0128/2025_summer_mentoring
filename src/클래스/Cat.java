package 클래스;

public class Cat {
    String name;
    int age;

    public Cat(String inputName, int inputAge) {
        name = inputName;
        age = inputAge;
    }

    public void introduce() {
        System.out.println("안녕! 나는 " + this.name + "이고, " + this.age + "살");
    }

    public void meow() {
        System.out.println(this.name + ": 야옹~");
    }
}
