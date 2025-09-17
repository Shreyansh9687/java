import java.util.Scanner;

public class factorialrecursion {

    int n;
    static int fact(int n)
    {
        if(n<=0)
        {
            return 1;
        }
        return fact(n-1)*n;
    
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("ENTER NUMBER TO BE CALCULATE FACTORIAL:");
        int n=s.nextInt();
        System.out.println("FACTORIAL IS:"+fact(n));

    }
}

