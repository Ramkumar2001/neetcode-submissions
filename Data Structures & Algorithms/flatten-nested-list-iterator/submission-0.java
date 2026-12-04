class NestedIterator {

    private final List<Integer> ans;
    private int index;
    public NestedIterator(List<NestedInteger> nestedList) {
        ans = new ArrayList<>();
        index = 0;
        flattened(nestedList);
        System.out.println(ans);
    }
    public Integer next() {
        return ans.get(index++);
    }
    public boolean hasNext() {
        return !(index == ans.size());
    }

    private void flattened(List<NestedInteger> list){
        if(list.size() == 0) return;
        for(NestedInteger n : list){
            if(n.isInteger()){
                ans.add(n.getInteger());
            }
            else{
                flattened(n.getList());
            }
        }
    }
}
