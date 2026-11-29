import java.util.Scanner;

class graph
{
    static void printer()
    {
        System.out.println("Greetings Stranger");
    }
     static int add(int a, int b)
    {
        int ans = a + b;
        return ans;
    }
    static boolean isEven(int x)
    {
        if( x % 2 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    static int getMax(int a, int b)
    {
        if( a > b)
        {
            return a;
        }
        else
        {
            return b;
        }
    }
    static double percScore(int obtained, int total)
    {
        double ans = (double) obtained/total * 100;
        return ans;
    }
    static void overload(int a, int b)
    {
        System.out.println("This is the first one !");
    }
    static void overload(int a, int b, String h)
    {
        System.out.println("This is second one ");
        System.out.println(h);
    }

    public static void main(String[] args)
    {
        printer();
        overload(1,2);
        overload(2,3,"Harsh");
    }
}
