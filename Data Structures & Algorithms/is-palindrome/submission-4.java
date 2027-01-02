class Solution {
    public boolean isPalindrome(String s) {
        int l=0;
        String res=s.toLowerCase();
        int r=res.length()-1;
        while(l<=r){
            if(!Character.isLetterOrDigit(res.charAt(l))){
                l++;
            }
            else if(!Character.isLetterOrDigit(res.charAt(r))){
                r--;
            }
            else{if(l<r&&res.charAt(l)!=res.charAt(r)){
                return false;
            }
            l++;
            r--;
            }
            

        }
        return true;
        
    }
}
