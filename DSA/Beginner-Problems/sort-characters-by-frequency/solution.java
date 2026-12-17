class Solution {    
    public List<Character> frequencySort(String s) {
        // Your code goes here
        List<Character> ls = new ArrayList<>();
        int[] freq = new int[256];

        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i)]++;
        }

        while(true){
            int max =0;
            for(int i = 1; i < freq.length; i++){
                if(freq[i] > freq[max]){
                    max = i;
                }
            }
            if(freq[max] == 0) break;
            ls.add((char) max);
            freq[max] = 0;
        }
        return ls;
    }
}