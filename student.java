public class Student {
    int id;
    String name;
    String course;

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Method Overloading - same name, vera parameters
    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Course: " + course);
    }

    public void display(boolean showCourse) {
        if (showCourse) display();
        else System.out.println("ID: " + id + " | Name: " + name);
    }

    public String toFile() {
        return id + "," + name + "," + course;
    }
}
