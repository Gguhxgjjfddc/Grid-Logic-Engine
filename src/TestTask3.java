import org.junit.jupiter.api.*;
import static com.google.common.truth.Truth.assertWithMessage;

@Timeout(value =60)
        //(value = 60, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestTask3 {

    @Test
    @Order(1)
    @DisplayName("two tiles merge")
    public void testTwoTilesMerge() {
        int[][] board = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {2, 0, 0, 0}
        };

        int returnValue = GameLogic.moveTileUpAsFarAsPossible(board, 3, 0, 0);

        int[][] expected = {
                {4, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));

        int expectedReturnValue = 1;
        assertWithMessage("Return value should match:").that(returnValue).isEqualTo(expectedReturnValue);
    }

    @Test
    @Order(2)
    @DisplayName("same tile separated, no merge")
    public void testNoMergeThroughTiles() {
        int[][] board = new int[][]{
                {8, 0, 0, 0},
                {4, 0, 0, 0},
                {8, 0, 0, 0},
                {0, 0, 0, 0},
        };

        int returnValue = GameLogic.moveTileUpAsFarAsPossible(board, 2, 0, 0);

        int[][] expected = new int[][]{
                {8, 0, 0, 0},
                {4, 0, 0, 0},
                {8, 0, 0, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));

        int expectedReturnValue = 0;
        assertWithMessage("Return value should match:").that(returnValue).isEqualTo(expectedReturnValue);
    }

    @Test
    @Order(3)
    @DisplayName("merge up, don't skip")
    public void testMergeNoSkip() {
        int[][] board = new int[][]{
                {0, 0, 2, 0},
                {0, 0, 2, 0},
                {0, 0, 2, 0},
                {0, 0, 2, 0},
        };

        int returnValue = GameLogic.moveTileUpAsFarAsPossible(board, 3, 2, 0);

        int[][] expected = new int[][]{
                {0, 0, 2, 0},
                {0, 0, 2, 0},
                {0, 0, 4, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));

        int expectedReturnValue = 3;
        assertWithMessage("Return value should match:").that(returnValue).isEqualTo(expectedReturnValue);
    }

    @Test
    @Order(4)
    @DisplayName("merge in the middle")
    public void testMergeInTheMiddle() {
        int[][] board = new int[][]{
                {0, 0, 2, 0},
                {0, 0, 2, 0},
                {0, 0, 2, 0},
                {0, 0, 4, 0},
        };

        int returnValue = GameLogic.moveTileUpAsFarAsPossible(board, 2, 2, 0);

        int[][] expected = new int[][]{
                {0, 0, 2, 0},
                {0, 0, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 4, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));

        int expectedReturnValue = 2;
        assertWithMessage("Return value should match:").that(returnValue).isEqualTo(expectedReturnValue);
    }
}

