/*
Sorting: 2 sum-find a pair with given sum.

example-
arr={7,2,4,3,0,8,10}
target=9
*/

import java.util.Arrays;

public class Ssort2 {
    public static void main(String[] args) {
       int[] arr={7,0,4,3,2,8,10};
		Arrays.sort(arr);
		int target=9;
		int i = 0; 
		int j = arr.length-1;
		while(i<j){
		if(arr[i]+arr[j] == target){
		System.out.println("target hit: "+arr[i]+"+"+arr[j]+"="+target);
        break;
		}
		else if(arr[i]+arr[j] > target) j--;
		else if(arr[i]+arr[j] < target) i++;
		}
    }
}
