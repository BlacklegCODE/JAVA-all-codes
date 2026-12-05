import java.util.Scanner;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to sum its digits :");
        int n = sc.nextInt();
        int count = 0;
        int temp = n;
        while(temp > 0)
        {
            count++;
            temp /= 10;
        }
        System.out.println(count);
        int x = 0;
        int fl=0;
        for(int i = 0;i<count;i++)
        {
             fl = n % 10;
             x += fl;
             n/=10;
        }
        System.out.println(x );
        sc.close();
    }
}
