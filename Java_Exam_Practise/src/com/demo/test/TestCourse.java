package com.demo.test;
import com.demo.model.*;
import java.util.*;

public class TestCourse {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		LinkedList<Course> cl = new LinkedList<>();
		
		int ch ;
		
		do
		{
			System.out.println("1.Add new Course");
			System.out.println("2.Remove course using courseId");
			System.out.println("3.Update course fees");
			System.out.println("4.Activate/Deactivate course (change status)");
			System.out.println("5.Enroll in course based on type and duration");
			System.out.println("6.Display all courses");
			System.out.println("7.Display courses by type");
			System.out.println("8.Display courses with fees less than given value");
			System.out.println("9.Sort courses by duration");
			System.out.println("10.Search course by name");
			System.out.println("11.Exit");
			
			System.out.println("Enter a Choice :");
			ch=sc.nextInt();
			
			
			switch(ch)
			{
			case 1:
				System.out.println("Select 1.Online Course or 2.Offlin Course");
				int co = sc.nextInt();
				
				
				
				if(co==1)
				{
					System.out.println("Course ID :");
					int cid = sc.nextInt();
					System.out.println("Course Name :");
					String cname = sc.next();
					System.out.println("Course Duration :");
					int cd = sc.nextInt();
					System.out.println("Course Fees :");
					double fees = sc.nextDouble();
					System.out.println("Course Platform :");
					String platform = sc.next();
					System.out.println("Instructor Name :");
					String instructornm = sc.next();
					
					cl.add(new OnlineCourse(cid,cname,cd,fees,"Active",platform,instructornm));
				}
				else
				{
					System.out.println("Course ID :");
					int cid = sc.nextInt();
					System.out.println("Course Name :");
					String cname = sc.next();
					System.out.println("Course Duration :");
					int cd = sc.nextInt();
					System.out.println("Course Fees :");
					double fees = sc.nextDouble();
					System.out.println("ClassRoom No. :");
					int cno = sc.nextInt();
					System.out.println("Location :");
					String loc = sc.next();
					
					cl.add(new OfflineCourse(cid,cname,cd,fees,"Active",cno,loc));
				}
				break;
				
			case 2:
				System.out.println("Enter CourseID :");
				int crid = sc.nextInt();
				
				boolean removed = cl.removeIf(c->c.getCourseId()==crid);
			
				if(!removed)
				{
					
					System.out.println("CourseID Not Found");
				}
				
				break;
				
			case 3:
				System.out.println("Enter CourseID :");
				int cfid = sc.nextInt();
				boolean found = false;
				for(Course c : cl)
				{
					if(c.getCourseId()==cfid)
					{
						System.out.println("Set Updated Fees :");
						double uf = sc.nextDouble();
						c.setFees(uf);
						found = true;
					}
				}
				if (!found) System.out.println("Course not found");
                break;
				
			case 4:
				System.out.println("Enter CourseID :");
				int stcid = sc.nextInt();
				boolean statusfound = false;
				
				for(Course c: cl)
				{
					if(c.getCourseId()==stcid)
					{
						if(c.getStatus().equals("Active"))
						{
							c.setStatus("Deactive");
						}else
						{
							c.setStatus("Active");
						}
					}
				}
				 if (!statusfound) System.out.println("Course not found");
                 break;
				
			case 5:
				System.out.println("Enter Your Course Type:");
				String ct = sc.next();
				System.out.println("Enter Your Duration:");
				int cd = sc.nextInt();
				
				for(Course c : cl)
				{
					if(c.getClass().getSimpleName().equalsIgnoreCase(ct)&&c.getDuration()==cd)
					{
						System.out.println("Enrolled in : " + c);
					}
				}
				break;
				
				
			case 6:
				cl.forEach(System.out::println);
				break;
				
			case 7:
				System.out.println("Choose Course Type : 1.Online Course  or 2.Offline Course");
				int ctype = sc.nextInt();
				
				
				for(Course c : cl)
				{
					if(ctype==1 && c instanceof OnlineCourse)
					{
						System.out.println(c);
					}else if(ctype==2 && c instanceof OfflineCourse)
					{
						System.out.println(c);
					}
				}
				break;
				
			case 8:
				System.out.println("Enter Your Fees limit :");
				double fees = sc.nextDouble();
				
				for(Course c: cl)
				{
					if(c.getFees()<fees)
					{
						System.out.println(c);
					}
				}
				break;
				
			case 9:
				cl.sort(Comparator.comparingInt(Course::getDuration));
				cl.forEach(System.out::println);
				
				break;
				
			case 10:
				System.out.println("Enter Course Name :");
				String cnm = sc.next();
				
				for(Course c: cl)
				{
					if(c.getCourseName().equalsIgnoreCase(cnm))
					{
						System.out.println(c);
					}
				}
				break;
				
			case 11:
				System.out.println("Thank You");
				sc.close();
				System.exit(0);
				break;
				
			default:
				System.out.println("Invalid Choice");
			}
		
	}while(ch!=11);

	}

}
