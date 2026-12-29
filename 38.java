class Solution {
    public String countAndSay(int n) {
        String res = "1";
        String s = "1";
        String result = "";
        while(n>1){
            s = res;
            int count = 0;
            int lv = 0;
            for(int i=0;i<s.length();i++){
                count = 1;
                lv = Integer.parseInt(String.valueOf(s.charAt(i)));
                while(i+1<s.length()&&Integer.parseInt(String.valueOf(s.charAt(i+1)))==lv){
                    
                    count++;
                    i++;
                }
                result += String.valueOf(count)+String.valueOf(lv);
            }
            res = result;
            result = "";
            n--;
        }
        return res;
    }
}
