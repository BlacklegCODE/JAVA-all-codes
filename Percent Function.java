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
    public static void main(String[] args)
    {
        printer();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num :");
        int x = sc.nextInt();
        System.out.println("Enter num again :");
        int y = sc.nextInt();
        System.out.println(percScore(x,y));
    }
}
