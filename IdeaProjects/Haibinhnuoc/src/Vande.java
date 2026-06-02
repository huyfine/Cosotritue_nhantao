import java.util.*;

class State {
    int x, y;

    State(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof State)) return false;
        State other = (State) obj;
        return this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

public class Vande {
    public static void main(String[] args) {
        int target = 2; // Target amount of water

        State initial = new State(0, 0);
        Queue<State> queue = new LinkedList<>();
        Set<State> visited = new HashSet<>();
        Map<State, State> parent = new HashMap<>();

        queue.offer(initial);
        visited.add(initial);

        while (!queue.isEmpty()) {
            State current = queue.poll();

            // Check if target is reached
            if (current.x == target || current.y == target) {
                // Print the solution path
                printSolution(current, parent);
                return;
            }

            // Pour water from one jug to another
            pourWater(current, queue, visited, parent);
        }

        System.out.println("No solution found.");
    }

    private static void pourWater(State current, Queue<State> queue, Set<State> visited, Map<State, State> parent) {
        // Pour from jug 1 to jug 2
        pourFromAToB(current, 4, 3, queue, visited, parent);

        // Pour from jug 2 to jug 1
        pourFromAToB(current, 3, 4, queue, visited, parent);

        // Empty jug 1
        State emptyJug1 = new State(0, current.y);
        if (!visited.contains(emptyJug1)) {
            visited.add(emptyJug1);
            queue.offer(emptyJug1);
            parent.put(emptyJug1, current);
        }

        // Empty jug 2
        State emptyJug2 = new State(current.x, 0);
        if (!visited.contains(emptyJug2)) {
            visited.add(emptyJug2);
            queue.offer(emptyJug2);
            parent.put(emptyJug2, current);
        }

        // Fill jug 1
        State fillJug1 = new State(4, current.y);
        if (!visited.contains(fillJug1)) {
            visited.add(fillJug1);
            queue.offer(fillJug1);
            parent.put(fillJug1, current);
        }

        // Fill jug 2
        State fillJug2 = new State(current.x, 3);
        if (!visited.contains(fillJug2)) {
            visited.add(fillJug2);
            queue.offer(fillJug2);
            parent.put(fillJug2, current);
        }
    }

    private static void pourFromAToB(State current, int fromCapacity, int toCapacity, Queue<State> queue,
                                     Set<State> visited, Map<State, State> parent) {
        int remainingSpaceB = toCapacity - current.y;
        if (current.x > 0 && remainingSpaceB > 0) {
            int transferAmount = Math.min(current.x, remainingSpaceB);
            State newState = new State(current.x - transferAmount, current.y + transferAmount);
            if (!visited.contains(newState)) {
                visited.add(newState);
                queue.offer(newState);
                parent.put(newState, current);
            }
        }
    }

    private static void printSolution(State current, Map<State, State> parent) {
        List<State> path = new ArrayList<>();
        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }
        Collections.reverse(path);

        System.out.println("Solution:");
        for (State state : path) {
            System.out.println("(" + state.x + ", " + state.y + ")");
        }
    }
}


