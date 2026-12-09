class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false; 
        }
        // tthink about the two char array, 
        // given teo string s and t return true
        // if the two strings are anagram of each other otherwise return false; 
        // 2 strings are anagram if they contains the same chatracter 
        // with each character appearing the same number of time regardless of the order
        // same charac, same occurence times, regardless of the order
        // s = "racecar"
        // t = "carrace"
        // first the native apporach is that we can sort each of the 2 string 
        // after that we can compare each character in each of the string 
        // here we are using java so the we first have to pay attendtion to the data type of the input array 
        // since we have two string we should break down two string int to individual character before we can do the compare 
        // first we convert tp character, 
        // second we will sort the char array [] 
        // ask the question is it match? if not return false, if yes keep checking 
        char [] sc=s.toCharArray(); 
        char [] st=t.toCharArray(); 

        // Java, Arrays.sort() modifies the original array directly.

        Arrays.sort(sc); 
        Arrays.sort(st); 

        // think about why we got an index out of bound error, becuase we sc and st counld be in diff length
        // think about what this qutiosn is asking is that if the two array has diff length, it can not be anagram, 
        // so first we can check wether the two are the same length
        
        for(int i=0; i<sc.length; i++){
            if(sc[i]!=st[i]){
                return false; 
            }
        }
        return true;

    }
}
