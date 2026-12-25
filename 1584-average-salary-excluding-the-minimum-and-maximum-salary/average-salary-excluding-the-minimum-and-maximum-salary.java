class Solution {
    public double average(int[] salary) {
        int min = salary[0];
        int max = salary[0];
        int sum = salary[0];
        int length = salary.length;
        for(int i = 1 ; i < length ; i++ ){
            if(salary[i] < min){
                min = salary[i];
            }
            else if(salary[i] > max){
                max = salary[i];
            }
            sum += salary[i];
        }
        sum = sum-max-min;
        return (double)sum/(length-2);
    }
}