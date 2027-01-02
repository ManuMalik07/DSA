class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> l = new TreeSet<>();
        for( char  ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                l.add(ch-'0');
            }
        }
        if(l.size()<2){
            return -1;
        }
        ArrayList<Integer> list = new ArrayList<>(l);
        return list.get(list.size()-2);
        
    }
}