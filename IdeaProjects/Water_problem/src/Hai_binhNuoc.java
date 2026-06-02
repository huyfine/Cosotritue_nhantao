import java.util.*;

public class Hai_binhNuoc {
    static int jug1_capacity = 4; // Dung tích của bình 1
    static int jug2_capacity = 3; // Dung tích của bình 2
    static int goal = 2; // Mục tiêu cần đạt được

    // Hàm kiểm trang thái hiện tại có hợp lệ khong?
    static class State {
        int jug1_cur; // Số lượng nước trong bình 1
        int jug2_cur; // Số lượng nước trong bình 2

        public State(int jug1, int jug2) {
            jug1_cur = jug1;
            jug2_cur = jug2;
        }

        @Override
        public int hashCode() {
            return Objects.hash(jug1_cur, jug2_cur);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            State state = (State) obj;
            return jug1_cur == state.jug1_cur && jug2_cur == state.jug2_cur;
        }
    }

    static Queue<State> visited = new LinkedList<>(); // Các trạng thái đã thăm
    static Set<State> openSet = new HashSet<>(); // Tập hợp các trạng thái mở
    static Set<State> closedSet = new HashSet<>(); // Tập hợp các trạng thái đóng

    // Hàm kiểm tra xem trạng thái có hợp lệ hay không
    public static boolean checkState(State state) {
        return state.jug1_cur >= 0 && state.jug1_cur <= jug1_capacity &&
                state.jug2_cur >= 0 && state.jug2_cur <= jug2_capacity;
    }

    // Hàm tạo ra các trạng thái tiếp theo từ một trạng thái cho trước
    public static List<State> getNextStates(State state) {
        List<State> nextStates = new ArrayList<>();
        nextStates.add(new State(jug1_capacity, state.jug2_cur)); // Đổ đầy bình 1
        nextStates.add(new State(state.jug1_cur, jug2_capacity)); // Đổ đầy bình 2
        nextStates.add(new State(0, state.jug2_cur)); // Làm trống bình 1
        nextStates.add(new State(state.jug1_cur, 0)); // Làm trống bình 2

        // Chuyển nước từ bình 1 sang bình 2
        int pourWater = Math.min(state.jug1_cur, jug2_capacity - state.jug2_cur);
        nextStates.add(new State(state.jug1_cur - pourWater, state.jug2_cur + pourWater));

        // Chuyển nước từ bình 2 sang bình 1
        pourWater = Math.min(state.jug2_cur, jug1_capacity - state.jug1_cur);
        nextStates.add(new State(state.jug1_cur + pourWater, state.jug2_cur - pourWater));

        return nextStates;
    }

    // Kiểm tra xem trạng thái có phải là mục tiêu không
    public static boolean isGoal(State state) {
        return state.jug1_cur == goal || state.jug2_cur == goal;
    }

    // Hàm BFS,triển khai thuật toán tìm kiếm theo chiều rộng
    public static int bfs() {
        Queue<State> queue = new LinkedList<>();
        State start = new State(0, 0); // Trạng thái ban đầu
        visited.add(start);
        queue.add(start);
        openSet.add(start);
        int steps = 0; // Số bước thực hiện
        while (!queue.isEmpty()) {
            System.out.println("Bước " + steps);
            System.out.println("Tập OPEN:");
            for (State state : openSet) {
                System.out.println("(" + state.jug1_cur + ", " + state.jug2_cur + ")");
            }
            System.out.printf("Tập CLOSED:");
            for (State state : closedSet) {
                System.out.println("(" + state.jug1_cur + ", " + state.jug2_cur + ")");
            }

            System.out.println("\nTrạng thái đang xét:");
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                State currentState = queue.poll();
                System.out.println("(" + currentState.jug1_cur + ", " + currentState.jug2_cur + ")");
                if (isGoal(currentState)) {
                    System.out.println("Đã đạt được trạng thái mục tiêu sau " + steps + " bước.");
                    System.out.println("Trạng thái mục tiêu: (" + currentState.jug1_cur + ", " + currentState.jug2_cur + ")");
                    return steps;
                }
                openSet.remove(currentState);
                closedSet.add(currentState);
                for (State nextState : getNextStates(currentState)) {
                    if (!visited.contains(nextState) && checkState(nextState)) {
                        queue.add(nextState);
                        visited.add(nextState);
                        if (nextState.jug1_cur != jug1_capacity || nextState.jug2_cur != jug2_capacity)
                            openSet.add(nextState);
                        System.out.println("Trạng thái được sinh ra: (" + nextState.jug1_cur + ", " + nextState.jug2_cur + ")");
                    }
                }
            }
            steps++; // Tăng số bước thực hiện
        }
        return -1; // Trả về -1 nếu không tìm thấy kết quả
    }
    //Hàm main thực hiện gọi hàm thực hiện thuật toán BFS;
    public static void main(String[] args) {
        int steps = bfs(); // Thực hiện thuật toán tìm kiếm theo chiều rộng và lấy số bước để đạt được mục tiêu
    }
}

