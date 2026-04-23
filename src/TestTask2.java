import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Timeout(60)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestTask2 {

    @Test
    @Tag("task2")
    @Order(1)
    @DisplayName("Single tile in empty column")
    public void testOneTile() {
        int[][] board = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {2, 0, 0, 0}
        };

        GameLogic.moveTileUpAsFarAsPossible(board, 3, 0, 0);

        int[][] expected = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertEquals(TestUtils.boardToString(expected), TestUtils.boardToString(board));
    }

    @Test
    @Tag("task2")
    @Order(2)
    @DisplayName("two tiles, different values")
    public void testTwoTiles() {
        int[][] board = {
                {0, 4, 0, 0},
                {0, 0, 0, 0},
                {0, 2, 0, 0},
                {0, 0, 0, 0}
        };

        GameLogic.moveTileUpAsFarAsPossible(board, 2, 1, 0);

        int[][] expected = {
                {0, 4, 0, 0},
                {0, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertEquals(TestUtils.boardToString(expected), TestUtils.boardToString(board));
    }

    @Test
    @Tag("task2")
    @Order(3)
    @DisplayName("one tile, no movement")
    public void testTileWithItself() {
        int[][] board = {
                {0, 0, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        GameLogic.moveTileUpAsFarAsPossible(board, 0, 2, 0);

        int[][] expected = {
                {0, 0, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertEquals(TestUtils.boardToString(expected), TestUtils.boardToString(board));
    }
}