import java.util.Scanner;

public class Grade1 {

    public static void main(String[] args) {
        char grade;
        int total,avg;
        Scanner in = new Scanner(System.in);   
        System.out.println("Enter your Tamil mark: ");
        int Tamil = in.nextInt();
        
        System.out.println("Enter your English mark: ");
        int English = in.nextInt();

        System.out.println("Enter your Maths mark: ");
        int Maths = in.nextInt();
        
        System.out.println("Enter your Science mark: ");
        int Science = in.nextInt(); 

        System.out.println("Enter your Social Science mark: ");
        int SocialScience = in.nextInt();
        
        if(Tamil >=35 && English>=35 && Maths>=35 && Science>=35 && SocialScience>=35   &&  Tamil<=100&& English<=100 && Maths<=100 && Science<=100 && SocialScience<=100)
        {
            System.out.println("Pass");
            if (Tamil>= 90 && English>=90 && Maths>=90 && Science>=90 && SocialScience>=90) {
            System.out.println("A Grade");
        } else if (Tamil>= 80 && English>=80 && Maths>=80 && Science>=80 && SocialScience>=80) {
            System.out.println("B Grade");
        } else if (Tamil >= 70 && English>=70 && Maths>=70 && Science>=70 && SocialScience>=70) {
            System.out.println("C Grade");
        } else if (Tamil >= 60 && English>=60 && Maths>=60 && Science>=60 && SocialScience>=60) {
            System.out.println("D Grade");
        } else if (Tamil >= 50 && English>=50 && Maths>=50 && Science>=50 && SocialScience>=50) {
            System.out.println("E Grade"); 
        } else {
            System.out.println("F Grade");
        }

        // System.out.println("Tamil Grade:" +grade);
        // System.out.println("English Grade:" +grade);
        // System.out.println("Maths Grade:" +grade);
        // System.out.println("Science Grade:" +grade);
        // System.out.println("SocialScience Grade:" +grade);

        }
        else{
            System.out.println("Fail");
        if (Tamil>= 90 ||English>=90 || Maths>=90 ||Science>=90 || SocialScience>=90) {
            grade = 'A';
        } else if (Tamil>= 80 ||English>=80 || Maths>=80 || Science>=80 || SocialScience>=80) {
            grade = 'B';
        } else if (Tamil >= 70 || English>=70 || Maths>=70 || Science>=70 ||SocialScience>=70) {
            grade = 'C';
        } else if (Tamil >= 60 || English>=60 || Maths>=60 || Science>=60 || SocialScience>=60) {
            grade = 'D';
        } else if (Tamil >= 50 || English>=50 || Maths>=50 || Science>=50 || SocialScience>=50) {
            grade = 'E';
        } else if(Tamil >= 50 || English>=50 || Maths>=50 || Science>=50 || SocialScience>=50) {
            grade = 'F';
        }
        else{
            grade='X';
        }
        }

       total = Tamil + English + Maths + Science + SocialScience;
       System.out.println("Total: " +total);
       avg = total/5;
       System.out.println("Average: " +avg);

        if (avg>= 90) {
            grade = 'A';
        } else if (avg >= 80) {
            grade = 'B';
        } else if (avg >= 70) {
            grade = 'C';
        } else if (avg >= 60) {
            grade = 'D';
        } else if (avg >= 50) {
            grade = 'E';
        } else if (avg>=40){
            grade = 'F';
        }
        else if (avg>=30){
            grade='G';
        }
        else{
            grade='X';
        }
        System.out.println("--------------------------------------------------");
        
        // System.out.println("Tamil: "+Tamil+ "Grade:");
        // System.out.println("English: "+English);
        // System.out.println("Maths: " +Maths);
        // System.out.println("Science: "+Science);
        // System.out.println("SocialScience: "+SocialScience);
        // System.out.println("Total: "+total);
        // System.out.println("Average: "+avg);
        // System.out.println("Your Grade is: " + grade);

    
        in.close();
        
    }
}
