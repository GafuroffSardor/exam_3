package vazifa2;

import java.util.Objects;

public class Student implements Comparable<Student> {

    private String firstName;
    private String lastName;
    private int age;

    public Student(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Student student)) return false;
        return firstName == student.firstName && lastName == student.lastName && age == student.age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, age);
    }

    @Override
    public String toString() {
        return " %s %s %d".formatted(firstName, lastName, age);
    }

    @Override
    public int compareTo(Student o) {
        int result = this.firstName.compareTo(o.firstName);
        if (result != 0) return result;
        result = this.lastName.compareTo(o.lastName);
        return result;
    }
}
