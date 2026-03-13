import java.util.HashMap;
import java.util.Scanner;
class checks{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		HashMap <String, Integer> hm = new HashMap <String, Integer> ();
		int i=0, a =0;
		
			
			String name = sc.nextLine();
			String newname [] = name.split("[ ]");
			
			for(i=0;i<newname.length;i++){
				if(newname[i].equals("stop"))break;
				if(hm.containsKey(newname [i])){
					hm.put(newname[i], hm.get(newname [i]) + 1);
				}else{
					hm.put(newname [i],1);
				}
			}
			//sc.next();
		//keyset 
		System.out.println("animal "+hm.size());
		for(String key : hm.keySet()){
			System.out.println(key + " " + hm.get(key)+" ");
		}
	}
}
