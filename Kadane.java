public class Kadane {
  public static int maxSubArray(int[] nums){
      int maxSum = Integer.MIN_VALUE;
      int currSum = 0;
      for(int num : nums){
         currSum+=num;
         maxSum = Math.max(maxSum, currSum);
         if(currSum < 0){
            currSum = 0;
         }
      }
      return maxSum;
  }
    public static void main(String[] args) {
      int [] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
      int result = maxSubArray(nums);
      System.out.println(result);
    }
}
