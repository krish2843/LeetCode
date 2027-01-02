class Solution {
    public int secondHighest(String s) {
        int flar=-1;
        int sec=-1;
        int val=0;
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)==true){
                val=ch-'0';
            
            if(val>flar){
                sec=flar;
                flar=val;
            }else if(val>sec&&val!=flar){
                sec=val;
            }
            }
        }
        return sec;
    }
}