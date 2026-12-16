package Arrays;

public class Missingnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int[] arr= {1,2,3,5};
  int total=arr.length+1;
  int missing= total*(total+1)/2;
  
  int sum=0;
  for(int i=0;i<arr.length;i++)
  {
	  sum+=arr[i];
  }
//  System.out.println(missing);
  System.out.println(sum);
  System.out.println(missing-sum);
	}

}
