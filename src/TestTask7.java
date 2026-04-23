import org.junit.jupiter.api.*;
import static com.google.common.truth.Truth.assertWithMessage;
//import game2048rendering.Side;
//enum Side{
  //  NORTH,SOUTH,EAST,WEST;
//}


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestTask7 {

    @Test
    @Order(1)
    @DisplayName("Test invalid tilt output")
    public void testNoMove() {
        int[][] board = new int[][]{
                {2, 0, 2, 2},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.NORTH);

        int[][] expected = new int[][]{
                {2, 0, 2, 2},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(2)
    @DisplayName("Test Up tilt")
    public void testUpNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 4, 0},
                {0, 0, 0, 2},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.NORTH);

        int[][] expected = new int[][]{
                {0, 0, 4, 2},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(3)
    @DisplayName("Adjacent Up tilt")
    public void testUpAdjacentNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 4, 0},
                {0, 0, 2, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.NORTH);

        int[][] expected = new int[][]{
                {0, 0, 4, 0},
                {0, 0, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(4)
    @DisplayName("Up tilt with gap")
    public void testUpNonAdjacentNoMerge1() {
        int[][] board = new int[][]{
                {0, 0, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 2, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.NORTH);

        int[][] expected = new int[][]{
                {0, 0, 4, 0},
                {0, 0, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(5)
    @DisplayName("Up tilt with gaps")
    public void testMoveUpNonAdjacentNoMerge2() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 4, 0},
                {0, 0, 0, 0},
                {0, 0, 2, 0},
        };

        GameLogic.tilt(board, Side.NORTH);

        int[][] expected = new int[][]{
                {0, 0, 4, 0},
                {0, 0, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(6)
    @DisplayName("Right tilt")
    public void testRightNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 4},
                {0, 0, 2, 0},
        };

        GameLogic.tilt(board, Side.EAST);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 4},
                {0, 0, 0, 2},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }
 @Test
    @Order(7)
    @DisplayName("Adjacent right tilt")
    public void testRightAdjacentNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 2, 4, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.EAST);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 2, 4},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(8)
    @DisplayName("Adjacent right tilt with gap")
    public void testRightNonAdjacentNoMerge1() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 2, 0, 4},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.EAST);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 2, 4},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(9)
    @DisplayName("Adjacent right tilt with gaps")
    public void testRightNonAdjacentNoMerge2() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {2, 0, 4, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.EAST);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 2, 4},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(10)
    @DisplayName("Down tilt")
    public void testDownNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 4, 0, 0},
        };

        GameLogic.tilt(board, Side.SOUTH);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {2, 4, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(11)
    @DisplayName("Adjacent down tilt")
    public void testDownAdjacentNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 2, 0, 0},
                {0, 4, 0, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.SOUTH);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 2, 0, 0},
                {0, 4, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(12)
    @DisplayName("Down tilt with gaps")
    public void testDownNonAdjacentNoMerge1() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 4, 0, 0},
        };

        GameLogic.tilt(board, Side.SOUTH);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 2, 0, 0},
                {0, 4, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(13)
    @DisplayName("Left tilt")
    public void testLeftNoMerge() {
        int[][] board = new int[][]{
                {4, 0, 0, 0},
                {0, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
 GameLogic.tilt(board, Side.WEST);

        int[][] expected = new int[][]{
                {4, 0, 0, 0},
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(14)
    @DisplayName("Adjacent left tilt")
    public void testLeftAdjacentNoMerge() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {0, 4, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.WEST);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }

    @Test
    @Order(15)
    @DisplayName("Left tilt with gaps")
    public void testLeftNonAdjacentNoMerge1() {
        int[][] board = new int[][]{
                {0, 0, 0, 0},
                {4, 0, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };

        GameLogic.tilt(board, Side.WEST);

        int[][] expected = new int[][]{
                {0, 0, 0, 0},
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
        };
        assertWithMessage("Boards should match:").that(TestUtils.boardToString(board)).isEqualTo(TestUtils.boardToString(expected));
    }
}
