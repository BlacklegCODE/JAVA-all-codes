import java.util.Scanner;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int temp = 0;
        while(number > 0)
        {
            temp++;
            number /= 10;
        }
        System.out.print(temp + " ");
    }
}
