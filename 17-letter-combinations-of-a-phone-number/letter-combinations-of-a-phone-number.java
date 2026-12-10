class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }
        String[] phone={
            "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
        };
        solve(0,digits,"",phone,ans);
        return ans;
    }
    public static void solve(int ind,String digits,String current,String[] phone,List<String> ans){
        if(digits.length()==ind){
            ans.add(current);
            return ;
        }
        String letters=phone[digits.charAt(ind)-'0'];

        for(int i=0;i<letters.length();i++){
            solve(ind+1, digits, current+letters.charAt(i), phone, ans);
        }
    }
}