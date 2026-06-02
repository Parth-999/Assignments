package dao.demo;

import java.util.*;

import model.demo.Bollywood;
import model.demo.Hollywood;
import model.demo.Movie;

public class MovieDaoImpl implements MovieDao {
	
	static Map<Integer,Movie> mmap = new TreeMap<>();

	@Override
	public boolean save(Movie m) {
		// TODO Auto-generated method stub
		
		if(m!=null)
		{
			mmap.put(m.getMovieId(), m);
			return true;
		}
		
		
		return false;
	}

	@Override
	public boolean removeId(int mid) {
		
		if(mmap.containsKey(mid)) {
			mmap.remove(mid);
			return true;
		}
		
		return false;
	}

	@Override
	public boolean updateMrating(int mid, int upr) {
		
		if(mmap.containsKey(mid)) {
			Movie m = mmap.get(mid);
			m.setRating(upr);
			return true;
		}
		
		return false;
	}

	@Override
	public boolean updateMstatus(int mid) {
		
		if(mmap.containsKey(mid))
		{
			Movie m = mmap.get(mid);
			
			if(m.getStatus().equalsIgnoreCase("Active"))
			{
				m.setStatus("Inactive");
				return true;
			}else
			{
				m.setStatus("Active");
				return true;
			}
			
		}
		return false;
	}

	@Override
	public List<Movie> recomendation(int mty, int mr) {
		List<Movie> result = new ArrayList<>();
		
		for(Movie m : mmap.values())
		{
			if(mty==1 && m instanceof Bollywood && m.getRating()==mr)
			{
				result.add(m);
			}else if(mty==2 && m instanceof Hollywood && m.getRating()==mr)
			{
				result.add(m);
			}
		}
		return result;
	}

	@Override
	public List<Movie> getAll() {
		List<Movie> display = new ArrayList<Movie>();
		
		for(Integer k : mmap.keySet())
		{
			display.add(mmap.get(k));
		}
		
		return display;
	}

	@Override
	public List<Movie> movieType(int mty) {
		
		List<Movie> dmty = new ArrayList<>();
		
		for(Movie m : mmap.values())
		{
			if(mty==1 && m instanceof Bollywood )
			{
				dmty.add(m);
			}else if(mty==2 && m instanceof Hollywood )
			{
				dmty.add(m);
			}
		}
		return dmty;
	}

	@Override
	public List<Movie> getByRating(int mr) {
		
		List<Movie> lr = new ArrayList<>();
		
		for(Movie m : mmap.values())
		{
			if(m.getRating()>mr)
			{
				lr.add(m);
			}
		}
		
		return lr;
	}

	@Override
	public List<Movie> getSorted() {
		
		List<Movie> sl = new ArrayList<>(mmap.values());
		
		sl.sort(Comparator.comparingDouble(Movie::getDuration));
		
		return sl;
	}

	@Override
	public List<Movie> getMovie(String nm) {
		
		List<Movie> sm = new ArrayList<>();
		
		for(Movie m : mmap.values())
		{
			if(m.getMovieName().equalsIgnoreCase(nm))
			{
				sm.add(m);
			}
		}
		return sm;
	}

}
