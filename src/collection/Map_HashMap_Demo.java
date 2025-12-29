package collection;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Map;

public class Map_HashMap_Demo {
    public static void main(String[] args) {
        Student student1 = new Student("SV001", "Nguyen Van A", 22);
        Student student2 = new Student("SV002", "Nguyen Van C", 18);
        Student student3 = new Student("SV003", "Nguyen Van B", 20);
        //Khởi tạo map từ Map Interface và lớp triển khai HashMap
        Map<Integer, Student> mapStudents = new HashMap<>();
        //1. put(K key, V value): Thêm 1 phần tử vào map
        mapStudents.put(1, student1);
        mapStudents.put(2, student2);
        mapStudents.put(3, student3);
        //Entry: Key-Value
        //2. get(Object key): lấy giá trị của entry có K là key
        System.out.println("Thông tin sinh viên có key là 2 là: " + mapStudents.get(2));
        //3. remove(Object key): Xóa entry có K là key
        mapStudents.remove(2);
        //4. size(): trả ra số entry của map
        System.out.println("Số entry của map là: " + mapStudents.size());
        //5. keySet(): Trả về 1 set chứa các key của map
        System.out.println("Các key có trong map là:");
        for (Integer element : mapStudents.keySet()) {
            System.out.println(element);
        }
        //6. values(): Trả ra 1 collection chứa các value của map
        System.out.println("Các sinh viên trong map là:");
        for (Student student : mapStudents.values()) {
            System.out.println(student);
        }
        //7. entrySet(): trả về 1 set gồm các entry của map
        System.out.println("Các entry trong map là:");
        for (Map.Entry<Integer, Student> entry : mapStudents.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("THÔNG TIN CỦA MAPSTUDENT: " + mapStudents);
    }
}
