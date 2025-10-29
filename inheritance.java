class Animal{
    void sleep(){
        System.out.println("Sleeping");
    }
}
class Dog extends Animal{
    void bark(){
        sleep();
        System.out.println("Barking");
    }
}
class inheritance{
    public static void main(String[] args) {
        Dog D = new Dog();
        D.sleep();
        D.bark();

    }
}