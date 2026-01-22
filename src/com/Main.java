package com;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static DatabaseManager db = new DatabaseManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Cinema Booking System ===\n");

        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            switch (choice) {
                case 1:
                    addMovie();
                    break;
                case 2:
                    viewAllMovies();
                    break;
                case 3:
                    updateMovie();
                    break;
                case 4:
                    deleteMovie();
                    break;
                case 5:
                    addViewer();
                    break;
                case 6:
                    viewAllViewers();
                    break;
                case 7:
                    System.out.println("\nExiting... Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("\nInvalid choice! Try again.\n");
            }
        }
    }

    private static void showMenu() {
        System.out.println("========== MENU ==========");
        System.out.println("1. Add Movie");
        System.out.println("2. View All Movies");
        System.out.println("3. Update Movie Rating");
        System.out.println("4. Delete Movie");
        System.out.println("5. Add Viewer");
        System.out.println("6. View All Viewers");
        System.out.println("7. Exit");
        System.out.println("==========================");
        System.out.print("Enter your choice: ");
    }

    // Добавить фильм
    private static void addMovie() {
        System.out.println("\n--- Add New Movie ---");

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter duration (minutes): ");
        int duration = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter rating (0.0-10.0): ");
        double rating = scanner.nextDouble();
        scanner.nextLine(); // очистка буфера

        Movie movie = new Movie(title, genre, duration, rating);
        db.addMovie(movie);
        System.out.println();
    }

    // Показать все фильмы
    private static void viewAllMovies() {
        System.out.println("\n--- All Movies ---");
        List<Movie> movies = db.getAllMovies();

        if (movies.isEmpty()) {
            System.out.println("No movies found.");
        } else {
            for (Movie movie : movies) {
                System.out.println("ID: " + movie.getMovieId() + " | " + movie);
            }
        }
        System.out.println();
    }

    // Изменить рейтинг фильма
    private static void updateMovie() {
        System.out.println("\n--- Update Movie Rating ---");

        viewAllMovies();

        System.out.print("Enter movie ID to update: ");
        int movieId = scanner.nextInt();

        System.out.print("Enter new rating (0.0-10.0): ");
        double newRating = scanner.nextDouble();
        scanner.nextLine(); // очистка буфера

        db.updateMovieRating(movieId, newRating);
        System.out.println();
    }

    // Удалить фильм
    private static void deleteMovie() {
        System.out.println("\n--- Delete Movie ---");

        viewAllMovies();

        System.out.print("Enter movie ID to delete: ");
        int movieId = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        db.deleteMovie(movieId);
        System.out.println();
    }

    // Добавить зрителя
    private static void addViewer() {
        System.out.println("\n--- Add New Viewer ---");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();

        Viewer viewer = new Viewer(firstName, lastName, email, phone);
        db.addViewer(viewer);
        System.out.println();
    }

    // Показать всех зрителей
    private static void viewAllViewers() {
        System.out.println("\n--- All Viewers ---");
        List<Viewer> viewers = db.getAllViewers();

        if (viewers.isEmpty()) {
            System.out.println("No viewers found.");
        } else {
            for (Viewer viewer : viewers) {
                System.out.println("ID: " + viewer.getViewerId() + " | " + viewer);
            }
        }
        System.out.println();
    }
}