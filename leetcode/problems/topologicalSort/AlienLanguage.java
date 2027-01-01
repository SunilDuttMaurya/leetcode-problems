class Solution {
    public String findOrder(String[] words) {
        // code here
        Map<Integer, ArrayList<Integer>> adj = new HashMap<>();
        boolean[] present = new boolean[26];
        int uniqueChars = 0;

        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'a';
                if (!present[c]) {
                    present[c] = true;
                    uniqueChars++;
                }
            }
        }
        
        int[] inDegree = new int[26];
        Arrays.fill(inDegree, 0);
        for(int i=0;i<words.length-1;i++) {
            String s1 = words[i];
            String s2 = words[i+1];
            boolean diffFound = false;
            for(int j = 0 ; j < Math.min(s1.length(), s2.length()); j++) {
                int ch1 = (int)(s1.charAt(j)-'a');
                int ch2 = (int)(s2.charAt(j)-'a');
                if (ch1 != ch2) {
                    adj.putIfAbsent(ch1, new ArrayList<>());
                    adj.get(ch1).add(ch2);
                    inDegree[ch2]++;
                    diffFound = true;
                    break;
                }
            }
            if (!diffFound && s1.length() > s2.length()) {
                return "";
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<26;i++) {
            if (inDegree[i] == 0 && present[i] == true) {
                q.add(i);
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while(q.size() > 0) {
          Integer ch = q.poll();
          sb.append((char)(ch + 'a'));
          if (adj.get(ch) == null) {
              continue;
          }
          
          ArrayList<Integer> it = adj.get(ch);
          for(int i=0;i< it.size();i++) {
              inDegree[it.get(i)]--;
              if (inDegree[it.get(i)] == 0) {
                  q.add(it.get(i));
              }
          }
        }
        return (sb.length() == uniqueChars) ? sb.toString() : "";        
    }
}