package Arrays;

import java.util.Arrays;

public class Max2nd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1st technique
		int[] arr = {10, 5, 20, 8, 15};
		 int max=Integer.MIN_VALUE;
		 int smax=Integer.MIN_VALUE;
		for(int i =0;i<arr.length;i++) {
			
		  if(arr[i]>max)
		  {
			  smax=max;
			  max=arr[i];
		  }
		  else if(arr[i]>smax & arr[i]!=max)
		  {
			  smax=arr[i];
		  }
		
		}
		System.out.println(smax);
		//2nd technique
		Arrays.sort(arr);
		System.out.println(arr[arr.length-2]);
	}

}
