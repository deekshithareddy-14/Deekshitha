package deeks;

import java.util.*;
public class TreeMapExample {
public static void main(String[] args)
{
TreeMap<Integer, String>Employee=new TreeMap<>(Comparator.reverseOrder());
Employee.put(101, " Vani ");
Employee.put(102, " Sanya ");
Employee.put(103, " Ritu ");
Employee.put(104, " Sai ");
		
System.out.println(Employee);
		
 
}
}