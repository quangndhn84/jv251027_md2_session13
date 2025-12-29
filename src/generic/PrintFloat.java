package generic;

public class PrintFloat implements IGeneric_Demo<Float> {
    /*
    * Primitive --> Wrapper Class
    * int --> Integer
    * float --> Float
    * double --> Double
    * boolean --> Boolean
    *
    * */
    @Override
    public void printNumber(Float number) {
        System.out.println("Số thực là: " + number);
    }
}
