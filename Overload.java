class Student {
    int id;
    String name;
    float stipend;

    Student(){}

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, float stipend) {
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }

    void displaydetails() {
        System.out.println(this.id + " / " + this.name + " / " + this.stipend);
    }
}

class Overload {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(45, "Aashish");
        Student s3 = new Student(234, "Cody", 10000);

        s1.displaydetails();
        s2.displaydetails();
        s3.displaydetails();
    }
}

