class Solution {
    public final String smallestStringWithSwaps(final String s, final List<List<Integer>> pairs) {
        final char[] sCharArr = s.toCharArray(); 
        final int[] ds = new int[s.length()];
        final Map<Integer, List<Integer>> groups = new HashMap<>();
        
        Arrays.fill(ds, -1);
        
        for (final List<Integer> pair : pairs) {
            int small = find(ds, pair.get(0)), large = find(ds, pair.get(1));
            
            if (small != large) {
                if (small > large) {
                    final int temp = large;
                    large = small; 
                    small = temp; 
                }
                ds[small] += ds[large];
                ds[large] = small; 
            }
        }
        
        
        for (int i = 0; i < s.length(); i++) {
            int key = find(ds, i);
            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(i);
        }
        
        for (final List<Integer> group : groups.values()) {
            final char[] substr = new char[group.size()];
            int i = 0;
            
            for (int index : group) {
                substr[i++] = s.charAt(index);
            }
            
            Arrays.sort(substr);
            i = 0;
            
            for (int index : group) {
                sCharArr[index] = substr[i++];
            }
        }
        
        return new String(sCharArr);
    }
    
    private final int find(final int[] ds, final int index) {
        return (ds[index] < 0) ? index : (ds[index] = find(ds, ds[index])); 
    }
}