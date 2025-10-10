import java.util.Scanner;
class Calculator 
{
    int act_tot , tot = 0;
    double avg , percent;
    int[] grades;
    int Sub_no;
    int max;
    public void calc(int grades[], int Sub_no ,  int max)
    {
        tot = 0;
        percent = avg = 0.0;
        this.grades = grades;
        this.Sub_no = Sub_no;
        this.max = max;
        for (int i = 0;i<grades.length;i++)
        {
            tot = tot + grades[i];
        }
        act_tot = Sub_no * max;
        percent = (double) tot/act_tot *100;
        avg = (double) tot/Sub_no;
    }
    public void display()
    {
        for (int i = 0; i<Sub_no; i++)
        {
            System.out.println("Marks obtained from sunject "+(i+1)+" is:__"+grades[i]);
        }
        System.out.println("_____________________________________________________________");
        System.out.println("The Total Marks Obtained Is:__"+tot+"/"+act_tot);
        System.out.println("The Average Marks Is :__"+avg);
        System.out.println("Your Percentage For The Exam Is:__"+percent+"%");
        System.out.println("Your Grade Is: ");
        int val = (int) (percent/10);
        switch (val) {
            case 10:
                System.out.println("Congratulations You Have Got An A+ Grade");
                break;
            case 9:
                System.out.println("Well Done You Got An A Grade");
                break;
            case 8:
                System.out.println("Good Job You Got B Grade");
                break;
            case 7:
                System.out.println("You Made It To C Grade ^_^");
                break;
            case 6:
                System.out.println("Thank God You Passed With D Grade: ");
                break;
            default:
                System.out.println("You Failed ! Better Luck Next Time *_*");
                break;
        }
    }
}
public class Impoeve_Student_Calculator {
    public static void main(String args [])
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter The Number Of Subjects:__");
        int Sub_no = s.nextInt();
        int grades[] = new int[Sub_no];
        System.out.println("Now Tell Me Maximum Marks For Subject:__");
        int max = s.nextInt();
        for (int i =0; i<Sub_no;i++)
        {
            System.out.println("Enter The Obtained Marks For Subject "+(i+1)+" :__");
            int temp = s.nextInt();
            if (temp>max)
            {
                System.out.println("Please Enter Valid Marks!!");
                i--;
            }
            else
            {
                grades[i] = temp;
            }
        }
        Calculator cal = new Calculator();
        cal.calc(grades,Sub_no,max);
        cal.display();
        s.close();
    }
}