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
    public static void main(String[] args)
    {
        printer();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num :");
        int x = sc.nextInt();

        if(isEven(x))
        {
            System.out.println(x + " is an Even number !");
        }
        else
        {
            System.out.println("Odd Number ");
        }
    }
}
