import java.io.Serializable;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    String name;
    transient String password;

    Student(String name, String password) {
        this.name = name;
        this.password = password;
    }
}