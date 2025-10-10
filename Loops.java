import java.util.Scanner;
public class Loops 
{
    public static void main(String a[]) 
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter height of the Box:__");
        int n = s.nextInt();
        System.out.println("Enter Width of the Box:__");
        int w = s.nextInt();
        for(int rows = 1; rows<=n; rows++)
        {
            for(int i =1;i<=w;i++)
                {
                    if(i == 1 || i == w || rows == 1 || rows == n){
                        System.out.print("*");
                    }
                    else
                    {
                         System.out.print(" ");
                    }
                    
                } 
            System.out.println();
        }
        s.close();
    }   
}
