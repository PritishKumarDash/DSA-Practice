class Solution {
    public boolean canAliceWin(int n) {
        boolean alice = true;
        int init = 10;

        while(init != 0 && n != 0){

            if(n < init){
                return !alice;
            }

            n = n - init;
            init--;
            alice = !alice;
            
        }
        return !alice;
    }
}