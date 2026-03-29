import java.util.Scanner;
public class BinaryConversion_Array
{
    public static void main(String[] args) 
    {
        /*Part B */
        Scanner inp=new Scanner(System.in);
        System.out.println("Enter an integer"); 
        int num=inp.nextInt();
        int[] result = getBinaryArray(num);
            System.out.print("Binary Array: ");
            for (int bit : result) 
                {
                    System.out.print(bit);
                }
            System.out.println();
            inp.close();
    }
     public static int[] getBinaryArray(int num) 
    {
        if (num == 0) return new int[]{0};
        int size = 0;
        int temp = num;
        while (temp > 0) { temp /= 2; size++; }
        int[] array = new int[size];
        for (int i = size - 1; i >= 0; i--) 
            {
            array[i] = num % 2;
            num /= 2;
            }
        return array;
    }
}
