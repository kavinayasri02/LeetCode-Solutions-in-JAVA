import java.util.*;
class Solution {
    public int find(int[]p,int x){
        if(p[x] != x){
            p[x] = find(p,p[x]);
        }
        return p[x];
    }
    public void union(int[]p,int[]r,int x,int y){
     int rX = find(p,x);
     int rY = find(p,y);
     if(rX == rY){
        return;
     }
     if(r[rX] < r[rY]){
        p[rX] = rY;
     }
     else if(r[rX] > r[rY]){
        p[rY] = rX;
     }else{
        p[rY] = rX;
        r[rX]++;
     }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[]p = new int[n];
        int[]r = new int[n];
        for(int i=0;i<n;i++){
            p[i] = i;
        }
        for(List<Integer> pair : pairs){
            int x = pair.get(0);
            int y = pair.get(1);
            union(p,r,x,y);
        }
        Map<Integer,PriorityQueue<Character>> map = new HashMap<>();
        for(int i=0;i<n;i++){
        int root = find(p,i);
        map.putIfAbsent(root,new PriorityQueue<>());
        map.get(root).offer(s.charAt(i));
    }
    StringBuilder res = new StringBuilder();
      for(int i = 0;i < n;i++){
        int root = find(p,i);
        char small = map.get(root).poll();
        res.append(small);
    }
    return res.toString();
    }
}