package lr7.tasks;

import java.io.Serializable;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private int    age;
    private double gpa;
    private String group;

    public Student(String name, int age, double gpa, String group) {
        this.name  = name;
        this.age   = age;
        this.gpa   = gpa;
        this.group = group;
    }

    public String getName()  { return name;  }
    public int    getAge()   { return age;   }
    public double getGpa()   { return gpa;   }
    public String getGroup() { return group; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age
                + ", gpa=" + gpa + ", group='" + group + "'}";
    }
}