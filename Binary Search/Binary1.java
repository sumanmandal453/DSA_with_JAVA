public class Binary1{
public static void main(String[] args){
int[] arr = {1,2,3,4,5};
int target = 6;
int n = arr.length;
int lo = 0, hi = n-1;
int  f = 0;
while(lo<= hi){
int mid = (lo+hi)/2;
if(arr[mid]==target){
System.out.println("we hit the target element!");
System.out.println("the index is: "+mid);
f=1;
break;

}
else if(arr[mid] < target){
lo = mid+1;
}
else hi = mid-1;
}
if(f == 0) System.out.println("Element is not in the array!");
}
}