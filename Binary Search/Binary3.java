/*
Return last index of target element using binary search (last occrence)
ex- arr={1,1,2,2,2,3,4,5,5,5,6,7,8,11};
target element is 5
Output: index no. =9

*/
public class Binary3{
public static void main(String[] args){
int[] arr = {1,1,2,2,2,3,4,5,5,5,6,7,8,11};
int target = 2;
int lo = 0, hi=arr.length-1, indx=-1;
while(lo<=hi){
int mid =(lo+hi)/2;
if(arr[mid] > target) hi= mid-1;
else if(arr[mid] < target) lo = mid+1;
else{
indx = mid;
lo = mid+1;
}
}
System.out.println("array element 5 Last occrence is: "+indx);
}
}