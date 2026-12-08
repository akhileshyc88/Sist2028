import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.Arrays;

class Codechef
{
    public static void SelectionSort(int nums[]) {
        for(int i = 0;i < nums.length;i++) {
            int idx = i;
            for(int j = i + 1;j < nums.length;j++) {
                if(nums[j] < nums[idx]) {
                    idx = j;
                }
            }
                 int temp = nums[i];
                 nums[i] = nums[idx];
                 nums[idx] = temp;
        }
    }

    public static void main (String[] args) {
        int arr[] = { 5, 4, 3, 2, 1};
        SelectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
