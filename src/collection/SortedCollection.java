package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortedCollection {
    /*
     * Cách 1: Sắp xếp với Comparable Interface
     *   + Bước 1: Cho lớp sắp xếp kế thừa từ Comparable Interface
     *   + Bước 2: Triển khai phương thức compareTo và tiến hành cài đặt sắp xếp
     *   + Bước 3: Sử dụng phương thức sort của Collection để sắp xếp
     * Cách 2: Sắp xếp với Comparator Interface
     *   + Bước 1: Sử dụng phương thức sort của Collection để sắp xếp
     *   + Bước 2: Khởi tạo gián tiếp đối tượng từ interface Comparator
     *   + Bước 3: Cài đặt sắp xếp trong phương thức compare
     * */
    public static void main(String[] args) {
        Student student1 = new Student("SV001", "Nguyen Van A", 22);
        Student student2 = new Student("SV002", "Nguyen Van C", 18);
        Student student3 = new Student("SV003", "Nguyen Van B", 20);
        Student student4 = new Student("SV004", "Nguyen Van D", 22);
        Student student5 = new Student("SV005", "Nguyen Van E", 19);
        List<Student> listStudents = new ArrayList<>();
        listStudents.add(student1);
        listStudents.add(student2);
        listStudents.add(student3);
        listStudents.add(student4);
        listStudents.add(student5);

        //Sắp xếp danh sách sinh viên theo tuổi tăng dần với Comparable
        Collections.sort(listStudents);
        System.out.println("Sắp xếp sinh viên theo tuổi tăng dần với Comparable: ");
        for (Student student : listStudents) {
            System.out.println(student);
        }
        //Sắp xếp với Comparator
        System.out.println("Sắp xếp sinh viên theo tuổi giảm dần với Comparator:");
        Collections.sort(listStudents, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o2.getAge() - o1.getAge();
            }
        });
        for (Student student : listStudents) {
            System.out.println(student);
        }
        System.out.println("Sắp xếp sinh viên theo tên tăng dần với Comparator:");
        Collections.sort(listStudents, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getStudentName().compareTo(o2.getStudentName());
            }
        });
        for (Student student : listStudents) {
            System.out.println(student);
        }
    }
}
