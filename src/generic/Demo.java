package generic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        Dictionary<String, String> dic1 = new Dictionary<>();
        dic1.setKey("study");
        dic1.setValue("Học");
        System.out.printf("Nghĩa của tử %s là %s\n", dic1.getKey(), dic1.getValue());
        Dictionary<Integer, String> dic2 = new Dictionary<>();
        dic2.setKey(1);
        dic2.setValue("One");
        System.out.printf("Phiên âm số %d là %s\n", dic2.getKey(), dic2.getValue());
        Integer[] arrInt = {1, 3, 5};
        GenericMethod.printElement(arrInt);
        Float[] arrFloat = {3.2F, 7.4F};
        GenericMethod.printElement(arrFloat);
        String[] arrString = {"One", "Two", "Three"};
        GenericMethod.printElement(arrString);
        List<Integer> listInt = Arrays.asList(1, 2, 3);
        displayInfo(listInt);
        List<Person> listPerson = new ArrayList<>();
        List<Teacher> listTeacher = new ArrayList<>();
        List<Student> listStudent = new ArrayList<>();
        displayInfo(listPerson);
        displayInfo(listTeacher);
        displayInfo(listStudent);
        //extends
//        displayInfo2(listInt);
//        displayInfo2(listPerson);
        displayInfo2(listTeacher);
        displayInfo2(listStudent);
//        displayInfo3(listInt);
//        displayInfo3(listStudent);
        displayInfo3(listTeacher);
        displayInfo3(listPerson);
    }

    public static void displayInfo(List<?> list) {
        //?: bất kỳ kiểu dữ liệu nào
    }

    public static void displayInfo2(List<? extends Teacher> list) {}
    public static void displayInfo3(List<? super Teacher> list) {}
}
