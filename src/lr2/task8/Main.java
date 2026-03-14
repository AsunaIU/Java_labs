package lr2.task8;

public class Main {
    public static void main(String[] args) {

        // Создаём объекты подклассов
        Dog  dog  = new Dog("Бучаня", 3, "Шпиц");
        Cat  cat  = new Cat("Сирена", 5, "Сухой корм");
        Bird bird = new Bird("Ева", 2, true);

        // Помещаем всех в массив типа Animal (полиморфизм!)
        Animal[] animals = { dog, cat, bird };

        for (Animal animal : animals) {
            System.out.println(animal);      // toString() своего класса
            animal.makeSound();              // makeSound() своего класса (переопределённый)
            System.out.println();
        }

        // Обращаемся к уникальным методам подклассов
        System.out.println("Порода собаки: " + dog.getBreed());
        System.out.println("Корм кошки: " + cat.getFoodType());
        bird.fly(); // Метод, которого нет у Animal
    }
}