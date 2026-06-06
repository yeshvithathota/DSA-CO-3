import java.util.*;

public class SlackChannelConnectivity {

    // Parent array stores representative of each set
    static int[] parent;

    // Rank array used for union by rank
    static int[] rank;

    // Size array stores size of each component
    static int[] size;

    // Find operation with path compression
    static int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union operation with union by rank
    static void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        // Already in same component
        if (rootX == rootY)
            return;

        // Attach smaller rank tree under larger rank tree
        if (rank[rootX] < rank[rootY]) {

            parent[rootX] = rootY;
            size[rootY] += size[rootX];

        } else if (rank[rootX] > rank[rootY]) {

            parent[rootY] = rootX;
            size[rootX] += size[rootY];

        } else {

            parent[rootY] = rootX;
            rank[rootX]++;
            size[rootX] += size[rootY];
        }
    }

    public static void main(String[] args) {

        int channels = 12000;

        // Example edges
        int[][] edges = {
            {1, 2},
            {2, 3},
            {4, 5},
            {6, 7},
            {7, 8},
            {8, 9}
        };

        parent = new int[channels + 1];
        rank = new int[channels + 1];
        size = new int[channels + 1];

        // Initialization
        for (int i = 1; i <= channels; i++) {
            parent[i] = i;
            rank[i] = 0;
            size[i] = 1;
        }

        // Process all edges
        for (int[] edge : edges) {
            union(edge[0], edge[1]);
        }

        // Count connected components
        HashSet<Integer> components = new HashSet<>();

        int largestComponent = 0;

        for (int i = 1; i <= channels; i++) {

            int root = find(i);

            components.add(root);

            largestComponent =
                Math.max(largestComponent, size[root]);
        }

        System.out.println("Connected Components = "
                + components.size());

        System.out.println("Largest Component Size = "
                + largestComponent);
    }
}
