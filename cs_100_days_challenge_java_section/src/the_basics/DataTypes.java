package the_basics;

public class DataTypes {
    public static void main(String[] args) {
        //integer data type
        byte byteNumber = 12;       //-128 to 127
        short shortNumber = 12345;
        int intNumber = 12345678;
        long longNumber = 123456789012345678L;

        //float data type
        float floatNumber = 1.23456719123f;        //only 7 decimal places
        double doubleNumber = 1.2345678912345666666;    //only 16
        System.out.println(floatNumber);
        System.out.println(doubleNumber);

        //boolean data type
        boolean booleanValue = true;
        boolean booleanValue2 = false;

        //character data type
        char character = 97;       //only 1 character
        System.out.println(character);
    }
}
