package test.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.demo.Movie;
import service.demo.MovieService;
import service.demo.MovieServiceImpl;

public class TestMovie {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		MovieService ms = new MovieServiceImpl();
		int ch = 0;
		do
		{
			System.out.println("1.Add Movie :");
			System.out.println("2.Remove movie using movieId :");
			System.out.println("3.Update movie rating :");
			System.out.println("4.Mark movie unavailable :");
			System.out.println("5.Recommend movie based on rating and type :");
			System.out.println("6.Display all movies :");
			System.out.println("7.Display movies by type :");
			System.out.println("8. Display movies with rating above given value :");
			System.out.println("9.Sort movies by duration :");
			System.out.println("10.Search movie by name :");
			System.out.println("11.Exit :");
			
			System.out.println("Enter Your Choice");
			ch = sc.nextInt();
			
			switch(ch)
			{
			case 1->{
				System.out.println("1.Bollywood Movie");
				System.out.println("2.HollyWood Movie");
				int choice = sc.nextInt();
				boolean status = ms.addMovie(choice);
				if(status)
				{
					System.out.println("Movie Added Successfully");
				}
				else
				{
					System.out.println("Movie Not Added");
				}
			}
				
				
			case 2->{
				
				System.out.println("Enter Movie ID");
				int mid = sc.nextInt();
				boolean status = ms.removeById(mid);
				if(status)
				{
					System.out.println("Movie Deleted Successfully");
				}
				else
				{
					System.out.println("Movie Not Deleted");
				}
				
				}
			
			case 3->{
				System.out.println("Enter movie id");
				int mid = sc.nextInt();
				System.out.println("Enter Updated movie rating");
				int upr = sc.nextInt();
				boolean status = ms.updateRating(mid,upr);
				if(status)
				{
					System.out.println("Movie Rating Updated");
				}
				else
				{
					System.out.println("Movie Unavailable");
				}
				
				}
			
			case 4->{
				System.out.println("Enter Movie ID To Change Status");
				int mid = sc.nextInt();
				boolean status = ms.updateStatus(mid);
				
				if(status)
				{
					System.out.println("Movie Status Changed");
				}
				else
				{
					System.out.println("Movie Not Found");
				}
				
				}
			
			case 5->{
				System.out.println("Enter MovieType 1.BollyWood or 2.HollyWood");
				int mty = sc.nextInt();
				System.out.println("Enter Movie Rating");
				int mr = sc.nextInt();
				List<Movie> rec = ms.showRecomendation(mty,mr);
				
				if(rec!=null)
				{
					rec.forEach(System.out::println);
				}
			}
			
			case 6->{
				List<Movie> lm = ms.displayAll();
				if(lm!=null)
				{
					lm.forEach(System.out::println);
				}
				else
				{
					System.out.println("List Empty");
				}
			}
			
			case 7->{
				System.out.println("Enter Movie type 1.Bollywood or 2.Hollywood");
				int mty = sc.nextInt();
				List<Movie> lmt = ms.displayByType(mty);
				if(lmt!=null)
				{
					lmt.forEach(System.out::println);
				}
				else
				{
					System.out.println("List Empty");
				}
			}
			
			case 8->{
				System.out.println("Enter Movie Rating:");
				int mr = sc.nextInt();
				List<Movie> lmt = ms.findByRating(mr);
				if(lmt!=null)
				{
					lmt.forEach(System.out::println);
				}
			}
			
			case 9->{
				List<Movie> sl = ms.sortByDuration();
				if(sl!=null)
				{
					sl.forEach(System.out::println);
				}
				else
				{
					System.out.println("List Empty");
				}
						
			}
			
			case 10->{
				sc.nextLine();
				System.out.println("Enter Movie Name");
				String nm = sc.nextLine();
				List<Movie> s = ms.searchByName(nm);
				if(s!=null)
				{
					s.forEach(System.out::println);
				}
				else
				{
					System.out.println("Movie Not Found");
				}
			}
			
			case 11->{
				System.out.print("Thank You");
				sc.close();
			}
			}
		}while(ch!=11);

	}

}
