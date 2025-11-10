// EncapsulationExample.java

class Student {
    // private data members — data is hidden from outside classes
    private String name;
    private int marks;

    // public methods to set and get the data (binding data safely)
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Please enter between 0 and 100.");
        }
    }

    public int getMarks() {
        return marks;
    }

    // method to display the report
    public void showReport() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks Scored: " + marks);
    }
}

public class encapsulation {
    public static void main(String[] args) {
        // creating an object
        Student s1 = new Student();

        // setting data using setter methods
        s1.setName("Aarav");
        s1.setMarks(92);

        // getting and displaying data using getter methods
        s1.showReport();

        // trying to set invalid data
        s1.setMarks(110); // will show error message
    }
}
