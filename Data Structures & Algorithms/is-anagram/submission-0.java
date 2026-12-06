// Time complexity : O(m+n) Space complexity O(K) k=s.length+t.length 
//refer to uncommented solution present below
// class Solution {
//     public boolean isAnagram(String s, String t) {
//        if(s.length()!=t.length()){
//             return false;
//         }
//         HashMap<Character,Integer> hms = new HashMap<Character,Integer>();
//         HashMap<Character,Integer> hmt = new HashMap<Character,Integer>();
//         for(int i = 0; i<s.length(); i++){
//             hms.put(s.charAt(i),hms.getOrDefault(s.charAt(i),0)+1);
//             hmt.put(t.charAt(i),hmt.getOrDefault(t.charAt(i),0)+1);
//         }
//         if(hms.size()!=hmt.size()){
//             return false;
//         }
//         for(Map.Entry<Character,Integer> o : hms.entrySet()){
//             Character c = o.getKey();
//             System.out.println(c);
//             int val = o.getValue();
//             if(hmt.containsKey(c)){
//                 if(val!=hmt.get(c)){
//                     return false;
//                 }
//             }else{
//                 return false;
//             }
            
//         }
//          return true;
//     }
// }

//optimal solution Time complexity : O(m+n) Space complexity O(1)
class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!=t.length()){
            return false;
        }
        int[] charFreq = new int[26];
        for(int i = 0; i<s.length();i++){
            charFreq[s.charAt(i)-'a']=charFreq[s.charAt(i)-'a']+1;
            charFreq[t.charAt(i)-'a']=charFreq[t.charAt(i)-'a']-1;
        }

        for(int val : charFreq){
            if(val!=0){
                return false;
            }
        }
        return true;
    }
}

