import java.io.*;
import java.util.*;
public class VideoGame implements Serializable {
    private String title;
    private int rating;
    private int hoursPlayed;
    private String review;

    public VideoGame(String title, int rating, int hoursPlayed) {
        this.title = title;
        this.rating = rating;
        this.hoursPlayed = hoursPlayed;
        review = "";
    }

    public void setReview(String review) {
        this.review = review;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
    public void setHoursPlayed(int hoursPlayed) {
        this.hoursPlayed = hoursPlayed;
    }

    public String getReview() {
        return review;
    }

    public String getTitle() {
        return title;
    }

    public int getRating() {
        return rating;
    }

    public int getHoursPlayed() {
        return hoursPlayed;
    }

    @Override
    public String toString() {
        return  title +
                ": " + rating + "/10, " +
                hoursPlayed + " hours played" +
                (review != null && !review.isEmpty() ? ", Review: " + review : "");
    }
}