import java.util.*;
public class List {
    private String name;
    private ArrayList<VideoGame> games;

    public List(String name) {
        this.name = name;
        this.games = new ArrayList<VideoGame>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<VideoGame> getGames() {
        return games;
    }

    public void addGame(VideoGame game) {
        games.add(game);
    }

    @Override
    public String toString() {
        return "List{" +
                "name='" + name + '\'' +
                ", games=" + games +
                '}';
    }
}