class Solution {
    public boolean checkValidString(String s) {
        int leftMin = 0, leftMax = 0;
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            if( c  == '('){
                leftMin++;
                leftMax++;
            } else if (c == ')'){
                leftMin--;
                leftMax--;
            } else {
                leftMin--;
                leftMax++;
            }
            if(leftMax <0){
                return false; // too many ) to handle
            }
            if(leftMin < 0){
                leftMin = 0; //treat the surplus * as empty space and move on
            }
        }
        return leftMin == 0;
    }
}
