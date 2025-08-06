import java.util.*;
import java.io.*;
import java.lang.*;
import java.math.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextByte(); //implicit type casting
        byte aa = sc.nextByte();
        int b = sc.nextShort();
        int c = sc.nextInt();
        int d = (int)sc.nextLong();//explicit type casting
        long e = sc.nextLong(); ;
        float f = sc.nextFloat();
        float f1 = 3.3F;
        double g = sc.nextDouble();
        double g1 = 2000.355455;
        String s1 = sc.next();
        String s2 = sc.nextLine();
        char x = s1.charAt(0);
        char x1 =sc.next().charAt(0);
        char x2 = sc.nextLine().charAt(0);
        char x3 = (char) sc.nextInt();//explicit type casting
        Boolean istrue = sc.nextBoolean();

        System.out.println("e"+e);

    }
}
