
import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            arr.add(i);
        }

        int f = 1;
        for (int i = 1; i < n; i++) {
            f = f * i;
        }

        k = k - 1;

        StringBuilder ans = new StringBuilder();
        while (arr.size() > 0) {

            int index = k / f;

            ans.append(arr.get(index));

            arr.remove(index);

            k = k % f;

            if (arr.size() > 0) {
                f = f / arr.size();
            }
        }

        return ans.toString();
    }
}
