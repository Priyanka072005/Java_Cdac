package com.music.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.music.code.Album;
import com.music.code.Artist;
import com.music.code.Track;
import com.music.dbutil.DButil;

public class Program {

	public static void addAlbum(Scanner sc)  {
		Album album = new Album();
		album.accept(sc);
		
		String sql = "INSERT INTO album(album_id, title) VALUES (?,?)";
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement insert = connection.prepareStatement(sql)){
				insert.setInt(1, album.getAlbum_id());
				insert.setString(2, album.getTitle());
				insert.executeUpdate();
				System.out.println("Album added Successfully");

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public static void addArtist(Scanner sc)  {
		Artist artist = new Artist();
		artist.accept(sc);
		
		String sql = "INSERT INTO artist(artist_id, name) VALUES (?,?)";
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement insert = connection.prepareStatement(sql)){
				insert.setInt(1, artist.getArtist_id());
				insert.setString(2, artist.getName());
				insert.executeUpdate();
				System.out.println("Artist added Successfully");

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void addTrackByArtist(Scanner sc) {
		displayAllArtist();
		System.out.println("Enter the artist_id : ");
		int artist_id = sc.nextInt();
		Track track = new Track();

		track.accept(sc);
		String sql = "INSERT INTO track(track_id,title,album_id,artist_id) VALUES (?,?,?,?)";
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement insert = connection.prepareStatement(sql)){
				insert.setInt(1, track.getTrack_id());
				insert.setString(2, track.getTitle());
				insert.setInt(3, track.getAlbum_id());
				insert.setInt(4, artist_id);
				insert.executeUpdate();
				System.out.println("Track added successfully");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	


	public static void displayAllArtist() {
		String sql = "SELECT * FROM artist ";
		
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement select = connection.prepareStatement(sql)){
				ResultSet rs = select.executeQuery();
				List<Artist> artistList = new ArrayList<>();
				while(rs.next()) {
					Artist artist = new Artist();
					artist.setArtist_id(rs.getInt(1));
					artist.setName(rs.getString(2));
					artistList.add(artist);
				}
				artistList.forEach(a -> System.out.println(a));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void displayAllAlbum() {
		String sql = "SELECT * FROM album ";
		
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement select = connection.prepareStatement(sql)){
				ResultSet rs = select.executeQuery();
				List<Album> albumList = new ArrayList<>();
				while(rs.next()) {
					Album album = new Album();
					album.setAlbum_id(rs.getInt(1));
					album.setTitle(rs.getString(2));
					albumList.add(album);
				}
				albumList.forEach(e -> System.out.println(e));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void displayTracksOfArtist(Scanner sc) {
		System.out.println("Enter the artist id - ");
		int artist_id = sc.nextInt();

		String sql = "SELECT * FROM  track WHERE artist_id = ?";
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement select = connection.prepareStatement(sql)){
				select.setInt(1, artist_id);
				
				ResultSet rs = select.executeQuery();
				List<Track> TrackList = new ArrayList<>();

				while(rs.next()) {
					Track track = new Track();
					track.setTrack_id(rs.getInt(1));
					track.setTitle(rs.getString(2));
					track.setAlbum_id(rs.getInt(3));
					track.setArtist_id(rs.getInt(4));
					TrackList.add(track);
				}
				TrackList.forEach(t -> System.out.println(t));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void displayAllTracks() {
		String sql = "SELECT * FROM track ";
		
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement select = connection.prepareStatement(sql)){
				ResultSet rs = select.executeQuery();
				List<Track> TrackList = new ArrayList<>();
				while(rs.next()) {
					Track track = new Track();
					track.setTrack_id(rs.getInt(1));
					track.setTitle(rs.getString(2));
					track.setAlbum_id(rs.getInt(3));
					track.setArtist_id(rs.getInt(4));
					TrackList.add(track);
				}
				TrackList.forEach(t -> System.out.println(t));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void displayTrackForAlbum(Scanner sc) {
		
		System.out.println("Enter the album id - ");
		int album_id = sc.nextInt();
		

		String sql = "SELECT * FROM  track WHERE album_id = ?";
		try(Connection connection = DButil.getConnection()){
			try(PreparedStatement select = connection.prepareStatement(sql)){
				select.setInt(1,  album_id);
				
				ResultSet rs = select.executeQuery();
				List<Track> TrackList = new ArrayList<>();

				while(rs.next()) {
					Track track = new Track();
					track.setTrack_id(rs.getInt(1));
					track.setTitle(rs.getString(2));
					track.setAlbum_id(rs.getInt(3));
					track.setArtist_id(rs.getInt(4));
					TrackList.add(track);
				}
				TrackList.forEach(t -> System.out.println(t));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static int menu(Scanner sc) {
		System.out.println("--------------------------------------");
		System.out.println("0.Exit");
		System.out.println("1.Add a new album");
		System.out.println("2.Add a new Artist");
		System.out.println("3.Artist add a track for the album");
		System.out.println("4.Display all artist");
		System.out.println("5.Display all album");
		System.out.println("6.View all tracks for a given artist");
		System.out.println("7.Display all tracks");
		System.out.println("8.View all tracks for a given artist");
		System.out.println("--------------------------------------");
		
		System.out.println("Enter your choice : ");
		int choice = sc.nextInt();
		

		return choice;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Artist artist = null;
		int choice;
		
		while((choice = menu(sc)) != 0) {
			switch(choice) {
			case 1 : addAlbum(sc);
			break;
			
			case 2 : addArtist(sc);
			break;
			
			case 3 : addTrackByArtist(sc);
			break;
			
			case 4 : displayAllArtist();
			break;
			
			case 5 : displayAllAlbum();
			break;
			
			case 6 : displayTracksOfArtist(sc);
			break;
			
			case 7 : displayAllTracks();
			break;
			
			case 8 : displayTrackForAlbum(sc);
			break;
			
			default : System.out.println("Invalid choice!");
			}
		}
		sc.close();
		System.out.println("Exit!!!");
		
	}

}
