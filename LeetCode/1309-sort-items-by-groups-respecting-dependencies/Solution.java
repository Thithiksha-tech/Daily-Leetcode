
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++)
            if (group[i] == -1) group[i] = m++;

        List<Integer>[] g = new ArrayList[m];
        List<Integer>[] it = new ArrayList[n];
        List<Integer>[] items = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            g[i] = new ArrayList<>();
            items[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            it[i] = new ArrayList<>();
            items[group[i]].add(i);
        }

        int[] gi = new int[m], ii = new int[n];

        for (int i = 0; i < n; i++)
            for (int p : beforeItems.get(i)) {
                if (group[p] == group[i]) {
                    it[p].add(i);
                    ii[i]++;
                } else {
                    g[group[p]].add(group[i]);
                    gi[group[i]]++;
                }
            }

        List<Integer> go = topo(g, gi, range(m));
        if (go.size() != m) return new int[0];

        List<Integer> ans = new ArrayList<>();

        for (int x : go) {
            List<Integer> temp = topo(it, ii, items[x]);
            if (temp.size() != items[x].size())
                return new int[0];
            ans.addAll(temp);
        }

        return ans.stream().mapToInt(x -> x).toArray();
    }

    List<Integer> range(int n) {
        List<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) a.add(i);
        return a;
    }

    List<Integer> topo(List<Integer>[] g, int[] d,
                       List<Integer> nodes) {
        Queue<Integer> q = new LinkedList<>();

        for (int x : nodes)
            if (d[x] == 0) q.add(x);

        List<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {
            int x = q.poll();
            ans.add(x);

            for (int y : g[x])
                if (--d[y] == 0) q.add(y);
        }

        return ans;
    }
}
