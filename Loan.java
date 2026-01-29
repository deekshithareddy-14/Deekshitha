package deekshitha;
import java.util.*;
public class Loan {
public static void main(String[] args) {
Integer age = 30;
Integer cibilScore = 750;
ArrayList<Double> monthlyIncomes = new ArrayList<>();
monthlyIncomes.add(5000.00);
monthlyIncomes.add(6000.50);
monthlyIncomes.add(4500.00);
double totalIncome = 0;
for (Double income : monthlyIncomes) {
totalIncome += income;
}
if (age.intValue() > 25 && cibilScore.compareTo(700) > 0 && totalIncome >= 10000.0) {
System.out.println("Customer is eligible for a loan.");
} else {
System.out.println("Customer is not eligible for a loan.");
}
}
}
