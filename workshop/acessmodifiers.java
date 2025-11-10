
public class acessmodifiers {
    public static void main(String[] args) {
       String name = "John";
         int age = 25;
         System.out.println("Name: " + name);
            System.out.println("Age: " + age);
    }
}

//private->accessible only within the class,if it is public then accessible from outside the class
//protected->accessible within the same package and subclasses
//default->accessible within the same package, if no access modifier is specified
//public->accessible from anywhere
//to access private members, we use public methods (getters and setters) to encapsulate the data