import java.util.Scanner;
public class StudInfo {
    public static double getAverage(double grade1, double grade2, double grade3) {
 
        return (grade1 + grade2 + grade3) /3;
    }
 
    public static void getEqui(double average, char letgrades) {
 
        switch(letgrades) {
            case 'L' : case 'l' : {
                if (average >=90) {
                    System.out.println("A");
                }
                break;
            }
            case 'N' : case 'n' : {
                if (average >= 83) {
                    System.out.println("B");
                }
                break;
            }
            case 'M' : case 'm' : {
                if (average >=  75) {
                    System.out.println("C");
                }
                break;
            }
            case 'O' : case 'o' : {
                if (average >= 60) {
                    System.out.println("D");
                }
                break;
            }
            case 'P' : case 'p' : {
                if (average < 60) {
                    System.out.println("F");
                }
            }
        }
    }
 
    public static void getNum(double average, double num) {
 
        if (average >= 96) {
            System.out.println("4.00");
        } else if (average >= 90) {
            System.out.println("3.50");
        } else if (average >= 84) {
            System.out.println("3.00");
        } else if (average >= 77) {
            System.out.println("2.50");
        } else if (average >= 70) {
            System.out.println("2.00");
        } else {
            System.out.println("1.00");
        }
 
    }
 
    public static String getRemarks(double average) {
 
        if (average >= 60) {
            return "Passed";
        } else {
            return "Failed";
        }
    }
 
    public static void displayResult(double Ave, char letgrades, String name, int stunum, String course, String year) {
        System.out.println("===============================");
        System.out.println("Student Details: ");
        System.out.println("Student Number: " + stunum);
        System.out.println("Course:" + course);
        System.out.println("Year Level:" + year);
        System.out.println("Full Name: " + name);
        System.out.println("===============================");
        System.out.printf("Average is: %.2f%n", Ave);
        System.out.println("Letter grade is: " + letgrades);
        System.out.println("Remarks : " + getRemarks(Ave));
    }
 
   
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter Student Number: ");
        int stunum = sc.nextInt();
 
        System.out.print("Enter Student Name: ");
        String name = sc.next();
       
 
        System.out.print("Enter course: ");
        String course = sc.next();
 
 
        System.out.print("Enter Year Level: ");
        String year = sc.next();
 
        System.out.print("Grade 1: ");
        double grade1 = sc.nextDouble();
 
        System.out.print("Grade 2: ");
        double grade2 = sc.nextDouble();
       
        System.out.print("Grade 3: ");
        double grade3 = sc.nextDouble();
 
        double b = getAverage(grade1, grade2, grade3);
        String remarks = getRemarks(b);
        displayResult(b, remarks.charAt(0), name, stunum, course, year);
       
 
 
       
    }
   
}