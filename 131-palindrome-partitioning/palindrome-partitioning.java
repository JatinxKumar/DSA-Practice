class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        solve(s,0,new ArrayList<>(),ans);

        return ans;
    }
    void solve(String s,int start,List<String> curr,List<List<String>> ans){
            if(start==s.length()){
                ans.add(new ArrayList<>(curr));
                return;
            }
            for(int end=start;end<s.length();end++){
                String sub = s.substring(start,end+1);
                if(isPal(sub)){
                    curr.add(sub);
                    solve(s,end+1,curr,ans);
                    curr.remove(curr.size()-1);
                }
            }
    }
    boolean isPal(String s){
        int l=0,r=s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r))return false;
            l++;
            r--;
        }
        return true;
    }
}