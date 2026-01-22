package main;

public class Animals {
    private String species;
    private String nameAnimal;
    private String age;

    
    public Animals(String species, String nameAnimal, String age ) {
        this.species = species;
        this.nameAnimal = nameAnimal;
        this.age = age;
    }
    
    public String getName(){
        return nameAnimal;
    }

    public String getSpecies(){
        return species;
    }

    public String getAge(){
        return age;
    }    
}

