import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
     
        try ( 
                Scanner scanner = new Scanner(System.in)) {
            
            System.out.print("Enter principal amount: ");
            double principal = scanner.nextDouble();
            
            System.out.print("Enter annual interest rate (%): ");
            double annualInterestRate = scanner.nextDouble();
            
            double rateAsDecimal = annualInterestRate / 100.0;
           
            int timeInYears = 1;
           
            double interest = principal * rateAsDecimal * timeInYears;
           
            System.out.println(); 
            System.out.printf("Interest for one year: %.2f%n", interest);
           
        }
    }
}
