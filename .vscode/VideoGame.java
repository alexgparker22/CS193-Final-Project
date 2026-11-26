public class VideoGame {
    private String title;
    private int rating;
    private int hoursPlayed;

    public VideoGame(String title, int rating, int hoursPlayed) {
        this.title = title;
        this.rating = rating;
        this.hoursPlayed = hoursPlayed;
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
        return "VideoGame{" +
                "title='" + title + '\'' +
                ", rating=" + rating +
                ", hoursPlayed=" + hoursPlayed +
                '}';
    }
}