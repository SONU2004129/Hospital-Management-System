// Patient.java
public class Patient {
    private int id;
    private String name;
    private int age;

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Patient ID: " + id + ", Name: " + name + ", Age: " + age);
    }
}
