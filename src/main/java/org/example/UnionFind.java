//package org.example;
//
//import java.util.Arrays;
//
//// UnionFind.class
//class UnionFind {
//    private int[] root;
//    private int[] rank;
//
//    public UnionFind(int size) {
//        root = new int[size];
//        rank = new int[size];
//        for (int i = 0; i < size; i++) {
//            root[i] = i;
//            rank[i] = 1;
//        }
//    }
//
//    public int find(int x) {
//        while (x != root[x]) {
//            x = root[x];
//        }
//        return x;
//    }
//
//    public void union(int x, int y) {
//        int rootX = find(x); //0
//        int rootY = find(y);//4
//        if (rootX != rootY) {
//            Arrays.binarySearch()
//            if (rank[rootX] > rank[rootY]) {
//                root[rootY] = rootX;
//            } else if (rank[rootX] < rank[rootY]) {
//                root[rootX] = rootY;
//            } else {
//                root[rootY] = rootX;
//                rank[rootX] += 1;
//            }
//        }
//    }
//    public boolean connected(int x, int y) {
//        return find(x) == find(y);
//    }
//
//// App.java
//// Test Case
//
//    public static void main(String[] args) throws Exception {
//        UnionFind uf = new UnionFind(6);
//        // 1-2-5-6-7 3-8-9 4
//        uf.union(0, 1);
//        uf.union(1, 2);
//        uf.union(2, 3);
//        uf.union(4, 5);
//        uf.union(0, 5);
//
//        System.out.println(uf.find(5)); //0
//        System.out.println(uf.find(4));//0
//        System.out.println(uf.connected(4, 5)); // true
//        // 1-2-5-6-7 3-8-9-4
//
//    }
//}
