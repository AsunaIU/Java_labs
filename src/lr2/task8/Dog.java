package lr2.task8;

class Dog extends Animal {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    public String getBreed() {
        return breed;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Гав-гав!");
    }
    @Override
    public String toString() {
        return "Dog: имя = " + name + ", возраст = " + age + ", порода = " + breed;
    }
}