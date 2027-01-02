class Solution {
    public boolean isValid(String s) {
        int top = -1;
        int n = s.length();
        Character[] stack = new Character[s.length()];
        for(int i=0;i<n;i++){
            char x= s.charAt(i);
            if(x=='('||x=='{'||x=='['){
                stack[++top]=x;
            }
            else{if(top==-1||x==')'&&stack[top]!='('||x=='}'&&stack[top]!='{'||x==']'&&stack[top]!='['){
                return false;
            }
            top--;
        }
        }
        if(top!=-1){
            return false;
        }
        return true;
        
    }
}
