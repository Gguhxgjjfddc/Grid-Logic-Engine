import org.junit.jupiter.api.*;
import static com.google.common.truth.Truth.assertWithMessage;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestTask6 {

    @Test
    @Order(1)
    @DisplayName("Up Tilt")
    public void testUpNoMerge() {
        int[][] board = new int[][] {
                {0, 0, 4, 0},
                {0, 0, 0, 2},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tiltUp(board);

        int[][] expected = new int[][] {
                {0, 0, 4, 2},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(2)
    @DisplayName("Up Tilt")
    public void testUpMergeNoSkips() {
        int[][] board = new int[][]{
                {4, 4, 4, 4},
                {2, 2, 2, 2},
                {2, 2, 2, 2},
                {4, 4, 4, 4},
        };

        GameLogic.tiltUp(board);

        int[][] expected = new int[][]{
                {4, 4, 4, 4},
                {4, 4, 4, 4},
                {4, 4, 4, 4},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(3)
    @DisplayName("Up Tilt")
    public void testUpComplicated() {
        int[][] board = new int[][] {
                {4, 4, 4, 0},
                {0, 4, 8, 2},
                {2, 4, 2, 2},
                {4, 4, 2, 0},
        };

        GameLogic.tiltUp(board);

        int[][] expected = new int[][] {
                {4, 8, 4, 4},
                {2, 8, 8, 0},
                {4, 0, 4, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }
}
