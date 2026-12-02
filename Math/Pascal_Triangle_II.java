package Math;

import java.util.ArrayList;
import java.util.List;

public class Pascal_Triangle_II {
    public static void main(String[] args) {

        int rowIndex = 3;

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i <= rowIndex; i++) {

            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    row.add(1);

                    continue;
                }

                int ele = ans.get(j - 1) + ans.get(j);
                row.add(ele);
            }

            ans = row;
        }

        System.out.println(ans);

    }

}
