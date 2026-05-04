package GameOrganizer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * The BacklogManager controls the main logic for the
 * Video Game Backlog Organizer.
 *
 * It uses a Queue for games waiting to be played and a Stack
 * for games that have been completed.
 */
public class BacklogManager {
    private Queue<Game> backlogQueue;
    private Stack<Game> completedStack;
    private Game currentGame;

    /**
     * Creates a new BacklogManager with an empty backlog queue,
     * empty completed stack, and no current game.
     */
    public BacklogManager() {
        backlogQueue = new LinkedList<>();
        completedStack = new Stack<>();
        currentGame = null;
    }

    /**
     * Adds a game to the backlog queue.
     *
     * @param game to add
     */
    public void addGame(Game game) {
        if (game == null) {
            throw new IllegalArgumentException("Game cannot be null.");
        }

        backlogQueue.add(game);
    }

    /**
     * Starts the next game in the backlog queue.
     * The queue = first in, first out order.
     *
     * @return the game that was started
     */
    public Game startNextGame() {
        if (backlogQueue.isEmpty()) {
            throw new IllegalStateException("There are no games in the backlog.");
        }

        if (currentGame != null) {
            throw new IllegalStateException("You already have a game currently in progress.");
        }

        currentGame = backlogQueue.remove();
        currentGame.setStatus("Playing");
        return currentGame;
    }

    /**
     * Completes the current game and moves it to the stack.
     * The stack stores the most recently completed game on top.
     *
     * @return the completed game
     */
    public Game completeCurrentGame() {
        if (currentGame == null) {
            throw new IllegalStateException("There is no current game to complete.");
        }

        currentGame.setStatus("Completed");
        completedStack.push(currentGame);

        Game finishedGame = currentGame;
        currentGame = null;

        return finishedGame;
    }

    /**
     * Gets the current game being played.
     *
     * @return the current game
     */
    public Game getCurrentGame() {
        return currentGame;
    }

    /**
     * Checks whether the backlog queue is empty.
     *
     * @return true if the backlog queue is empty, false otherwise
     */
    public boolean isBacklogEmpty() {
        return backlogQueue.isEmpty();
    }

    /**
     * Checks whether the completed stack is empty.
     *
     * @return true if the completed stack is empty, false otherwise
     */
    public boolean isCompletedStackEmpty() {
        return completedStack.isEmpty();
    }

    /**
     * Gets the number of games currently in the backlog queue.
     *
     * @return the number of backlog games
     */
    public int getBacklogSize() {
        return backlogQueue.size();
    }

    /**
     * Gets the number of games in the completed stack.
     *
     * @return the number of completed games
     */
    public int getCompletedSize() {
        return completedStack.size();
    }

    /**
     * Returns the backlog queue as text.
     *
     * @return formatted backlog list
     */
    public String getBacklogAsString() {
        if (backlogQueue.isEmpty()) {
            return "The backlog is empty.";
        }

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (Game game : backlogQueue) {
            result.append(count)
                  .append(". ")
                  .append(game)
                  .append("\n");
            count++;
        }

        return result.toString();
    }

    /**
     * Returns the completed stack as text.
     *
     * @return formatted completed games list
     */
    public String getCompletedGamesAsString() {
        if (completedStack.isEmpty()) {
            return "No games have been completed yet.";
        }

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = completedStack.size() - 1; i >= 0; i--) {
            result.append(count)
                  .append(". ")
                  .append(completedStack.get(i))
                  .append("\n");
            count++;
        }

        return result.toString();
    }

    /**
     * Sorts the backlog queue by estimated playtime using selection sort.
     *
     * queue is not designed for direct sorting, the games are copied
     * into an ArrayList, sorted, and then placed back into the queue.
     */
    public void selectionSortByEstimatedHours() {
        ArrayList<Game> games = new ArrayList<>(backlogQueue);

        for (int i = 0; i < games.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < games.size(); j++) {
                if (games.get(j).getEstimatedHours() < games.get(minIndex).getEstimatedHours()) {
                    minIndex = j;
                }
            }

            Game temp = games.get(i);
            games.set(i, games.get(minIndex));
            games.set(minIndex, temp);
        }

        backlogQueue.clear();

        for (Game game : games) {
            backlogQueue.add(game);
        }
    }
}
