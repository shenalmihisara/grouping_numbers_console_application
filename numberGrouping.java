import java.util.*;
class numberGrouping{
	
	public static int[] extendsAr(int[] ar){
		int temp[] = new int[ar.length+1];
		for(int i=0; i<ar.length; i++){
			temp[i] = ar[i];
		}
		return temp;
	}
	
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		int num = 0;
		int[] ar = new int[0];
		while(true){
			System.out.print("Input a positive integer (Press -1 to terminate) : ");
			num = input.nextInt();
			if(num == -1){
				break;
			}
			ar = extendsAr(ar);
			ar[ar.length-1] = num;
		}
		System.out.print(Arrays.toString(ar));
	}
}
