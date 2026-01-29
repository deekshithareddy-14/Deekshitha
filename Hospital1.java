package deeks;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
class Patientzz{
	String name;
	String disease;
	public Patientzz(String name,String disease) {
		this.name=name;
		this.disease=disease;
		
	}
	@Override
	public String toString() {
		return" "+name+"   "+disease;
	}
}
public class Hospital1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer,Patientzz> pats= new HashMap<>();
		Scanner sc=new Scanner(System.in);
		pats.put(101, new Patientzz("aadi","cold"));
		pats.put(102, new Patientzz("janvi","fever"));
		pats.put(103,new Patientzz("sai","malaria"));
		pats.put(104,new Patientzz("ranii3","allergy"));
		System.out.println("how many patients are getting registered?");
		int onboard=sc.nextInt();
		Thread registeredThread = new Thread(() -> {
		    for (int i = 0; i < onboard; i++) {

		        System.out.println("enter the patients ID: ");
		        int id = sc.nextInt();

		        if (pats.containsKey(id)) {
		            System.out.println("a patient already exists with this ID");
		            continue;
		        } else {

		            System.out.println("enter the patients name: ");
		            String name = sc.next();

		            System.out.println("enter the patients disease: ");
		            String disease = sc.next();

		            pats.put(id, new Patientzz( name, disease));
		            System.out.println("patient registered successfully");
		        }
		    }
		});
		 registeredThread.start();

	        try {
	            registeredThread.join();
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }

		System.out.println("kindly choose one : ");
		System.out.println("1.look into the updated patients list");
		System.out.println("2.retrive information of a single patient.");
		System.out.println("3.remove a patient details ");
		System.out.println("4.check if the patient already exists in the regiser");
		System.out.println("5.count total no 0f patients in the register");
		System.out.println("6.clear / delete the whole register.");
		int choice=sc.nextInt();
		switch(choice) {
		case 1 :
			System.out.print(pats);
			break;
		case 2 :
			System.out.println("give the ID of the patient you want information on: ");
			int giveid=sc.nextInt();
			if(pats.containsKey(giveid)) {
				System.out.println("Patient ID"+ giveid +"\t:" + pats.get(giveid));
			}else {
				System.out.println("patient doesnot exist");
			}
			break;
		case 3:
			System.out.println("give the ID of the patient you want information to be deleted: ");
			int deleteid=sc.nextInt();
			if(pats.containsKey(deleteid)) {
				pats.remove(deleteid);
				System.out.println("removed the record");
				System.out.println(pats);
			}else {
				System.out.println("patient doesnot exist");
			}
			break;
		case 4:
			System.out.println("give the ID of the patient you want to check with : ");
			int checkid=sc.nextInt();
			if(pats.containsKey(checkid)) {
				System.out.println("patient exists");
			}else {
				System.out.println("patient doesnot exist");
			}
			break;
		case 5:
			System.out.println(pats.size());
			break;
		case 6:
			pats.clear();
			System.out.println("deleted");
			break;
			
		default :
			System.out.println("not a valid option");
		}
		System.out.println();
		System.out.println("Thank You!");
		sc.close();
	}

}