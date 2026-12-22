class Solution {
    public String solution(String my_string, int n) {
        StringBuilder sb = new StringBuilder(); // 문자열 수정할 때 사용
        
        for(int i = 0; i<my_string.length(); i++){
            char ch = my_string.charAt(i);
            
            for(int j = 0; j<n; j++){
                sb.append(ch);
            }
        }
        
        return sb.toString(); // 버퍼에 쌓인 내용 최종 String 변환
    }
}