class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false; 
        }
        // in the 2 maps we want to be able to add the c, character as the key and the frequency that the c apprear to be the value count 
        HashMap <Character, Integer> sMap=new HashMap<>(); 
        HashMap <Character, Integer> tMap=new HashMap<>(); 

        char [] sChar=s.toCharArray(); 
        char [] tChar=t.toCharArray(); 

        for(int i=0; i<sChar.length; i++){

            sMap.put(sChar[i], sMap.getOrDefault(sChar[i],0)+1);
        }
        for(int j=0; j<tChar.length; j++){
        // pay attention that we swith to j now 
            tMap.put(tChar[j], tMap.getOrDefault(tChar[j],0)+1); 
        }

        return sMap.equals(tMap); 

        // create two map and coompare the two map 
        // int he 

    }
}
