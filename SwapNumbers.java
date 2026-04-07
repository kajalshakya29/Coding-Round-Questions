package CRQ;

public class SwapNumbers {
    public static void main(String[] args) {
        int a=2;
        int b=4;

        System.out.println(a + " and "+ b);
        b=b+a;
        a=b-a;
        b=b-a;
        System.out.println(a + " and "+ b);
    }
}
