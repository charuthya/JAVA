import java.util.Scanner;

public class If_ElseIf {

    public static void main(String[] args) {
        char grade;
        int total,avg,Science;
        Scanner in = new Scanner(System.in);   
        System.out.println("Enter your Tamil mark: ");
        int Tamil = in.nextInt();

        if (Tamil>=35 && Tamil<=100) {System.out.println("Pass");}
        else                         {System.out.println("Fail");}

        if      (Tamil >= 90)  {grade = 'A';} 
        else if (Tamil >= 80)  {grade = 'B';}
        else if (Tamil >= 70)  {grade = 'C';}
        else if (Tamil >= 60)  {grade = 'D';} 
        else if (Tamil >= 50)  {grade = 'E';}
        else if (Tamil >= 40)  {grade = 'F';}
        else                   {grade = 'X';}

        System.out.println("Tamil Grade is: " + grade);
            
       System.out.println("Enter your English mark: ");
        int English = in.nextInt();

        if(English>=35 && English<=100) {System.out.println("Pass");}
        else                             {System.out.println("Fail");}

            if      (English >= 90)  { grade = 'A';}
            else if (English >= 80)  { grade = 'B';}
            else if (English >= 70)  { grade = 'C';} 
            else if (English >= 60)  { grade = 'D';} 
            else if (English >= 50)  { grade = 'E';}
            else if (English >= 40)  { grade = 'F';}
            else                     { grade = 'X';}

        System.out.println("English Grade is: " + grade);
        

        System.out.println("Enter your Maths mark: ");
        int Maths = in.nextInt();

        if(Maths>=35 && Maths<=100) {System.out.println("Pass");}
        else                        {System.out.println("Fail");}

            if      (Maths >= 90)  { grade = 'A';}
            else if (Maths >= 80)  { grade = 'B';}
            else if (Maths >= 70)  { grade = 'C';} 
            else if (Maths >= 60)  { grade = 'D';} 
            else if (Maths >= 50)  { grade = 'E';}
            else if (Maths >= 40)  { grade = 'F';}
            else                   { grade = 'X';}

        System.out.println("Maths Grade is: " + grade);
       

       
        System.out.println("Enter your Science mark (theroy & practical): ");
        int theory =in.nextInt();
        int practical=in.nextInt();
        System.out.println(Science = theory+practical);

        if(Science>=35 && Science<=100) {System.out.println("Pass");}
        else                            {System.out.println("Fail");}

            if      (Science >= 90)   { grade = 'A';}
            else if (Science >= 80)   { grade = 'B';}
            else if (Science >= 70)   { grade = 'C';} 
            else if (Science >= 60)   { grade = 'D';} 
            else if (Science >= 50)   { grade = 'E';}
            else if (Science >= 40)   { grade = 'F';}
            else                      { grade = 'X';}

        System.out.println("Science Grade is: " + grade);

        System.out.println("Enter your Social Science mark: ");
        int SocialScience = in.nextInt();

        if(SocialScience>=35 && SocialScience<=100) {System.out.println("Pass");}
        else                                        {System.out.println("Fail");}

            if      (SocialScience >= 90)  { grade = 'A';}
            else if (SocialScience >= 80)  { grade = 'B';}
            else if (SocialScience >= 70)  { grade = 'C';} 
            else if (SocialScience >= 60)  { grade = 'D';} 
            else if (SocialScience >= 50)  { grade = 'E';}
            else if (SocialScience >=40)   { grade = 'F';}
            else                           { grade = 'X';}

        System.out.println("SocialScience Grade is: " + grade);
         

       total = Tamil + English + Maths + Science + SocialScience;
       avg = total/5;

        if      (avg >= 90)  {grade = 'A';} 
        else if (avg >= 80)  {grade = 'B';} 
        else if (avg >= 70)  {grade = 'C';} 
        else if (avg >= 60)  {grade = 'D';}
        else if (avg >= 50)  {grade = 'E';}
        else if (avg >= 40)  {grade = 'F';}
        else if (avg >= 30)  {grade = 'G';}
        else                 {grade = 'X';}

        System.out.println("--------------------------------------------------");
        System.out.println("Tamil: "+Tamil);
        System.out.println("English: "+English);
        System.out.println("Maths: " +Maths);
        System.out.println("Science: "+Science);
        System.out.println("SocialScience: "+SocialScience);
        System.out.println("Total: "+total);
        System.out.println("Average: "+avg);
        String G = (grade=='A'||grade=='B'||grade=='C'||grade=='D'||grade=='E'||grade=='F'||grade=='G')? "Congratulations you have passed all the Subjects!!" : "Fail Better luck next time";
        System.out.println(G);
    
        in.close();
        
    }
}