class Solution {
    public String decodeString(String s) {
        Deque<String> stack = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i += 1){
            if(Character.isDigit(s.charAt(i))) continue;
            
            if(s.charAt(i) == ']'){
                StringBuilder sb = new StringBuilder();
                while(!stack.isEmpty() && 
                !Character.isDigit(stack.peekFirst().charAt(0))){
                    sb.insert(0, stack.pollFirst());
                }
                int idxOfOpen = Integer.parseInt(stack.pollFirst()) - 1;
                StringBuilder countString = new StringBuilder();
                while(idxOfOpen >= 0 && Character.isDigit(s.charAt(idxOfOpen))){
                    countString.insert(0, s.charAt(idxOfOpen));
                    idxOfOpen -= 1;
                }
                stack.offerFirst(sb.toString().repeat(Integer.parseInt(countString.toString())));
            }
            else if(s.charAt(i) == '['){
                stack.offerFirst(Integer.toString(i));
            }
            else{
                stack.offerFirst(s.charAt(i)+"");
            }
        }

        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()){
            ans.insert(0, stack.pollFirst());
        }

        return ans.toString();
    }
}