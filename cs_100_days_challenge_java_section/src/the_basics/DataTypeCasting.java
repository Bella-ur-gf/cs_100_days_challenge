package the_basics;

public class DataTypeCasting {
    public static void main(String[] args) {
        //32 to 64 (smaller to larger)

        int a = 10;         //32 bit
        double b = a;       //64 bit    (widening casting)
        System.out.println(b);

        //64 to 32 ( larger to smaller)
        int c = (int)b;     //narrowing casting
        System.out.println(c);
    }
}
