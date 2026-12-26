class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> onbulbs = new ArrayList<>();
        for(Integer x : bulbs){
            if(onbulbs.contains(x)){
                onbulbs.remove(Integer.valueOf(x));
            }
            else{
                onbulbs.add(x);
            }
        }
        Collections.sort(onbulbs);
        return onbulbs;
    }
}