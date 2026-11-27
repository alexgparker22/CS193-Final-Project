import java.lang.io.*;
import java.util.*;
void main() {
    ArrayList<VideoGame> games = new ArrayList<VideoGame>();
    ArrayList<List> lists = new ArrayList<List>();
    boolean running = true;

    while(running) {
        String choice = IO.readln("1. Add Game\n2. Edit Game\n3. View Games\n4. Add List\n5. Edit List\n6. View List\n7. View List Stats\n8. Exit\n");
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
                    while(true) {
                        String ratingInput = IO.readln("Enter Game Rating Out of Ten: ");
                        try {
                            int rating = Integer.parseInt(ratingInput);
                            if(rating < 0 || rating > 10) {
                                IO.println("Rating must be between 0 and 10.");
                                continue;
                            }
                            int hoursPlayed = Integer.parseInt(IO.readln("Enter Hours Played: "));
                            games.add(new VideoGame(title, rating, hoursPlayed));
                            // Add review if user wants to
                            String addReview = IO.readln("Would you like to add a review? (yes/no): ");
                            if(addReview.equalsIgnoreCase("yes")) {
                                String review = IO.readln("Enter your review: ");
                                games.get(games.size() - 1).setReview(review);
                            }
                            IO.println("Game added!");
                            break; // Exit the loop after successful addition
                        } catch (NumberFormatException e) {
                            IO.println("Invalid input. Please enter a valid number for rating.");
                        }
                    }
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
                        int newRating = Integer.parseInt(IO.readln("Enter New Rating: "));
                        int newHoursPlayed = Integer.parseInt(IO.readln("Enter New Hours Played: "));
                        //Want to add review?
                        String addReview = IO.readln("Would you like to add a review? (yes/no): ");
                        if(addReview.equalsIgnoreCase("yes")) {
                            String review = IO.readln("Enter your review: ");
                            g.setReview(review);
                        }
                        g.setRating(newRating);
                        g.setHoursPlayed(newHoursPlayed);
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
                boolean listExists = false;
                String listName = IO.readln("Enter List Name to Add Game to: ");
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        listExists = true;
                        String choose = IO.readln("1. Add Game\n2. Remove Game\n");
                        switch(choose) {
                            case "1": {
                                // Add Game until user says stop
                                while(true) {
                                    String gameTitle = IO.readln("Enter Game Title to Add (or type 'stop' to finish): ");
                                    if(gameTitle.equalsIgnoreCase("stop")) {
                                        break;
                                    }
                                    boolean gameFound = false;
                                    for(VideoGame game : games) {
                                        if(game.getTitle().equalsIgnoreCase(gameTitle)) {
                                            list.addGame(game);
                                            IO.println("Game added to list!");
                                            gameFound = true;
                                            break;
                                        }
                                    }
                                    if(!gameFound) {
                                        IO.println("Game not found!");
                                    }
                                }
                                break;
                            }
                            case "2": {
                                // Remove Game until user says stop
                                while(true) {
                                    String gameTitle = IO.readln("Enter Game Title to Remove (or type 'stop' to finish): ");
                                    if(gameTitle.equalsIgnoreCase("stop")) {
                                        break;
                                    }
                                    boolean gameFound = false;
                                    for(VideoGame game : list.getGames()) {
                                        if(game.getTitle().equalsIgnoreCase(gameTitle)) {
                                            list.getGames().remove(game);
                                            IO.println("Game removed from list!");
                                            gameFound = true;
                                            break;
                                        }
                                    }
                                    if(!gameFound) {
                                        IO.println("Game not found in the list!");
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                if(!listExists) {
                    IO.println("No such list found.");
                }
                break;
            }
            case "6": {
                // View List
                boolean found = false;
                String listName = IO.readln("Enter List Name to View: ");
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        IO.println(list.toString());
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    IO.println("No such list found.");
                }
                break;
            }
            case "7": {
                // View List Stats
                boolean found = false;
                String listName = IO.readln("Enter List Name to View Stats: ");
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        IO.println("List: " + list.getName());
                        IO.println("Total Games: " + list.getGames().size());
                        int totalHours = 0;
                        int totalRating = 0;
                        for(VideoGame game : list.getGames()) {
                            totalHours += game.getHoursPlayed();
                            totalRating += game.getRating();
                        }
                        IO.println("Total Hours Played: " + totalHours);
                        IO.println("Average Hours Played: " + (double) totalHours / list.getGames().size());
                        IO.println("Average Rating: " + (double) totalRating / list.getGames().size());
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    IO.println("No such list found.");
                }
                break;
            }
            case "8": {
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