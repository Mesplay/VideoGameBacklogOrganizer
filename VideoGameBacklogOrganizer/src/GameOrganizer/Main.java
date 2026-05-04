package GameOrganizer;
import java.util.Scanner;

/**
 * This runs the menu for the Video Game Backlog Organizer.
 * User's can add games, view the backlog, start games,
 * complete games, sort the backlog, exit the program.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BacklogManager manager = new BacklogManager();

        boolean running = true;

        System.out.println("Welcome to Jonathan's Video Game Backlog Organizer!!!!!!");
        printInstructions();

        while (running) {
            printMenu();

            int choice = getValidMenuChoice(scanner);

            switch (choice) {
                case 1:
                    addGame(scanner, manager);
                    break;
                case 2:
                    viewBacklog(manager);
                    break;
                case 3:
                    startNextGame(manager);
                    break;
                case 4:
                    viewCurrentGame(manager);
                    break;
                case 5:
                    completeCurrentGame(manager);
                    break;
                case 6:
                    viewCompletedGames(manager);
                    break;
                case 7:
                    sortBacklog(manager);
                    break;
                case 8:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number from 1 to 8.");
            }
        }

        scanner.close();
    }

    /**
     * Prints instructions for using the program.
     */
    public static void printInstructions() {
        System.out.println("This program helps you organize your video game backlog.");
        System.out.println("Use the number keys 1 to 8 to choose an option from the menu.");
        System.out.println("After choosing a number press Enter.");
    }

    /**
     * Prints the main menu.
     */
    public static void printMenu() {
        System.out.println();
        System.out.println("!!!!!Video Game Backlog Organizer!!!!!");
        System.out.println("1. Add game to backlog");
        System.out.println("2. View backlog");
        System.out.println("3. Start next game");
        System.out.println("4. View current game");
        System.out.println("5. Complete current game");
        System.out.println("6. View completed games");
        System.out.println("7. Sort backlog by estimated playtime");
        System.out.println("8. Exit");
        System.out.print("Choose a number: ");
    }

    /**
     * checks to make sure the user entered a valid number.
     * This prevents the program from crashing if the user enters letters.
     *
     * @param Scanner used for input
     * @return a valid menu choice number
     */
    public static int getValidMenuChoice(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number from 1 to 8: ");
            scanner.nextLine();
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    /**
     * Adds a new game to the backlog after validating user input.
     *
     * @param scanner the Scanner used for input
     * @param manager the BacklogManager object
     */
    public static void addGame(Scanner scanner, BacklogManager manager) {
        String title = getValidTitle(scanner);
        int estimatedHours = getValidEstimatedHours(scanner);

        try {
            Game game = new Game(title, estimatedHours);
            manager.addGame(game);
            System.out.println("Game added to backlog: " + game);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Gets a valid game title from the user and it can't be blank.
     *
     * @param scanner the Scanner used for input
     * @return a valid game title
     */
    public static String getValidTitle(Scanner scanner) {
        String title = "";
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter game title: ");
            title = scanner.nextLine();

            if (title.trim().isEmpty()) {
                System.out.println("Game title cannot be blank.");
            } else {
                valid = true;
            }
        }

        return title.trim();
    }

    /**
     * Gets a valid estimated playtime from the user the input must be greater than zero.
     *
     * @param Scanner used for input
     * @return a valid estimated number of hours
     */
    public static int getValidEstimatedHours(Scanner scanner) {
        int estimatedHours = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter estimated hours to finish: ");

            if (scanner.hasNextInt()) {
                estimatedHours = scanner.nextInt();
                scanner.nextLine();

                if (estimatedHours > 0) {
                    valid = true;
                } else {
                    System.out.println("Estimated hours must be greater than zero.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }

        return estimatedHours;
    }

    /**
     * Shows all games currently in the backlog queue.
     *
     * @param manager the BacklogManager object
     */
    public static void viewBacklog(BacklogManager manager) {
        System.out.println();
        System.out.println("_____Current Backlog_____");
        System.out.println(manager.getBacklogAsString());
    }

    /**
     * Starts the next game in the backlog queue.
     *
     * @param manager the BacklogManager object
     */
    public static void startNextGame(BacklogManager manager) {
        try {
            Game startedGame = manager.startNextGame();
            System.out.println("Now playing: " + startedGame);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Shows the current game being played.
     *
     * @param manager the BacklogManager object
     */
    public static void viewCurrentGame(BacklogManager manager) {
        Game currentGame = manager.getCurrentGame();

        if (currentGame == null) {
            System.out.println("No game is currently being played.");
        } else {
            System.out.println("Current game: " + currentGame);
        }
    }

    /**
     * Completes the current game and moves it to the completed stack.
     *
     * @param manager the BacklogManager object
     */
    public static void completeCurrentGame(BacklogManager manager) {
        try {
            Game completedGame = manager.completeCurrentGame();
            System.out.println("Completed game: " + completedGame);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Displays all completed games from the complete stack.
     *
     * @param manager the BacklogManager object
     */
    public static void viewCompletedGames(BacklogManager manager) {
        System.out.println();
        System.out.println("!!!!!Completed Games!!!!!");
        System.out.println(manager.getCompletedGamesAsString());
    }

    /**
     * Sorts the backlog queue by estimated playtime.
     *
     * @param manager the BacklogManager object
     */
    public static void sortBacklog(BacklogManager manager) {
        manager.selectionSortByEstimatedHours();
        System.out.println("Backlog sorted by estimated playtime.");
    }
}