import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class Haibinhnuoc {
    public static Boolean solution(int x, int y, int z){
        if(x + y < z){
            return false;
        }
        int[] directions = {x, -x, y, -y}; // Added semicolon here
        Queue<Integer> q = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();
        q.offer(0); // Removed e: and corrected the value
        visited.add(0); // Removed e: and corrected the value
        while(!q.isEmpty()){
            int curr = q.poll();
            if(curr == z){ // Changed = to ==
                return true;
            }
            for(int dir : directions){ // Changed variable name to dir
                int total = curr + dir;
                if(total == z){
                    return true;
                }
                if(total < 0 || total > x + y){
                    continue;
                }
                if(!visited.contains(total)){
                    visited.add(total);
                    q.offer(total);
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        int capacity_j1 = 3;
        int capacity_j2 = 4;
        int measure = 4;
        System.out.println(solution(capacity_j1, capacity_j2, measure)); // Removed space after method name
    }
}
