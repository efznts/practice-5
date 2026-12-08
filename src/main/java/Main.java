import java.util.Arrays;

/*
 * Предметная область: кинетическая энергия движущихся тел
 * (программа из практических 1-4).
 *
 * Body (абстрактный класс) - общее для всех тел: название, масса, скорость.
 *   Он говорит, что у любого тела можно узнать энергию energy(),
 *   но как её считать, решает каждый наследник.
 * Stone, Car, Ball - конкретные тела, у каждого своя формула.
 * Comparable<Body> - интерфейс, который учит тела сравниваться между собой.
 *   Сравниваем по энергии, поэтому Arrays.sort умеет их сортировать.
 */
public class Main {
    public static void main(String[] args) {
        // массив общего типа Body, а лежат в нём разные объекты
        Body[] bodies = {
                new Car("Лада", 1000, 20, 2),
                new Stone("Камень", 2, 10),
                new Ball("Мяч", 0.5, 4, 0.1),
                new Car("Мотоцикл", 200, 30, 1)
        };

        System.out.println("До сортировки:");
        for (Body b : bodies) {
            System.out.println(b + " -> E = " + b.energy() + " Дж");
        }

        Arrays.sort(bodies);   // работает, потому что Body умеет compareTo

        System.out.println();
        System.out.println("После сортировки по энергии:");
        for (Body b : bodies) {
            System.out.println(b + " -> E = " + b.energy() + " Дж");
        }
    }
}
