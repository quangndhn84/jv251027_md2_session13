package collection;

public class Student implements Comparable<Student> {
    private String studentId;
    private String studentName;
    private int age;

    public Student() {
    }

    public Student(String studentId, String studentName, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return String.format("Mã SV: %s - Tên SV: %s - Tuổi: %d\n",
                this.studentId, this.studentName, this.age);
    }

    @Override
    public int compareTo(Student o) {
        //Cài đặt sắp xếp
       return this.age - o.getAge();
    }
}
