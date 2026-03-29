import java.util.Scanner;

public class BinaryConversion
{
    public static void main(String[] args) 
    {
        Scanner inp=new Scanner(System.in);
        System.out.println("Enter an integer"); 
        int num=inp.nextInt();
        /*Part A */
        String binary="";
        int A=num;
        if(num==0)
        {
            binary="0";
        }
        else
        {
        while(A>0)
            {
                int reminder=A%2;
                binary= reminder+ binary;
                A=A/2;
            }
        }
        System.out.println("binary representation of the num is: "  +binary);
            inp.close();
    }
}

