package h3;

public class H3_main {
	public static void main (String[] args) {
		int max=5;
		int fix=2;
		int wartend=2;
		boolean istVoll;
		
		while (fix != max && wartend !=0) {
			
			fix++;
			wartend--;
			
		}
		
		istVoll= (max==fix);
		
		System.out.println(fix);
		System.out.println(wartend);
		System.out.println(istVoll);
	}

}
