package service.demo;

import java.util.List;
import java.util.Scanner;

import dao.demo.MovieDao;
import dao.demo.MovieDaoImpl;
import model.demo.Bollywood;
import model.demo.Hollywood;
import model.demo.Movie;

public class MovieServiceImpl implements MovieService{
	
	private MovieDao mdao;

	public MovieServiceImpl() {
		mdao = new MovieDaoImpl();
	}
	
	
	public boolean addMovie(int ch)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Movie ID :");
		int mid = sc.nextInt();
		System.out.println("Enter Movie Name :");
		sc.nextLine();
		String mnm = sc.nextLine();
		System.out.println("Enter Movie Duration :");
		double md = sc.nextDouble();
		System.out.println("Enter Movie Rating :");
		int mr = sc.nextInt();
		System.out.println("Enter Movie Status :");
		sc.nextLine();
		String ms = sc.nextLine();
		
		Movie m =null;
		if(ch==1)
		{
			System.out.println("Enter Language:");
			String ml = sc.nextLine();
			System.out.println("Enter Lead Actor:");
			String mla = sc.nextLine();
			m= new Bollywood(mid,mnm,md,mr,ms,ml,mla);
			
		}else
		{
			System.out.println("Enter StudioName:");
			sc.nextLine();
			String msm = sc.nextLine();
			System.out.println("Enter Budget:");
			double mb = sc.nextDouble();
			m= new Hollywood(mid,mnm,md,mr,ms,msm,mb);
	
		}
		
		return mdao.save(m);
	}


	@Override
	public boolean removeById(int mid) {
		return mdao.removeId(mid);
	}


	@Override
	public boolean updateRating(int mid, int upr) {
		return mdao.updateMrating(mid,upr);
	}


	@Override
	public boolean updateStatus(int mid) {
		return mdao.updateMstatus(mid);
	}


	@Override
	public List<Movie> showRecomendation(int mty, int mr) {
		return mdao.recomendation(mty,mr);
	}


	@Override
	public List<Movie> displayAll() {
		return mdao.getAll();
	}


	@Override
	public List<Movie> displayByType(int mty) {
		return mdao.movieType(mty);
	}


	@Override
	public List<Movie> findByRating(int mr) {
		return mdao.getByRating(mr);
	}


	@Override
	public List<Movie> sortByDuration() {
		return mdao.getSorted();
	}


	@Override
	public List<Movie> searchByName(String nm) {
		return mdao.getMovie(nm);
	}
	
	

}
