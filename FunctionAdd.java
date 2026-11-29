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
    public static void main(String[] args)
    {
        printer();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num 1:");
        int x = sc.nextInt();
        System.out.println("Enter num 2:");
        int y = sc.nextInt();
        int c = add(x,y);
        System.out.println(c);
    }
}
