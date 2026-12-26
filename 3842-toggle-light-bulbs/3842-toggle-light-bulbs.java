class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> numbers = new ArrayList<>();
        for(int num:bulbs){
            if(numbers.contains(num)){
                for(int a=0;a<numbers.size();a++){
                    if(numbers.get(a)==num){
                        numbers.remove(numbers.get(a));
                    }
                }
            }
            else{
                numbers.add((num));
            }
        }
        Collections.sort(numbers);
        return numbers;
    }
}