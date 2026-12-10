class Solution {
    public double average(int[] salary) {
        Arrays.sort(salary);
        int sum = 0;
        int min = salary[0];
        int max = salary[salary.length - 1];
        double avg = 0;
        for (int i = 0; i < salary.length; i++) {
            sum += salary[i];
        }
        sum = sum - min - max;
        avg = (double) sum / (salary.length - 2);
        return avg;
    }
}
