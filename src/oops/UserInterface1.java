package oops;
import java.util.Scanner;

public class UserInterface1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Endowment Id");
		String id=sc.nextLine();
		System.out.println("Enter Holder Name");
		String name =sc.nextLine();
		System.out.println("Enter Endowment Type");
		String type =sc.nextLine();
		System.out.println("Enter Registration Date");
		String date=sc.nextLine();
		if(type.equals("education")) {
			System.out.println("Enter Educational Institution");
			String institution=sc.nextLine();
			
			System.out.println("Enter Educational Division");
			String division=sc.nextLine();
			
			Endowment ed=new EducationalEndowment(id,name,type,date,institution,division);
			System.out.println("Endowment Amount"+ed.calculateEndowment());
		}
		if(type.equals("health")) {
			System.out.println("Enter Health Care Center");
			String center=sc.nextLine();
			
			System.out.println("Enter Holder Age");
			int age=sc.nextInt();
			
			Endowment hl=new HealthEndowment(id,name,type,date,center,age);
			System.out.println("Endowment Amount"+hl.calculateEndowment());
		}
		sc.close();
		
		
		// TODO Auto-generated method stub

	}

}
