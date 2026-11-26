import java.lang.io.*;
void main() {
    boolean running = true;
    while(running) {
        String choice = IO.readln("1. Add Game\n2. Edit Game\n3. View Games\n4. Add List\n5. Edit List\n6. View List\n7. Exit\n");
        switch(choice) {
            case "1": {
                //thing
                IO.println("case 1");
                break;
            }
            case "2": {
                //thing
                IO.println("case 2");
                break;
            }
            case "3": {
                //thing
                IO.println("case 3");
                break;
            }
            case "4": {
                //thing
                IO.println("case 4");
                break;
            }
            case "5": {
                //thing
                IO.println("case 5");
                break;
            }
            case "6": {
                //thing
                IO.println("case 6");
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