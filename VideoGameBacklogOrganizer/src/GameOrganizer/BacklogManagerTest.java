package GameOrganizer;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests to check the data structure, sorting method, input validation.
 */
public class BacklogManagerTest {

    /**
     * Tests that a game can be added to the backlog queue.
     */
    @Test
    public void testAddGameToBacklog() {
        BacklogManager manager = new BacklogManager();

        manager.addGame(new Game("Pacman", 10));

        assertEquals(1, manager.getBacklogSize());
        assertFalse(manager.isBacklogEmpty());
    }

    /**
     * Tests that the next game can be started from the queue.
     */
    @Test
    public void testStartNextGame() {
        BacklogManager manager = new BacklogManager();

        manager.addGame(new Game("Pacman", 10));
        Game startedGame = manager.startNextGame();

        assertEquals("Pacman", startedGame.getTitle());
        assertEquals("Playing", startedGame.getStatus());
        assertEquals(0, manager.getBacklogSize());
        assertNotNull(manager.getCurrentGame());
    }

    /**
     * Tests that the current game can be completed and moved
     * to the completed stack.
     */
    @Test
    public void testCompleteCurrentGame() {
        BacklogManager manager = new BacklogManager();

        manager.addGame(new Game("Pacman", 10));
        manager.startNextGame();
        Game completedGame = manager.completeCurrentGame();

        assertEquals("Pacman", completedGame.getTitle());
        assertEquals("Completed", completedGame.getStatus());
        assertEquals(1, manager.getCompletedSize());
        assertNull(manager.getCurrentGame());
    }

    /**
     * Tests that selection sort orders the backlog by estimated hours.
     */
    @Test
    public void testSelectionSortByEstimatedHours() {
        BacklogManager manager = new BacklogManager();

        manager.addGame(new Game("Elden Ring", 80));
        manager.addGame(new Game("Hades", 20));
        manager.addGame(new Game("Baldur's Gate 3", 100));

        manager.selectionSortByEstimatedHours();

        Game firstGame = manager.startNextGame();

        assertEquals("Hades", firstGame.getTitle());
        assertEquals(20, firstGame.getEstimatedHours());
    }

    /**
     * Tests that a blank title isn't allowed.
     */
    @Test
    public void testBlankTitleThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game("", 10);
        });
    }

    /**
     * Tests that a title with only spaces isn't allowed.
     */
    @Test
    public void testSpacesOnlyTitleThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game("   ", 10);
        });
    }

    /**
     * Tests that zero estimated hours isn't allowed.
     */
    @Test
    public void testZeroEstimatedHoursThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game("Pacman", 0);
        });
    }

    /**
     * Tests that negative estimated hours isn't allowed.
     */
    @Test
    public void testNegativeEstimatedHoursThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game("Pacman", -5);
        });
    }

    /**
     * Tests that the program doesn't allow starting a game when the backlog queue is empty.
     */
    @Test
    public void testStartNextGameWithEmptyBacklogThrowsException() {
        BacklogManager manager = new BacklogManager();

        assertThrows(IllegalStateException.class, () -> {
            manager.startNextGame();
        });
    }

    /**
     * Tests that the program doesn't allow completing a game when no game is currently being played
     */
    @Test
    public void testCompleteCurrentGameWithNoCurrentGameThrowsException() {
        BacklogManager manager = new BacklogManager();

        assertThrows(IllegalStateException.class, () -> {
            manager.completeCurrentGame();
        });
    }
}