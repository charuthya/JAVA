// // Single Inheritance

// class Animal{
//     void sleep(){
//         System.out.println("Sleeping");
//     }
// }
// class Dog extends Animal{
//     void bark(){
//         sleep();
//         System.out.println("Barking");
//     }
// }
// class inheritance{
//     public static void main(String[] args) {
//         Dog D = new Dog();
//         D.sleep();
//         D.bark();

//     }
// }


// Multilevel Inheritance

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
class Puppy extends Dog{
    void eatMilk()
    {
        bark();
        sleep();
        System.out.println("Eating milk only");
    }
}
class inheritance{
    public static void main(String[] args) {
        Dog D = new Dog();
        D.sleep();
        D.bark();
        Puppy P = new Puppy();
        P.sleep();
        P.eatMilk();
        P.bark();

    }
}
