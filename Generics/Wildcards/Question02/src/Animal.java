public class Animal {

    public void eat(){
        System.out.println(getClass().getSimpleName() + " is eating");
    }
}

class Dog extends Animal{

    public void bark(){
        System.out.println(getClass().getSimpleName() + " is barking");
    }
}

class Cat extends Animal{

    public void meow(){
        System.out.println(getClass().getSimpleName() + " is meowing");
    }
}
