import java.util.Scanner;
class Calculator {
     int tot, act_tot ;
     double avg, percent;
    int[] grades ; int sub_no ;
    public void calc (int grades[], int sub_no)
    {
        this.grades = grades;
        this.sub_no = sub_no;
        tot = 0;
        act_tot = sub_no*100;
        avg = 0.0;
        percent = 0.0;
        for (int i = 0;i<grades.length;i++)
        {
            tot = tot + grades[i];
        }
        avg =(double) tot/sub_no;
        percent = (double) tot/act_tot*100;
    }
    public void display()
    {
        for(int i =0;i<sub_no;i++)
        {
            System.out.println(" ");
            System.out.println("Marks Obtained From Subject "+ (i+1) +" is:__"+grades[i]);
        }
        System.out.println("-----------------------------------------------------------");
        System.out.println("The Total Marks Obtained Is:__"+tot+"/"+act_tot);
        System.out.println("The Average Marks is:__"+avg);
        System.out.println("Your Percentage For The Exam Is:__"+percent+"%");
        System.out.println("As Per The Percentage Your Grade Is:__");
        int val = (int) (percent/10);
        switch (val) {
            case 10:
            case 9:
            System.out.println("Congratulations You Have Got An A+ Grade");
            break;
            case 8:
            System.out.println("Well Done You Got An A grade");
            break;
            case 7:
            System.out.println("Good Job You Got B Grade");
            break;
            case 6:
            System.out.println("You Made It To C Grade ^_^");
            break;
            case 5:
            System.out.println("Thank God You Passed With D Grade: ");
            break;
            default:
            System.out.println("You Failed ! Better Luck Next Time *_*");
            break;
    }
}
}
public class StudentCalculator {
     public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome To Student Grade Calculator");
        System.out.println("Now Then What Should I Call You ? :");
        String name = sc.nextLine();
        System.out.print("Ok Mr/Ms."+name+" Now Tell How Many Subjects Are We Talking About :");
        int sub_no = sc.nextInt();
        System.out.println(" ");
        int grades[] = new int[sub_no];
        for (int i =0;i<sub_no;i++)
        {
            System.out.println("Enter "+(i+1)+" Subject Marks :__");
            grades[i] = sc.nextInt();
        }
        Calculator obj = new Calculator();
        obj.calc(grades,sub_no);
        obj.display();
        sc.close();
    }

}
