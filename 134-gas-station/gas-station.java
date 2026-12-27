class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int currentgas=0;
        int starting=0;
        int totalgas=0;
        int totalcost=0;
        for(int i=0;i<gas.length;i++){
                totalgas+=gas[i];
                totalcost+=cost[i];
            }
        if(totalgas<totalcost){
                return -1;
            }

        for(int i=0;i<gas.length;i++){
            currentgas=currentgas+gas[i]-cost[i];
            if(currentgas<0){
                currentgas=0;
                starting=i+1;
            }
           
        }
        return starting;

        
    }
}