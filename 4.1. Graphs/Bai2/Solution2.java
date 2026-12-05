import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution2 {

    static int[] findShortestReach(ArrayList<ArrayList<Integer>> graph, int start) {
        int[] costs = new int[graph.size()];
        int UNIT_COST = 6;
        for (int i = 0; i < costs.length; ++i) costs[i] = -1;

        Queue<Integer> queue = new LinkedList<>();

        // Đánh dấu đỉnh xuất phát có chi phí bằng 0 và đưa vào hàng đợi
        costs[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            // Duyệt tất cả các đỉnh nối trực tiếp với đỉnh curr
            for (int neighbor : graph.get(curr)) {
                // Nếu chưa thăm (costs vẫn là -1) thì cập nhật khoảng cách và đưa vào hàng đợi
                if (costs[neighbor] == -1) {
                    costs[neighbor] = costs[curr] + UNIT_COST;
                    queue.add(neighbor);
                }
            }
        }

        return costs;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int Q = scanner.nextInt();
        for (int q = 0; q < Q; ++q) {
            int N, M, start;
            N = scanner.nextInt();
            M = scanner.nextInt();
            ArrayList<ArrayList<Integer>> graph = new ArrayList<ArrayList<Integer>>();
            for (int i = 0; i <= N; ++i) {
                graph.add(new ArrayList<Integer>());
            }
            for (int i = 0; i < M; ++i) {
                int n1, n2;
                n1 = scanner.nextInt();
                n2 = scanner.nextInt();
                graph.get(n1).add(n2);
                graph.get(n2).add(n1);
            }
            start = scanner.nextInt();
            int[] costs = findShortestReach(graph, start);
            for (int i = 1; i < costs.length; ++i) {
                if (i == start) continue;
                System.out.print(costs[i] + " ");
            }
            System.out.println();
        }
    }
}
