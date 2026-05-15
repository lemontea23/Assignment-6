import java.util.Scanner;
class  PracticeRing1
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Number Of Processes : ");
		int n = sc.nextInt();
		
		int [] process = new int[n];
		boolean [] active = new boolean [n];
		
		System.out.println("Enter The IDs For The Processes :");
		for(int i = 0 ; i < n ; i++){
			System.out.print("Enter The ID For Process ["+i+"] : ");
			process[i]=sc.nextInt();
			active[i]=true;
		}
		int max = -1;
		int choice =0;
		do{
			for(int i = 0 ; i<n ; i++){
				if(active[i]){
					if(process[i]>max){
						max=i;
					}
				}
			}
			
			System.out.println("Active Processes :");
			for(int i = 0 ; i < n ; i++){
				if(active[i]){
					System.out.println("Process ["+i+"] With ID : "+process[i]);
					
				}
			}
			System.out.println("Coordinator Is Process ["+max+"]");
			
			System.out.print("Enter The Failed Process ID : ");
			int failed =sc.nextInt();
			
			for(int i = 0 ; i < n ; i++){
				if(failed==process[i]){
					active[i]=false;
				}
			}
			
			System.out.print("Enter The Initiator Process ID : ");
			int initiator = sc.nextInt();
			
			int initiatorIndex =-1;
			for(int i = 0 ; i<n;i++){
				if(active[i]){
					if(process[i]==initiator){
						initiatorIndex=i;
					}
				}
			}
			
			
			max=-1;
			System.out.println("Election Message Passing :");
			for(int i = initiatorIndex ; ; i=(i+1)%n){
				if(active[i]){
					System.out.println("Process ["+i+"] Passes The Election Message");
				
					
					if(process[i]>max){
						max=i;
					}
					
				}
				if((i+1)%n == initiatorIndex){
						break;
					}
			}
			
			System.out.println("New Coordinator Is Process ["+max+"]");
			
			System.out.print("Do You Want To Continue ? If YES Enter 1 , If NO Enter 0 : ");
			choice = sc.nextInt();
			
		}while(choice==1);
		
		
		
		
	}
}
