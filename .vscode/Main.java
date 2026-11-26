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
                    int hoursPlayed = Integer.parseInt(IO.readln("Enter Hours Played: "));
                    games.add(new VideoGame(title, rating, hoursPlayed));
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
                        int newHoursPlayed = Integer.parseInt(IO.readln("Enter New Hours Played: "));
                        g = new VideoGame(newTitle, newRating, newHoursPlayed);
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
                boolean added = false;
                String listName = IO.readln("Enter List Name to Add Game to: ");
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        String choose = IO.readln("1. Add Game\n2. Remove Game\n");
                        switch(choose) {
                            case "1": {
                                // Add Game
                                String gameTitle = IO.readln("Enter Game Title to Add: ");
                                for(VideoGame game : games) {
                                    if(game.getTitle().equalsIgnoreCase(gameTitle)) {
                                        list.addGame(game);
                                        IO.println("Game added to list!");
                                        added = true;
                                        break;
                                    }
                                }
                                if(!added) {
                                    IO.println("Game not found!");
                                }
                                break;
                            }
                            case "2": {
                                // Remove Game
                                String gameTitle = IO.readln("Enter Game Title to Remove: ");
                                for(VideoGame game : list.getGames()) {
                                    if(game.getTitle().equalsIgnoreCase(gameTitle)) {
                                        list.getGames().remove(game);
                                        IO.println("Game removed from list!");
                                        break;
                                    }
                                }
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