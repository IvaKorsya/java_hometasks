import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

public class Generics {
    public static void main(String[] args) {
        // Практика 1 - демонстрация работы с дженериками
        Wrapper<Integer> intWrapper = new Wrapper<>();
        Wrapper<String> stringWrapper = new Wrapper<>();

        // instanceof с дженериками
        if (intWrapper instanceof Wrapper<?>) {
            System.out.println("intWrapper is a Wrapper of some type");
        }

        if (stringWrapper instanceof Wrapper<String>) {
            System.out.println("stringWrapper is a Wrapper<String>");
        }

        if (intWrapper instanceof Wrapper<Integer>) {
            System.out.println("intWrapper is a Wrapper<Integer>");
        }

        // Практика 2 - демонстрация <? extends T> и <? super T>
        List<Dog> dogs = Arrays.asList(new Dog(), new Pikines());
        
        // Пример 1: <? extends Animal> (чтение)
        // Мы можем передать List<Dog> в метод, ожидающий List<? extends Animal>
        // потому что Dog является подтипом Animal
        processAnimals(dogs);

        List<Animal> animalsList = new ArrayList<>();
        
        // Пример 2: <? super Dog> (запись)
        // Мы можем передать List<Animal> в метод, ожидающий List<? super Dog>
        // потому что Animal является супертипом Dog
        addDogs(animalsList); 
    }

    public static void processAnimals(List<? extends Animal> animals) {
        // можно читать как Animal
        for (Animal animal : animals) {
            System.out.println(animal);
        }
        
        // запись нельзя(кроме null)
        // animals.add(new Dog()); // ошибка компиляции
        // animals.add(new Animal()); // ошибка компиляции
        // animals.add(null); // null можно добавить
    }

    public static void addDogs(List<? super Dog> dogs) {
        //можно добавлять Dog и его подтипы
        dogs.add(new Dog()); 
        dogs.add(new Pikines()); 
        
        // нельзя добавлять супертипы Dog
        // dogs.add(new Animal()); // ошибка компиляции
        
        //можно читать только как Object
        Object obj = dogs.get(0);
    }
}

// Вспомогательные классы для демонстрации
class Wrapper<T> {}

class Animal {}

class Dog extends Animal {}

class Pikines extends Dog {}
