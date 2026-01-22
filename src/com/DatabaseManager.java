package com;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    // Данные для подключения к базе данных
    private static final String URL = "jdbc:postgresql://localhost:4112/opp project";
    private static final String USER = "postgres";
    private static final String PASSWORD = "100208Knn";

    // Метод для подключения к базе данных
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ===== ОПЕРАЦИИ С MOVIE =====

    // CREATE - Добавить фильм
    public void addMovie(Movie movie) {
        String sql = "INSERT INTO Movie (title, genre, duration, rating) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, movie.getTitle());
            stmt.setString(2, movie.getGenre());
            stmt.setInt(3, movie.getDuration());
            stmt.setDouble(4, movie.getRating());

            stmt.executeUpdate();
            System.out.println("com.Movie added: " + movie.getTitle());

        } catch (SQLException e) {
            System.out.println("Error adding movie: " + e.getMessage());
        }
    }

    // READ - Получить все фильмы
    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM Movie";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setMovieId(rs.getInt("movie_id"));
                movie.setTitle(rs.getString("title"));
                movie.setGenre(rs.getString("genre"));
                movie.setDuration(rs.getInt("duration"));
                movie.setRating(rs.getDouble("rating"));
                movies.add(movie);
            }

        } catch (SQLException e) {
            System.out.println("Error getting movies: " + e.getMessage());
        }
        return movies;
    }

    // UPDATE - Изменить рейтинг фильма
    public void updateMovieRating(int movieId, double newRating) {
        String sql = "UPDATE Movie SET rating = ? WHERE movie_id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, newRating);
            stmt.setInt(2, movieId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("com.Movie rating updated!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating movie: " + e.getMessage());
        }
    }

    // DELETE - Удалить фильм
    public void deleteMovie(int movieId) {
        String sql = "DELETE FROM Movie WHERE movie_id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, movieId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("com.Movie deleted!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting movie: " + e.getMessage());
        }
    }

    // ===== ОПЕРАЦИИ С VIEWER =====

    // CREATE - Добавить зрителя
    public void addViewer(Viewer viewer) {

        String sql = "INSERT INTO Viewer (first_name, last_name, email, phone) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, viewer.getFirstName());
            stmt.setString(2, viewer.getLastName());
            stmt.setString(3, viewer.getEmail());
            stmt.setString(4, viewer.getPhone());

            stmt.executeUpdate();
            System.out.println("com.Viewer added: " + viewer.getFirstName());

        } catch (SQLException e) {
            System.out.println("Error adding viewer: " + e.getMessage());
        }
    }

    // READ - Получить всех зрителей
    public List<Viewer> getAllViewers() {
        List<Viewer> viewers = new ArrayList<>();
        String sql = "SELECT * FROM Viewer";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Viewer viewer = new Viewer();
                viewer.setViewerId(rs.getInt("viewer_id"));
                viewer.setFirstName(rs.getString("first_name"));
                viewer.setLastName(rs.getString("last_name"));
                viewer.setEmail(rs.getString("email"));
                viewer.setPhone(rs.getString("phone"));
                viewers.add(viewer);
            }

        } catch (SQLException e) {
            System.out.println("Error getting viewers: " + e.getMessage());
        }
        return viewers;
    }
}