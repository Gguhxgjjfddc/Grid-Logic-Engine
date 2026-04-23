import org.junit.jupiter.api.*;
import static com.google.common.truth.Truth.assertWithMessage;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestTask5 {

    @Test
    @Order(1)
    @DisplayName("No merge")
    public void testNoMergeColumn() {
        int[][] board = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {4, 0, 0, 0},
                {2, 0, 0, 0}
        };

        GameLogic.tiltColumn(board, 0);

        int[][] expected = {
                {4, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(2)
    @DisplayName("Merge, no score")
    public void testMergingColumn() {
        int[][] board = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 4, 0, 0},
                {4, 4, 4, 4}
        };

        GameLogic.tiltColumn(board, 1);

        int[][] expected = {
                {0, 8, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {4, 0, 4, 4}
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(3)
    @DisplayName("Merge, no score")
    public void testNoMergeThroughTilesTilt() {
        int[][] board = {
                {4, 0, 0, 4},
                {0, 0, 0, 0},
                {8, 0, 0, 8},
                {4, 0, 0, 4}
        };

        GameLogic.tiltColumn(board, 3);

        int[][] expected = {
                {4, 0, 0, 4},
                {0, 0, 0, 8},
                {8, 0, 0, 4},
                {4, 0, 0, 0}
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(4)
    @DisplayName("no merge with merged")
    public void testNoMergeWithMergedCol() {
        int[][] board = new int[][]{
                {0, 0, 2, 0},
                {0, 0, 2, 0},
                {0, 0, 4, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tiltColumn(board, 2);

        int[][] expected = new int[][]{
                {0, 0, 4, 0},
                {0, 0, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }
}

