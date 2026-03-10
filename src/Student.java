import java.util.*;
class Student{
    String name, field;
    double gpa;

    Student(String name, String field, double gpa) {
        this.name = name;
        this.field = field;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public String getField() {
        return field;
    }

    @Override
    public String toString() {
        return name;
    }
}