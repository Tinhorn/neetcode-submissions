class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String,List<String>> result = new HashMap<>();

        for(String str : strs){
            boolean found = false;
            for(String key : result.keySet()){
                if(isAnagram(key,str)){
                   List<String> list = result.get(key);
                   list.add(str);
                   result.put(key,list);
                   found = true;
                }
            }

             if(!found){
                    List<String> l = new ArrayList<String>();
                    l.add(str);
                    result.put(str,l);
                }
        }

        return new ArrayList<List<String>>(result.values());

    }

    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }
       
       int[] count = new int[26];

       for(int i = 0; i < s.length(); i++){
           count[s.charAt(i) - 'a']++;
           count[t.charAt(i) - 'a']--;
       }

       for(int val : count){
           if(val != 0) return false;
       }

       return true;
    }
}
