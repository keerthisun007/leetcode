class Solution {
    public String trafficSignal(int timer) {
        String keerthi = (timer==0)? "Green":(timer==30)?"Orange":(timer>30 && timer<=90)?"Red":"Invalid";
        return keerthi;
    }
}