import java.util.Scanner;
class calc
{
    Scanner sc = new Scanner(System.in);
    int height,width;
    public void check(int height,int width)
    {
        this.height = height;
        this.width = width;
        int flag = 0;
        while(flag == 0)
        {
            if(this.height < 2 || this.width < 2)
            {
                System.out.println("Height and width must be higher than 2 !!");
                System.out.println("Would You Like To Re-Enter ? (Y/N):");
                char ch = sc.next().charAt(0);
                ch = Character.toLowerCase(ch);
                if(ch == 'y')
                {
                    System.out.println("Enter height of the Box:__");
                    this.height = sc.nextInt();
                    System.out.println("Enter Width of the Box:__");
                    this.width = sc.nextInt();
                }
                else
                {
                    System.out.println("Exiting The Program....");
                    System.exit(0);
                }
            }
            else
            {
                flag = 1;
            }
        }
    }
    public void box(char symbol)
    {
        for(int rows = 1; rows <= height; rows++)
        {
            for(int col = 1; col <= width; col++)
            {
                if(rows == 1 || rows == height || col == 1|| col == width)
                {
                    System.out.print(symbol);
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
public class Improve_Loop1 {
    public static void main(String args[])
    {
        int height,width;
        char symbol;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter The Height of the Box:__");
        height = s.nextInt();
        System.out.println("Entre the width of the box:__");
        width = s.nextInt();
        System.out.println("Choose a symbol to draw the box:__");
        symbol = s.next().charAt(0);

        calc ob = new calc();
        ob.check(height,width);
        ob.box(symbol);
        s.close();
    }
}
