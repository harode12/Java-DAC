import java.util.Scanner;
public class assignment2 {

	public static void main(String[] args) {
	System.out.println("Enter the length of array");
	Scanner sc= new Scanner (System.in);
	int n = sc.nextInt();
	int[] arr = new int [n];
	displayArr(arr);
	System.out.println("enter which palce vallue to find");
	int no=sc.nextInt();
	  if (no > n || no <= 0) {
          System.out.println("Invalid input for nth maximum. Must be between 1 and " + n);
      } else {
	int maxnum=findNthMax(arr,no);
	System.out.println(no+" Maximum value :  "+maxnum);
	}
//	isPrime(maxnum);
	//factOfNo(arr);
	//allPrimeNo(arr);
//	int sum=oddNumSum(arr);
//	System.out.println("sum of odd numbers in array "+ sum);
	sc.close();
	}
	public static void displayArr(int [] arr) {
		Scanner sc=new Scanner(System.in);
		for (int i=0;i<arr.length;i++) {
			System.out.println("enter values in array");
			 arr[i]=sc.nextInt();
		}
	}
	
	public static void allPrimeNo(int [] arr) {
		for(int i=0; i<arr.length;i++) {
				//System.out.println("input value for"+arr.length);
				 int num = arr[i];
				 if(num<1) {
					 System.out.println("enter a no above 2"); 
				 }
				 else if(num==2) {
					 System.out.println("the number is a prime number"+ num); 
				 }
				 else if(num % i == 0) {
					
				System.out.println("it is not a prime number" + num);
				}else System.out.println("the number is a prime number:" + num);
				
			}
		}
		
public static int oddNumSum(int []arr) {
	int sum=0;
	for (int i=0;i<arr.length;i++) {
		 int num = arr[i];
		 if(num<1) {
			 System.out.println("enter a larger no"); 
		 }
		 else if(num%2==1) {
			 System.out.println("the number is a odd number"+ num);
			sum=sum+num;
			 System.out.println("the sum of odd number"+ num);
		}else  System.out.println("the number is not an odd number"+ num);
	}return sum;
}
	
public static void factOfNo(int [] arr) {
	
	
	
	for(int i=0;i<arr.length;i++) {
		int num=arr[i];
	//	System.out.println("the fact of no "+num);
		if(num<7) {
			int f=1;
			for(int j=1 ;j<=num;j++) {
				f=f*j;
				}
		System.out.println("the fact of no "+f);
	
		}else
			System.out.println(num+" no is greater than 7");
		
	}
}


//public static int nthMax(int [] arr, int n) {
//	for(int i=0;i<n;i++) {
//		int pos = maxPos(arr,i);
//		int temp=arr[i];
//		arr[i]=pos;
//		pos=temp;
//				
//	}
//	return arr[n-1];
//}
//
//private static int maxPos(int []arr ,int start) {
//	int pos =start;
//	int max=arr[pos];
//	for(int i=start+1;i<arr.length;i++) {
//		if(arr[i]>max) {
//			pos=i;
//			max=arr[i];
//		}
//	} return pos;
//}
//


public static int findNthMax(int[] arr, int n) {
	for(int i=0;i<n;i++) {
		int pos=findMaxpos(arr,i);
		//swap(i,pos)
		int temp=arr[i]; ///[7,5,3,2,2]
		arr[i]=arr[pos];
		arr[pos]=temp;
		//displayData(arr);
//		System.out.println("it is arr[pos]" +temp);
		
	}
	int max=arr[n-1];
	for (int j=2;j<max;j++) {
		if(max % j == 0) {
				
				System.out.println("it is not a prime number" +max);
				break;
				}else if (max%5==0){
					System.out.println("it is not a prime number" +max);

				} else  System.out.println("the number is a prime number:" + max);
		break;
				
		}

	return arr[n-1];
	
}
private static int findMaxpos(int[] arr, int start) {
	int pos=start;
	int max=arr[pos];
	for(int i=start + 1 ;i<arr.length;i++) {
		if(arr[i] > max) {
			pos=i;
			max=arr[i];
		}
	}
	return pos;
}


}
	

