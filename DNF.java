public class DNF{

    public static void sortColors(int[] num){
         int low = 0;
         int mid = 0;
         int high = num.length-1;

         while(mid<=high){
            if(num[mid] == 0){
                swap(num,low,mid);
                low++;
                mid++;

            }
            else if(num[mid] == 1){
                mid++;

            }
            else{
                swap(num,mid,high);
                high--;
            }
         }
    }
    public static void swap(int[] num,int i,int j){
        int temp = num[i];
        num[i] = num[j];
        num[j] = temp;
    }
     public static void printArray(int[] num) {
        for (int nums : num) {
            System.out.print(nums + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] num ={2,0,2,1,1,0};
        sortColors(num);
        printArray(num);
    }
}