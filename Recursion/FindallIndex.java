import java.util.ArrayList;

public class FindallIndex {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 3, 7, 5, 9, 8};
        findallindex(arr, 8, 0);
        findallindex(arr, 7, 0);
        System.out.println(list);
    }
    static ArrayList<Integer> list = new ArrayList<>();
    static void findallindex(int[] arr, int target, int index){
        if(index == arr.length){
            return;
        }
        if(arr[index] == target){
            list.add(index);
        }
        findallindex(arr, target, index + 1);
    }
}
