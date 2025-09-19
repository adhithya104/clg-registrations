import java.util.Scanner;
public class Demo{
    void add(int a)
    {
        for (int i=1;i<=a;i++)
        {
            for (int j=a+3;j!=i;j--)
            {
                System.out.print(" ");
            }
            for (int m=1;m<=i;m++)
                {
                    System.out.print(" *");
                }
                System.out.println();
            
            
        
            
        }
    }
    public static void main(String args[])
    {
        System.out.println("enter your name");
        Scanner scan = new Scanner(System.in);
        int num1 = scan.nextInt();
        scan.close();
        Demo alu =new Demo();
        alu.add(num1);
    }
}
