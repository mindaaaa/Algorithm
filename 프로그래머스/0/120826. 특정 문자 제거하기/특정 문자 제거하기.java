class Solution {
    public String solution(String my_string, String letter) {
        StringBuilder sb = new StringBuilder();
    
        char target = letter.charAt(0); // letter은 String이므로 char 변환
        for(int i = 0; i<my_string.length(); i++){
            char ch = my_string.charAt(i);
            if(ch != target){
                sb.append(ch);
            }
        }
        
        return sb.toString();
    }
}