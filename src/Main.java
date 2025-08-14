import java.sql.SQLException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			while(true)
			{
			DBClass db=new DBClass();
			Scanner sc=new Scanner(System.in);
			System.out.println("\n\nAPPLICATION DASHBOARD\n\n");
			System.out.println("\n1.Add\n2.View\n3.Detail\n4.Edit\n5.Remove\n0.Exit \nEnter your choice :");
			int ch=sc.nextInt();
			sc.nextLine();
			
			if(ch==1)
			{
				System.out.println("\n\nStudent Registeration log :\n\n");
				System.out.println("Enter the name :");
				String n=sc.nextLine();
				
				System.out.println("Enter the DOB :");
				String d=sc.nextLine();
				
				System.out.println("Enter the Gender(M/F) :");
				String g=sc.nextLine();
				
				System.out.println("Enter the Course :");
				String c=sc.nextLine();
				
				System.out.println("Enter the Fees :");
				int f=sc.nextInt();
				
				int r=db.add(n,d,g,c,f);
				System.out.println(r!=0 ? "Added Successfully":"Failed");
				
				
			}
			
			else if(ch==2)
			{
				System.out.println("\n\nStudent Registerated log :\n\n");
				db.view();
			}
			
			else if(ch==3)
			{
				System.out.println("Student detail log :");
				System.out.println("enter Student Regno : ");
				int id=sc.nextInt();
				db.view(id);
			}
			
			else if(ch==4)
			{
				System.out.println("\n\nProduct Modification Log\n\n");
				System.out.print("Enter ID to be Updated : ");
				int i=sc.nextInt();
				
				System.out.print("Enter updated fee  : ");
				int f=sc.nextInt();
				
				int r=db.edit(i,f);
				System.out.println(r!=0 ? "Added Successfully":"Failed");
				
			}
			
			else if(ch==5)
			{
				System.out.println("\n\nProduct Removal Log\n\n");
				System.out.print("Enter ID to remove the data : ");
				int i=sc.nextInt();
				int r=db.remove(i);
				System.out.println(r!=0 ? "Added Successfully":"Failed");
			}
			
			else if(ch==0)
			{
				System.out.println("\n\nApp close\n\n");
				break;
			}
			
			else
			{
				System.out.println("\n\nInvalid option\n\n2"
						+ "");
			}
			
			
		}
			
			
		}
		catch(SQLException e)
		{
			System.out.println("Error : "+e);
		}

	}

}
