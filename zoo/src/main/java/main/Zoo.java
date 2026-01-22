package main;

import java.util.ArrayList;

public class Zoo {
    private String name;

    public Zoo(String name){
        this.name = name;
    }

    ArrayList<Animals> zooArrayList = new ArrayList<>();

    //Add animal method
    public void addAnimal(String species, String nameAnimal, String age){
        Animals animal = new Animals(species, nameAnimal, age); 
        zooArrayList.add(animal); 
    }

    public void listAnimals(){
        System.out.println(name + " contains the following animals:");
        for (Animals animal : zooArrayList){
                    System.out.println(animal.getSpecies() + ": " + animal.getName() + ", " + animal.getAge() + " years");
                }
    }

    public void runAnimals(int laps){
        for (Animals animal : zooArrayList){
            for(int i = 0; i < laps; i++  ){
                System.out.println(animal.getName() + " runs really fast!");
            }
        }
    }
}
