package org.example;

import java.util.ArrayList;
import java.util.List;

public class EmployeeFreeTIme {
    static class Interval {
        public int start;
        public int end;

        public Interval(int _start, int _end) {
            start = _start;
            end = _end;
        }
    }
    public List<Interval> employeeFreeTime(List<List<Interval>> schedule) {
        List<Interval> faltList = new ArrayList<>();
        for(List<Interval> l: schedule){
            faltList.addAll(l);
        }
        List<Interval> overlap = new ArrayList<>();
        List<Interval> res = new ArrayList<>();
            faltList.sort((a, b) -> {
                if (a.start == b.start) {
                    return Integer.compare(a.end, b.end);
                }
                return Integer.compare(a.start, b.start);
            });
        overlap.add((faltList.getFirst()));
        for(int i = 1;i<faltList.size();i++){
            if(faltList.get(i).start<=overlap.getLast().end){
                Interval o = overlap.getLast();
                overlap.remove(o);
                o.end = faltList.get(i).end;
                overlap.add(o);
            }else{
                overlap.add(faltList.get(i));
            }
        }
        if(overlap.size()==1){
            res.add(overlap.getFirst());
        }
        for(int i = 1;i<overlap.size();i++){
            Interval in = new Interval (overlap.get(i-1).end, overlap.get(i).start);
            res.add(in);
        }
        return res;
    }

    public static void main(String[] args) {
        EmployeeFreeTIme employeeFreeTIme = new EmployeeFreeTIme();
       List<List<Interval>> schedule = new ArrayList<>();
        List<Interval> l1 = List.of(new Interval(1,2), new Interval(5,6));
        List<Interval> l2 = List.of(new Interval(1,3),new Interval(4,10));
        schedule.add(l1);
        schedule.add(l2);
        employeeFreeTIme.employeeFreeTime(schedule);

    }
}
