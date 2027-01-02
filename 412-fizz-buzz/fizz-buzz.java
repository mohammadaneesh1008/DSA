class Solution {
    public List<String> fizzBuzz(int n) {
        ArrayList<String> ans = new ArrayList<>();
        for(int i=1;i<=n;i++){
            int x=0;
            if(i%3==0) x+=1;
            if(i%5==0) x+=2;
            switch(x){
                case 1:
                    ans.add("Fizz");
                    break;
                case 2:
                    ans.add("Buzz");
                    break;
                case 3:
                    ans.add("FizzBuzz");
                    break;
                default:
                    ans.add(i+"");
            }
        }
        return ans;
    }
}