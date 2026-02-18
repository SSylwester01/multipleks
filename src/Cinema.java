public class Cinema {
    String name;
    String address;

    Hall[] halls = new Hall[5];
    Movie[] movies = new Movie[10];
    Screening[] screenings = new Screening[10];

    int hallCount = 0;
    int movieCount = 0;
    int screeningCount = 0;

    Cinema(String name, String address) {
        this.name = name;
        this.address = address;
    }

    void addHall(Hall hall) {
        halls[hallCount] = hall;
        hallCount++;
    }

    void addMovie(Movie movie) {
        movies[movieCount] = movie;
        movieCount++;
    }

    void addScreening(Screening screening) {
        screenings[screeningCount] = screening;
        screeningCount++;
    }

    void printProgramme() {
        for (int i = 0; i < screeningCount; i++) {
            System.out.println(screenings[i].movie.title);
        }
    }

    Screening[] getScreenings() {
        return screenings;
    }

    Movie findMovie(String title) {
        for (int i = 0; i < movieCount; i++) {
            if (movies[i].title.contains(title)) {
                return movies[i];
            }
        }
        return null;
    }
}

