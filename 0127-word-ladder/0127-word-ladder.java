class Solution {
    public int ladderLength(String st, String ed, List<String> words) {
        Queue<String> q=new LinkedList<>();
        Set<String> set=new HashSet<>();
        q.add(st);
        set.add(st);
        // if(!words.contains(ed)){
        //     return 0;
        // }
        HashSet<String> w=new HashSet<>();
        for(String s:words){
            w.add(s);
        }
        int moves=1;
        while(!q.isEmpty()){
            int size=q.size();
            for(int k=0;k<size;k++){
                String cur=q.poll();
                if(cur.equals(ed)){
                    return moves;
                }
                char[] ch=cur.toCharArray();
                for(int i=0;i<cur.length();i++){
                    char chr=cur.charAt(i);
                    for(char c='a';c<='z';c++){
                      
                        if(ch[i]==c){
                            continue;
                        }
                        ch[i]=c;
                        String newstr=new String(ch);
                        if(w.contains(newstr)&&!set.contains(newstr)){
                            q.add(newstr);
                            set.add(newstr);
                        }
                  
                    }
                    ch[i]=chr;
                    
                }
            }
            moves++;
        }
        return 0;
        
    }
}