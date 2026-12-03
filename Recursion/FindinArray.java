
public class FindinArray {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 7, 2, 5};
        System.out.println(find(arr,7,5));
        System.out.println(findindex(arr,2,1));
    }
    static boolean find(int[] arr, int target, int index){
        if( index == arr.length){
            return false;
        }
        return arr[index] == target || find(arr, target, index + 1);
    }
    static int findindex(int[] arr, int target, int index){
        if(index == arr.length){
            return -1;
        } 
        if( arr[index] == target){
            return index;
        } else {
            return findindex(arr,target,index + 1);
        }
    }
}
