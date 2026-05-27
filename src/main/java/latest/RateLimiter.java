package latest;

import java.util.HashMap;
import java.util.Map;

public class RateLimiter {
//    enum Strategy{
//        private final String name;
//        Strategy(String name){
//           this.name = name;
//        }
//        public String getName()
//        String FIXED_WINDOW_COUNTER("fixed-window-counter")
//
//    }
    class Window{
        int size;
        int allowedRequest;
        int start;
        int end;
        int currCount;
       public Window(int size,
        int allowedRequest,
        int start,
        int end,
        int currCount){
           this.size = size;
           this.allowedRequest = allowedRequest;
           this.start = start;
           this.end = end;
           this.currCount = currCount;
       }

    }
    Map<String,Window> fixedWindowMap = new HashMap<>();
    Map<String,Window> slidngWindowMap = new HashMap<>();

    public void addResource(String resourceId, String strategy, String limits) {
        String[] limit = limits.split(",");
        if(strategy.equals("fixed-window-counter")){

            slidngWindowMap.remove(resourceId);
            fixedWindowMap.put(resourceId,new Window(Integer.valueOf(limit[1]),Integer.valueOf(limit[0]),0,Integer.valueOf(limit[0]) -1,Integer.valueOf(limit[1])));
        }else{

                fixedWindowMap.remove(resourceId);
            slidngWindowMap.put(resourceId,new Window(Integer.valueOf(limit[1]),Integer.valueOf(limit[0]),0,Integer.valueOf(limit[0]) -1,Integer.valueOf(limit[1])));
        }
    }

    public boolean isAllowed(String resourceId, int timestamp) {
        if(fixedWindowMap.containsKey(resourceId)){
            Window w = fixedWindowMap.get(resourceId);
            if(w.end<=timestamp){
                if(w.currCount>0){
                    w.currCount--;
                    return true;
                }
            }else{
                w.start = w.end;
                w.end = w.start+ w.allowedRequest;
                w.currCount = w.allowedRequest-1;
                if(w.currCount>0 && w.end<=timestamp){
                    return true;
                }else{
                    return false;
                }

            }
        }else if(slidngWindowMap.containsKey(resourceId)){

        }
        return false;
    }
}
