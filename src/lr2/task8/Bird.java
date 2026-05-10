package lr2.task8;

class Bird extends Animal {

    private boolean canFly;
    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    public boolean canFly() { return canFly; }

    @Override
    public void makeSound() {
        System.out.println(name + " говорит: Чирик!");
    }

    public void fly() {
        if (canFly) {
            System.out.println(name + " летит!");
        } else {
            System.out.println(name + " не умеет летать.");
        }
    }

    @Override
    public String toString() {
        return "Bird: имя = " + name + ", возраст = " + age +
                ", умеет летать = " + canFly;
    }
}