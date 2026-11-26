import java.lang.io.*;
import java.util.*;
void main() {
    ArrayList<VideoGame> games = new ArrayList<VideoGame>();
    ArrayList<List> lists = new ArrayList<List>();
    boolean running = true;

    while(running) {
        String choice = IO.readln("1. Add Game\n2. Edit Game\n3. View Games\n4. Add List\n5. Edit List\n6. View List\n7. Exit\n");
        switch(choice) {
            case "1": {
                // Add Game
                try {
                    String title = IO.readln("Enter Game Title: ");
                    for(VideoGame game : games) {
                        if(game.getTitle().equalsIgnoreCase(title)) {
                            IO.println("Game already exists!");
                            return;
                        }
                    }
                    int rating = Integer.parseInt(IO.readln("Enter Game Rating: "));
                    int releaseYear = Integer.parseInt(IO.readln("Enter Release Year: "));
                    games.add(new VideoGame(title, rating, releaseYear));
                    IO.println("Game added!");
                } catch (NumberFormatException e) {
                    IO.println("Invalid input.");
                }
                break;
            }
            case "2": {
                // Edit Game
                String game = IO.readln("Enter Game Title to Edit: ");
                for(VideoGame g : games) {
                    if(g.getTitle().equalsIgnoreCase(game)) {
                        String newTitle = IO.readln("Enter New Title: ");
                        int newRating = Integer.parseInt(IO.readln("Enter New Rating: "));
                        int newReleaseYear = Integer.parseInt(IO.readln("Enter New Release Year: "));
                        g = new VideoGame(newTitle, newRating, newReleaseYear);
                        IO.println("Game updated!");
                        break;
                    }
                }
                break;
            }
            case "3": {
                // View Games
                for(VideoGame game : games) {
                    IO.println(game.toString());
                }
                IO.println("case 3");
                break;
            }
            case "4": {
                // Add List
                String listName = IO.readln("Enter List Name: ");
                lists.add(new List(listName));
                IO.println("List added!");
                break;
            }
            case "5": {
                // Edit List
                String listName = IO.readln("Enter List Name to Edit: ");
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        String gameTitle = IO.readln("Enter Game Title to Add: ");
                        for(VideoGame game : games) {
                            if(game.getTitle().equalsIgnoreCase(gameTitle)) {
                                list.addGame(game);
                                IO.println("Game added to list!");
                                break;
                            }
                        }
                    }
                }
                break;
            }
            case "6": {
                // View Lists
                for(List list : lists) {
                    IO.println(list.toString());
                }
                break;
            }
            case "7": {
                running = false;
                break;
            }
            default: {
                IO.println("No Such Command");
                break;
            }
        }
    }
}