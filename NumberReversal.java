class Main
{
    public static void main(String[] args)
    {
        int a = 2348;
        int temp = 0;
        int b = 0;
        for(int i = 0;i<4;i++)
        {
            temp = a%10;
            System.out.print(temp + " ");
            a = a/10;
        }
    }
}
