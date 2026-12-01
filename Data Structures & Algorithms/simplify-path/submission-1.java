class Solution {
    public String simplifyPath(String path) {
        // /neetcode/practice/.../../courses
        String[] parts = path.split("/");

        StringBuilder ans = new StringBuilder();
        Deque<String> stack = new ArrayDeque<>();

        for(String p: parts){
            if(p.isEmpty() || p.isBlank() || p.equals(".")) continue;
            if(p.equals("..")){
                if(!stack.isEmpty()) stack.pollFirst();
            }
            else{
                stack.offerFirst(p);
            }
        }

        if(stack.isEmpty()) return "/";

        while(!stack.isEmpty()){
            ans.insert(0,"/" + stack.pollFirst());
        }

        return ans.toString();
    }
}