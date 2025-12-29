package generic;

public class PrintInteger implements IGeneric_Demo<Integer> {

    @Override
    public void printNumber(Integer number) {
        System.out.println("Số nguyên là: " + number);
    }
}
