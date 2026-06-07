package lr2.task8;

public class Animal {

    protected String name;
    protected int    age;

    public Animal(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    public String getName() { return name; }
    public int    getAge()  { return age; }

    public void makeSound() {
        System.out.println(name + " издаёт звук...");
    }

    @Override
    public String toString() {
        return "Animal { имя='" + name + "', возраст=" + age + " }";
    }
}
