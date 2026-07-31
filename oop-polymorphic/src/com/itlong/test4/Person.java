package com.itlong.test4;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void keepPet(Pets pets,String something) {
        pets.eat(something);

        if (pets instanceof Dogs){
            ((Dogs) pets).lookHome();
        }else if (pets instanceof Cats){
            ((Cats) pets).catchMouse();
        }else {
            System.out.println("This pet is not a dog or a cat");
        }
    }







}
