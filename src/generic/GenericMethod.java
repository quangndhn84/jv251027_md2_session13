package generic;

public class GenericMethod {
    public static <T> void printElement(T[] arr) {
        System.out.println("Các phần tử trong mảng là:");
        for (T element : arr) {
            System.out.println(element);
        }
    }
}
