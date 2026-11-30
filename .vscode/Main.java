import java.lang.io.*;
import java.util.*;
void main() {
    ArrayList<VideoGame> games = new ArrayList<VideoGame>();
    ArrayList<List> lists = new ArrayList<List>();
    boolean running = true;
    IO.println("Welcome to Videogame Locker! Press a number and then enter to select an option.");
    while(running) {
        String choice = IO.readln("1. Add Game\n2. Edit Game\n3. View Games\n4. Add List\n5. Edit List\n6. View List\n7. View List Stats\n8. Save/Load\n9. Exit\n");
        switch(choice) {
            case "1": {
                //Add Game
                try {
                    String title;
                    //Ask until game is unique
                    while(true) {
                        boolean gameExists = false;
                        title = IO.readln("Enter Game Title: ");
                        for(VideoGame game : games) {
                            if(game.getTitle().equalsIgnoreCase(title)) {
                                IO.println("Game already exists!");
                                gameExists = true;
                                break;
                            }
                        }
                        if(!gameExists) {
                            break;
                        }
                    }
                    while(true) {
                        //Ask until game rating is valid
                        String ratingInput = IO.readln("Enter Game Rating Out of Ten: ");
                        try {
                            int rating = Integer.parseInt(ratingInput);
                            if(rating < 0 || rating > 10) {
                                IO.println("Rating must be between 0 and 10.");
                                continue;
                            }
                            int hoursPlayed = Integer.parseInt(IO.readln("Enter Hours Played: "));
                            if(hoursPlayed < 0) {
                                IO.println("Hours played cannot be negative.");
                                continue;
                            }
                            games.add(new VideoGame(title, rating, hoursPlayed));
                            //Add review if user wants to
                            String addReview = IO.readln("Would you like to add a review? (yes/no): ");
                            if(addReview.equalsIgnoreCase("yes")) {
                                String review = IO.readln("Enter your review: ");
                                games.get(games.size() - 1).setReview(review);
                            }
                            IO.println("Game added!");
                            break;
                        } catch (NumberFormatException e) {
                            IO.println("Invalid input. Please enter a valid number.");
                        }
                    }
                } catch (NumberFormatException e) {
                    IO.println("Invalid input.");
                }
                break;
            }
            case "2": {
                //Edit Game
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
                //View Games
                for(VideoGame game : games) {
                    IO.println(game.toString());
                }
                break;
            }
            case "4": {
                //Add List
                String listName = IO.readln("Enter List Name: ");
                boolean listExists = false;
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        IO.println("List already exists!");
                        listExists = true;
                        break;
                    }
                }
                if(!listExists) {
                    lists.add(new List(listName));
                    IO.println("List added!");
                }
                break;
            }
            case "5": {
                //Edit List
                boolean listExists = false;
                String listName = IO.readln("Enter List Name to Add Game to: ");
                for(List list : lists) {
                    if(list.getName().equalsIgnoreCase(listName)) {
                        listExists = true;
                        String choose = IO.readln("1. Add Game\n2. Remove Game\n");
                        switch(choose) {
                            case "1": {
                                //Add Game until user says stop
                                while(true) {
                                    String gameTitle = IO.readln("Enter Game Title to Add (or type 'stop' to finish): ");
                                    if(gameTitle.equalsIgnoreCase("stop")) {
                                        break;
                                    }
                                    boolean gameFound = false;
                                    //if the game is already in the list, don't add it again
                                    for(VideoGame game : list.getGames()) {
                                        if(game.getTitle().equalsIgnoreCase(gameTitle)) {
                                            IO.println("Game already in the list!");
                                            gameFound = true;
                                            break;
                                        }
                                    }
                                    if(gameFound) {
                                        continue;
                                    }
                                    //Add game if it exists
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
                                //Remove Game until user says stop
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
                //View List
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
                //Save/Load
                String choose = IO.readln("1. Save\n2. Load\n");
                switch(choose) {
                    case "1": {
                        //Save
                        String fileName = IO.readln("Enter file name to save: ");
                        try {
                            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName));
                            out.writeObject(games);
                            out.writeObject(lists);
                            out.close();
                            IO.println("Data saved to " + fileName);
                        } catch (IOException e) {
                            IO.println("Error saving data: " + e.getMessage());
                            break;
                        }
                        break;
                    }
                    case "2": {
                        //Load
                        String fileName = IO.readln("Enter file name to load: ");
                        try {
                            ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));
                            games = (ArrayList<VideoGame>) in.readObject();
                            lists = (ArrayList<List>) in.readObject();
                            in.close();
                            IO.println("Data loaded from " + fileName);
                        } catch (IOException e) {
                            IO.println("Error loading data: " + e.getMessage());
                            break;
                        } catch (ClassCastException e) {
                            IO.println("Error loading data: " + e.getMessage());
                            break;
                        } catch (ClassNotFoundException e) {
                            IO.println("Error loading data: " + e.getMessage());
                            break;
                        }
                    }
                }
                break;
            }
            case "9": {
                //Exit
                IO.println("Exiting");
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