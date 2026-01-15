package main;

public class Hedgehog {
    private String name;
    private int age;

    public Hedgehog() {
        this.name = "Pikseli";
        this.age = 5;
    }
    public Hedgehog(String name, int age) {
        if (name == null || name.isEmpty()) {
            this.name = "Pikseli";
        } else {
            this.name = name;
        }
        if (age == 0) {
            this.age = 5;
        } else {
            this.age = age;
        }
    }
    
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public void speak(String message) {
        if (message == null || message.isEmpty()) {
            System.out.println("I am " + name + " and my age is " + age + ", but could you still give me input values?");
        } else {
        System.out.println(name + ": " + message);
        }
    }

    public void run(int laps) {
        for (int i = 0; i < laps; i++) {
            System.out.println(name + " runs really fast!");
        } 
    }

}
