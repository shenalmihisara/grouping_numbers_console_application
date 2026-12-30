import java.util.*;
class numberGrouping{
	
	public static int checkDigitsLength(int num){
		int count = 0;
		while(num != 0){
			num = num/10;
			count++;
		}
		return count;
	}
	
	public static boolean DigitLengthIsEqual(int length, int[][] ar){
		for(int i=0; i<ar.length; i++){
				if(length == checkDigitsLength(ar[i][0])){
					return true;
				}
		}
		return false;
	}
	
	public static int find(int num, int[][] ar){
		int digitsLength = checkDigitsLength(num);
		
		for(int i=0; i<ar.length; i++){
			int arDigitsLength = checkDigitsLength(ar[i][0]);
			
			if(digitsLength == arDigitsLength){
				return i;
			}
		}
		return -1;
	}
	
	public static int[][] extendsRefArray(int[][] ar){
		int[][] temp = new int[ar.length+1][];
		
		for(int i=0; i<ar.length; i++){
			temp[i] = ar[i];
		}
		return temp;
	}
	
	public static int[] extendsValuArray(int[] ar){
		int[] temp = new int[ar.length+1];
		for(int i=0; i<ar.length; i++){
			temp[i] = ar[i];
		}
		return temp;
	}
	
	public static boolean IsDuplicate(int num, int[][] ar){
		for(int i=0; i<ar.length; i++){
			for(int j=0; j<ar[i].length; j++){
				if(ar[i][j] == num){
					return true;
				}
			}
		}
		return false;
	}
	
	public static boolean IsValid(int num){
		if(num <= 0){
			return true;
		}
		return false;
	}
	
	public static void PrintsortedArray(int[][] ar, int[] nameAr){
		
		for(int j=0; j<nameAr.length-1; j++){
			for(int i=0; i<nameAr.length-1; i++){
				if(nameAr[i]>nameAr[i+1]){
					int temp = nameAr[i];
					nameAr[i] = nameAr[i+1];
					nameAr[i+1] = temp;
				}
			}
		}
		
		for(int j=0; j<ar.length-1; j++){
			for(int i=0; i<ar.length-1; i++){
				if(ar[i][0]>ar[i+1][0]){
					int[] temp = ar[i];
					ar[i] = ar[i+1];
					ar[i+1] = temp;
				}
			}
		}
		
		for(int i=0; i<ar.length; i++){
			for(int j=0; j<ar[i].length-1; j++){
				if(ar[i][j]>ar[i][j+1]){
					int temp = ar[i][j];
					ar[i][j] = ar[i][j+1];
					ar[i][j+1] = temp;
				}
			}
		}
		
		System.out.println();
		System.out.println("--------------------------------------------------------------------------------");
		System.out.println("                              Print Sorted Results                              ");
		System.out.println("--------------------------------------------------------------------------------");
		for(int i=0; i<ar.length; i++){
			System.out.print(nameAr[i] + " digits          ");
			for(int j=0; j<ar[i].length; j++){
				System.out.print(ar[i][j] + "\t");
			}
			System.out.println();
		}
	}
	
	public static void printInsertionOrderArray(int[][] ar){
		System.out.println("--------------------------------------------------------------------------------");
		System.out.println("                        Print Results (Insertion Order)"                         );
		System.out.println("--------------------------------------------------------------------------------");
		int[] name = new int[ar.length];
		for(int i=0; i<ar.length; i++){
			int length = checkDigitsLength(ar[i][0]);
			name[i] = length;
			System.out.print(name[i] + " digits          ");
			for(int j=0; j<ar[i].length; j++){
				System.out.print(ar[i][j] + "\t");
			}
			System.out.println();
		}
		
		PrintsortedArray(ar, name);
	}
	
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		int num = 0;
		int[][] ar = new int[0][];
		
		while(true){
			System.out.print("Input a positive integer (Press -1 to terminate) : ");
			num = input.nextInt();
			if(num == -1){
				break;
			}
			if(IsValid(num)){
				System.out.println("Invalid input, try again...");
			}else{
				if(IsDuplicate(num, ar)){
					System.out.println( num + " is duplicate, try again...");
				}else{
					int findIndex = find(num, ar);
			
					if(findIndex == -1){
						ar = extendsRefArray(ar);
						ar[ar.length-1] = new int[]{num};
					}else{
						ar[findIndex] = extendsValuArray(ar[findIndex]);
						ar[findIndex][ar[findIndex].length-1] = num;
					}
				}
			}
		}
		
		printInsertionOrderArray(ar);
	}
}
