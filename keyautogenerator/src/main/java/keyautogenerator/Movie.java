package keyautogenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "movie_details")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int movieId;

    private String name;
    private int collections;

    // Getters & Setters
    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCollections() {
        return collections;
    }

    public void setCollections(int collections) {
        this.collections = collections;
    }

    // Constructors
    public Movie(String name, int collections) {
        this.name = name;
        this.collections = collections; // ✅ fixed bug
    }

    public Movie() {
        // Default constructor required by JPA
    }

    @Override
    public String toString() {
        return "Movie [movieId=" + movieId + ", name=" + name + ", collections=" + collections + "]";
    }
}
