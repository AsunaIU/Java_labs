package lr2.task8;

class Cat extends Animal {

    private String foodType;

    public Cat(String name, int age, String foodType) {
        super(name, age);
        this.foodType = foodType;
    }

    public String getFoodType() {
        return foodType;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Мяу!");
    }
    @Override
    public String toString() {
        return "Cat: имя = " + name + ", возраст = " + age + ", корм = " + foodType;
    }
}