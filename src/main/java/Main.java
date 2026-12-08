import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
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

        Arrays.sort(bodies);

        System.out.println();
        System.out.println("После сортировки по энергии:");
        for (Body b : bodies) {
            System.out.println(b + " -> E = " + b.energy() + " Дж");
        }
    }
}
