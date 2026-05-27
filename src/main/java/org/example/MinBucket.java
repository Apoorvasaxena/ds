package org.example;

public class MinBucket {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int i = 0;
        int count = 0;
        if(hamsters.length()==1 && hamsters.charAt(0) == 'H'){
            return -1;
        }
        if(hamsters.length()==1 && hamsters.charAt(0) == '.'){
            return 0;
        }
        while(i<arr.length){
            if(arr[i]=='H'){
                if(i-1>=0 && arr[i-1] =='B' || i+1<arr.length && arr[i+1] == 'B'){
                    i++;
                    continue;
                }
                if(i-1>=0 && arr[i-1] =='.' && i+1<arr.length && arr[i+1] == '.'){
                    arr[i+1] = 'B';
                    count++;
                }else if(i-1>=0 && arr[i-1] =='.'){
                    arr[i-1] = 'B';
                    count++;
                }else if(i+1<arr.length && arr[i+1]=='.'){
                    arr[i+1] = 'B';
                    count++;
                }else{
                    return -1;
                }
            }
            i++;
        }
        return count;
    }

    public static void main(String[] args) {
        MinBucket minBucket = new MinBucket();
        System.out.println(minBucket.minimumBuckets(".HH.H.H.H.."));
    }
}
