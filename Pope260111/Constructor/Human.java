package Pope260111.Constructor;

public class Human {
    // 코드 중복을 제거한 오버로딩 설계
    String name;
    String gender;
    int age;

    public Human(String gender, int age, String name ) {
        this.name=name;
        this.age=age;
        this.gender = gender;
    }
    public Human(String sex, String name ) {
        this(sex, 0, name);
    }
    public Human(String gender) {
        this(gender,0,null);
    }
}
