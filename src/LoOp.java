
public class LoOp {

	public static void main(String[] args) {
	
		int tem;
		int range = 10;
		for(tem = 1; tem <= range; tem++) {
			System.out.println(tem);
			for(int j = range; j >= tem; j--) {
				if(j == tem) {
					System.out.println(j);
				}
				else {
					System.out.println("!");
				}
			}
		}
	}

}
