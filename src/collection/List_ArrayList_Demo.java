package collection;

import java.util.ArrayList;
import java.util.List;

public class List_ArrayList_Demo {
    public static void main(String[] args) {
        //Các giải thuật - phương thức của Collection
        //1. Khởi tạo danh sách sinh viên từ List Inteface và lớp ArrayList
        List<Student> listStudents = new ArrayList<>();
        //2. add(Object o): thêm 1 phần tử vào cuối danh sách
        Student student1 = new Student("SV001", "Nguyen Van A", 22);
        Student student2 = new Student("SV002", "Nguyen Van C", 18);
        Student student3 = new Student("SV003", "Nguyen Van B", 20);
        listStudents.add(student1);
        listStudents.add(student2);
        listStudents.add(student3);
        List<Student> listStudent2 = new ArrayList<>();
        Student student4 = new Student("SV004", "Nguyen Van D", 22);
        Student student5 = new Student("SV005", "Nguyen Van E", 19);
        listStudent2.add(student4);
        listStudent2.add(student5);
        //addAll(Collection c): Thêm c vào list hiện tại
        listStudents.addAll(listStudent2);
        //clear(): Xóa toàn bộ phần tử trong danh sách
//        listStudents.clear();
        //contains(Object o): Kiểm tra danh sách có chứa đối tượng o hay không
        System.out.println("Kiểm tra trong listStudents có chứa student2 hay không:" + listStudents.contains(student2));
        //remove(Object o): xóa đối tượng o trong danh sách
        listStudents.remove(student4);
        //size(): Trả ra số phần tử của danh sách
        System.out.println("Số phần tử của listStudents là: " + listStudents.size());
        //CÁC GIẢI THUẬT - PHƯƠNG THỨC CỦA LIST INTERFACE
        //add(int index, Object o): chèn o vào vị trí index
        listStudents.add(1, student4);
        //remove(int index): Xóa phần tử có chỉ số index
        listStudents.remove(1);
        //get(int index): Lấy phần tử có chỉ số index
        System.out.println("Thông tin sinh viên ở vị trí 0: " + listStudents.get(0));
        //set(int index, Object o): Đề đối tượng o vào vị trí index
        listStudents.set(2, student4);
        System.out.println("THÔNG TIN CÁC PHÂN TỬ TRONG DANH SÁCH LÀ:");
        for (Student student : listStudents) {
            System.out.println(student);
        }


    }
}
