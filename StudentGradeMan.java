import java.util.Scanner;
public class StudentGradeMan {

    public static double getAverage(double g1, double g2, double g3) {
        
        return (g1 + g2 + g3)/3;
        



    }


public static String getRemarks(double Average) {

    if (Average >= 60) {
    return("Passed");
    } else {
    return("Failed");
    }

}


public static void displayResult(double Average) {
    System.out.println("OUTPUT:");
    System.out.println("------------------------------");
    System.out.println("Report Summary");
    System.out.printf("Average is : %.2f%n", Average);
    System.out.println("Remarks : " + getRemarks(Average));
    System.out.println("------------------------------");


}



public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("OUTPUT:");
    System.out.println("----------------------");
    System.out.print("Enter Grade 1 : ");
    double g1 = sc.nextDouble();
    System.out.print("Enter Grade 2 : ");
    double g2 = sc.nextDouble();
    System.out.print("Enter Grade 3 : ");
    double g3 = sc.nextDouble();

     displayResult(getAverage( g1,  g2,  g3));


}
}