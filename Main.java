class Dog {
    // atribut (knows)
    private String name;
    private int energy;

    // constructor
    public Dog(String name, int energy) {
        this.name = name;
        this.energy = energy;
    }

    // method (behavior)
    public void bark() {
        if (energy > 5) {
            System.out.println(name + " menggonggong dengan semangat! Woof!");
        } else if (energy > 0) {
            System.out.println(name + " menggonggong pelan... woof...");
        } else {
            System.out.println(name + " terlalu lelah untuk menggonggong.");
        }
    }

    public void eat(int food) {
        energy += food;
        System.out.println(name + " makan dan menambah energi menjadi " + energy);
    }

    public void play(int minutes) {
        energy -= minutes;
        if (energy < 0) energy = 0;
        System.out.println(name + " bermain selama " + minutes + " menit. Energi sekarang: " + energy);
    }
}

public class Main {
    public static void main(String[] args) {
        // membuat array berisi beberapa object Dog
        Dog[] dogs = {
            new Dog("Buddy", 10),
            new Dog("Charlie", 5),
            new Dog("Rocky", 2)
        };

        // setiap dog punya perilaku (behavior) berbeda walaupun method-nya sama
        for (Dog d : dogs) {
            d.bark();
            d.play(3);
            d.bark();
            System.out.println("-------------------");
        }
    }
}
