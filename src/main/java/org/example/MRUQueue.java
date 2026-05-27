package org.example;

import java.util.Deque;
import java.util.LinkedList;

public class MRUQueue
{
    Deque dq;
    public MRUQueue(int n) {
        dq = new LinkedList();
        int i =1;
        while(i<=n){
            dq.add(i++);
        }
    }

    public int fetch(int k) {
        assert dq.peekLast() != null;
        if (dq.peekLast().equals(k)){
            return k;
        }
        dq.remove(k);
        dq.addLast(k);
        return k;
    }
}
