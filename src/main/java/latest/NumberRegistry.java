package latest;

import java.util.*;

public class NumberRegistry {
    private final boolean[] registry;
    int minAval = 0;


    public NumberRegistry(int n) {
        registry = new boolean[n];
        Arrays.fill(registry,true);

    }

    public int fetch() {
        int ans = 0;
        if(minAval < registry.length && registry[minAval]){
            ans = minAval;
            minAval++;
            return ans;
        }
        for(int i = minAval;i<registry.length;i++){
            if(registry[i]){
                registry[i] = false;
                minAval = i+1;
                return i;
            }
        }
        return -1;
    }

    public boolean isAvailable(int number) {
        if(number>registry.length){
            return false;
        }
        if(registry[number]){
            return true;
        }
        return false;
    }

    public void returnNumber(int number) {
        if(number>registry.length){
            throw new IllegalArgumentException("number not supported");
        }
        minAval = Math.min(minAval,number);
        registry[number] = true;
    }
}
