Videogame Locker

A java program that lets the user rate, review, and list their favorite games.

The Problem: Sites like Letterboxd exist to give movie enjoyers a place to rate, review, and list their favorite movies, but nothing on a similar level of scale and polish exists for video games. The aim of this project was to make a simplified version of what this could look like, getting the basic functionality working.

How It Works: The project works entirely within the terminal. The user is prompted to enter a number 1-9: 1 Lets the user add a game and prompts the user for a rating, number of hours played, and a review; 2 lets the user edit a game; 3 displays all added games and their associated stats; 4 lets the user create and name a list; 5 lets the user edit the list by either adding or removing games from it; 6 lets the user view a specific list and its contents; 7 displays the stats of a specific list including total games in the list, total hours player, average hours played, and average rating; 8 prompts the user to either save under a given file name or load the project from a specific file name; and 9 closes the program.

Tech Stack: Java language along with java.util.* and java.io.* imports.

Instructions: Run these commands in terminal: 
git clone https://github.com/alexgparker22/CS193-Final-Project.git
cd CS193-Final-Project
cd .vscode
javac Main.java
java Main

Example Run:
Welcome to Videogame Locker! Press a number and then enter to select an option.
1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit

1

Enter Game Title: Overwatch

Enter Game Rating Out of Ten: 9

Enter Hours Played: 9

Would you like to add a review? (yes/no): no

Game added!

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit
    
1

Enter Game Title: minecraft

Enter Game Rating Out of Ten: 9

Enter Hours Played: 888

Would you like to add a review? (yes/no): yes

Enter your review: good game

Game added!

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit
    
4

Enter List Name: multiplayer

List added!

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit
    
5

Enter List Name to Add Game to: multiplayer

1. Add Game
2. Remove Game
   
1

Enter Game Title to Add (or type 'stop' to finish): overwatch

Game added to list!

Enter Game Title to Add (or type 'stop' to finish): minecraft

Game added to list!

Enter Game Title to Add (or type 'stop' to finish): stop

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit
    
6

Enter List Name to View: multiplayer

multiplayer: [Overwatch: 9/10, 9 hours played, minecraft: 9/10, 888 hours played, Review: good game]

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit
    
7

Enter List Name to View Stats: multiplayer

List: multiplayer

Total Games: 2

Total Hours Played: 897

Average Hours Played: 448.5

Average Rating: 9.0

1. Add Game
3. Edit Game
4. View Games
5. Add List
6. Edit List
7. View List
8. View List Stats
9. Save/Load
10. Exit

8

1. Save
2. Load

1

Enter file name to save: Games

Data saved to Games

1. Add Game
3. Edit Game
4. View Games
5. Add List
6. Edit List
7. View List
8. View List Stats
9. Save/Load
10. Exit
    
5

Enter List Name to Add Game to: multiplayer

1. Add Game
2. Remove Game
   
2

Enter Game Title to Remove (or type 'stop' to finish): overwatch

Game removed from list!

Enter Game Title to Remove (or type 'stop' to finish): minecraft

Game removed from list!

Enter Game Title to Remove (or type 'stop' to finish): stop

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit

6

Enter List Name to View: multiplayer

multiplayer: []

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit

8

1. Save
2. Load

2

Enter file name to load: Games

Data loaded from Games

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit

6

Enter List Name to View: multiplayer

multiplayer: [Overwatch: 9/10, 9 hours played, minecraft: 9/10, 888 hours played, Review: good game]

1. Add Game
2. Edit Game
3. View Games
4. Add List
5. Edit List
6. View List
7. View List Stats
8. Save/Load
9. Exit

9

Exiting

Checkboxes
[x] Ask for user input
[x] Implement Add Game
[x] Implement Edit Game
[x] Implement View Games
[x] Implement Add List
[x] Implement Edit List
[x] Implement View List
[x] Implement View List Stats
[x] Implement Saving and Loading (Scheduled feature)

Demo
https://youtu.be/ZzYYwwgOnyM

Original Notes
https://docs.google.com/document/d/1fllWFf4sQe6SD8LymosreRQRbnXXXkHQNT68tIl0Kgo/edit?usp=sharing
