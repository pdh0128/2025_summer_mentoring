package 클래스;

public class KoreanCat extends Cat {

    public KoreanCat(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("안녕하세요~ 저는 한국 고양이 " + name + "이고요, 나이는 " + age + "살입니다.");
    }

    public void eatKimchi() {
        System.out.println(name + "가 김치 먹음");
    }
}
