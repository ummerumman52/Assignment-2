import java.util.Scanner;

public class BinaryCOnversion_String
{
    public static void main(String[] args) 
    {     
        Scanner inp=new Scanner(System.in);
        System.out.println("Enter an integer"); 
        int num=inp.nextInt();
        String R = getBinaryString(num);
         // Printing the returned string
        System.out.println("Binary String: " + R);
         inp.close(); 
    }   
    
    public static String getBinaryString(int num) 
    {
        if (num == 0) return "0";
        String s = "";
        while (num > 0)
            {
            s = (num % 2) + s;
            num /= 2;
            }
       return s;
    }
}
