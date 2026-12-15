import java.util.*;
class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> list = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) 
        {
            for (int j = 0; j < n; j++) 
            {

                if (land[i][j] == 1) 
                {
                    int r2 = i;
                    int c2 = j;

                    while (r2 + 1 < m && land[r2 + 1][j] == 1) 
                    {
                        r2++;
                    }

                    while (c2 + 1 < n && land[i][c2 + 1] == 1) 
                    {
                        c2++;
                    }

                    list.add(new int[]{i, j, r2, c2});

                    for (int r = i; r <= r2; r++) 
                    {
                        for (int c = j; c <= c2; c++) 
                        {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}
