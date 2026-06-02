import java.util.*;

public class xep_So {
    static int[][] initialState = bandau();
    static int[][] goalState = ketthuc.goal();

    // Trạng thái ban đầu của bài toán
    private static int[][] bandau() {
        return new int[][]{
                {2, 8, 3},
                {1, 6, 4},
                {7, 0, 5}
        };
    }

    public static class ketthuc {
        // Trạng thái mục tiêu của bài toán
        private static int[][] goal() {
            return new int[][]{
                    {1, 2, 3},
                    {8, 0, 4},
                    {7, 6, 5}
            };
        }

        // Các hành động di chuyển có thể thực hiện trên trạng thái
        private static final int[][] move = {
                {-1, 0}, // Lên
                {1, 0},  // Xuống
                {0, -1}, // Trái
                {0, 1}   // Phải
        };
    }

    public static class A_star {
        private static class Node {
            int[][] state;
            int g; // Chi phí di chuyển từ trạng thái ban đầu đến trạng thái hiện tại
            int h; // Ước lượng chi phí di chuyển từ trạng thái hiện tại đến trạng thái mục tiêu
            int f; // Tổng chi phí (f = g + h)
            Node parent; // Trạng thái trước đó

            Node(int[][] state, int g, int h, Node parent) {
                this.state = state;
                this.g = g;
                this.h = h;
                this.f = g + h;
                this.parent = parent;
            }
        }

        // Thuật toán A* để tìm đường đi tối ưu từ trạng thái ban đầu đến trạng thái mục tiêu
        public static List<int[][]> aStar(int[][] initialState, int[][] goalState) {
            PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingInt(n -> n.f));
            Map<String, Integer> costMap = new HashMap<>();
            Map<String, Node> closedSet = new HashMap<>(); // Tạo tập closedSet để lưu trữ các nút đã được kiểm tra
            Node initialNode = new Node(initialState, 0, heuristic(initialState, goalState), null);
            openSet.offer(initialNode);
            costMap.put(Arrays.deepToString(initialState), 0);
            while (!openSet.isEmpty()) {
                Node currentNode = openSet.poll();
                closedSet.put(Arrays.deepToString(currentNode.state), currentNode); // Thêm nút hiện tại vào tập closedSet
                if (Arrays.deepEquals(currentNode.state, goalState)) {
                    System.out.println("Kết quả tối ưu!"); // Thông báo khi tìm thấy kết quả tối ưu
                    return reconstructPath(currentNode);
                }
                System.out.println("Trạng thái đang xét:");
                printState(currentNode.state);
                System.out.println("f = " + currentNode.f + ", g = " + currentNode.g + ", h = " + currentNode.h);
                System.out.println("----------------");
                for (int[][] neighborState : getNeighbors(currentNode.state)) {
                    System.out.println("Thao tác được áp dụng:");
                    System.out.println("Di chuyển ô trống đến vị trí mới");
                    System.out.println("Trạng thái mới:");
                    printState(neighborState);
                    int tentativeCost = currentNode.g + 1;
                    if (!costMap.containsKey(Arrays.deepToString(neighborState)) || tentativeCost < costMap.get(Arrays.deepToString(neighborState))) {
                        costMap.put(Arrays.deepToString(neighborState), tentativeCost);
                        Node neighborNode = new Node(neighborState, tentativeCost, heuristic(neighborState, goalState), currentNode);
                        openSet.offer(neighborNode);
                        System.out.println("Trạng thái mới được thêm vào tập OPEN");
                    } else {
                        System.out.println("Trạng thái này đã tồn tại trong tập OPEN với chi phí thấp hơn");
                    }
                }
                printOpenSet(openSet);
                printClosedSet(closedSet); // In tập closedSet sau mỗi lần lặp
            }
            return null;
        }

        // Hàm heuristic để ước lượng chi phí từ trạng thái hiện tại đến trạng thái mục tiêu
        private static int heuristic(int[][] state, int[][] goal) {
            int cost = 0;
            for (int i = 0; i < state.length; i++) {
                for (int j = 0; j < state[0].length; j++) {
                    if (state[i][j] != goal[i][j]) {
                        cost++;
                    }
                }
            }
            return cost;
        }

        // Tìm các trạng thái kề của trạng thái hiện tại bằng cách thực hiện các hành động di chuyển
        private static List<int[][]> getNeighbors(int[][] state) {
            List<int[][]> neighbors = new ArrayList<>();
            int[][] move = ketthuc.move;
            for (int[] m : move) {
                int[][] newState = new int[state.length][state[0].length];
                for (int i = 0; i < state.length; i++) {
                    System.arraycopy(state[i], 0, newState[i], 0, state[i].length);
                }
                int zeroRow = -1, zeroCol = -1;
                outer:
                for (int i = 0; i < newState.length; i++) {
                    for (int j = 0; j < newState[i].length; j++) {
                        if (newState[i][j] == 0) {
                            zeroRow = i;
                            zeroCol = j;
                            break outer;
                        }
                    }
                }
                int newRow = zeroRow + m[0];
                int newCol = zeroCol + m[1];
                if (newRow >= 0 && newRow < newState.length && newCol >= 0 && newCol < newState[0].length) {
                    newState[zeroRow][zeroCol] = newState[newRow][newCol];
                    newState[newRow][newCol] = 0;
                    // Thêm trạng thái mới vào danh sách các trạng thái kề
                    neighbors.add(newState);
                }
            }
            return neighbors;
        }

        // Hàm tái tạo đường đi từ trạng thái ban đầu đến trạng thái mục tiêu
        private static List<int[][]> reconstructPath(Node currentNode) {
            List<int[][]> path = new ArrayList<>();
            while (currentNode != null) {
                path.addFirst(currentNode.state);
                currentNode = currentNode.parent;
            }
            return path;
        }

        // In tập openSet sau mỗi lần lặp
        private static void printOpenSet(PriorityQueue<Node> openSet) {
            System.out.println("\nTập OPEN:");
            for (Node node : openSet) {
                printState(node.state);
                System.out.println("f = " + node.f + ", g = " + node.g + ", h = " + node.h);
                System.out.println("----------------");
            }
            System.out.println();
        }

        // In tập closedSet sau mỗi lần lặp
        private static void printClosedSet(Map<String, Node> closedSet) {
            System.out.println("\nTập CLOSED:");
            for (Node node : closedSet.values()) {
                printState(node.state);
                System.out.println("f = " + node.f + ", g = " + node.g + ", h = " + node.h);
                System.out.println("----------------");
            }
            System.out.println();
        }

        // In trạng thái của một bảng
        private static void printState(int[][] state) {
            for (int[] row : state) {
                for (int cell : row) {
                    System.out.print(cell + " ");
                }
                System.out.println();
            }
        }
    }

    // Hàm main để chạy chương trình
    public static void main(String[] args) {
        List<int[][]> path = A_star.aStar(initialState, goalState);
        if (path != null) {
            System.out.println("Tìm thấy đường đi từ trạng thái ban đầu đến trạng thái mục tiêu:");
            int step = 1;
            for (int[][] state : path) {
                System.out.println("Bước " + step++ + ":");
                for (int i = 0; i < state.length; i++) {
                    for (int j = 0; j < state[i].length; j++) {
                        System.out.print(state[i][j] + " ");
                    }
                    if (i == 1) { // In giá trị g, h, f ở giữa bên hàng thứ 2 của puzzle
                        int h = A_star.heuristic(state, goalState);
                        int g = state.length;
                        int f = g + h;
                        // Tính độ dài của dòng thứ 2
                        int lengthOfRow = state[1].length * (state.length - 1);
                        // Tính số khoảng trắng cần thêm để giữa
                        int numOfSpaces = (lengthOfRow - 10) / 2;
                        for (int k = 0; k < numOfSpaces; k++) {
                            System.out.print(" ");
                        }
                        // In giá trị g, h, f ở giữa bên hàng thứ 2 của puzzle
                        System.out.println(" g = " + g + ", h = " + h + ", f = " + f);
                    } else {
                        System.out.println();
                    }
                }
                System.out.println();
            }
        } else {
            System.out.println("Không tìm thấy đường đi từ trạng thái ban đầu đến trạng thái mục tiêu.");
        }
    }
}












