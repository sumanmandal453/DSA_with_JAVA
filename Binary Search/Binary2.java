/*
Return first index of target element using binary search (first occrence)
ex- arr={1,1,2,2,2,3,4,5,5,5,6,7,8,11};
target element is 5
Output: index no. =7

*/
public class Binary2{
public static void main(String[] args){
int[] arr = {1,1,2,2,2,3,4,5,5,5,6,7,8,11};
int target = 5;
int lo = 0, hi=arr.length-1, indx=-1;
while(lo<=hi){
int mid =(lo+hi)/2;
if(arr[mid] > target) hi= mid-1;
else if(arr[mid] < target) lo = mid+1;
else{
indx = mid;
hi = mid-1;
}
}
System.out.println("array element 5 first occrence is: "+indx);
}
}