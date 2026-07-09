
package estatistica;
import java.util.Random;
import java.util.Scanner;
public class Rebaixamento {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		int TS, nv1 = 0, nv2 = 0, nv3 = 0, nv4 = 0, nv5 = 0, nv6 = 0;
		double prc1, prc2, prc3, prc4, prc5, prc6;
		String time[] = new String[6];
		int nv[] = new int[6];
		
		System.out.println("Digite os 6 times com risco de rebaixamento(Utilize '_' no lugar de espaço):");
		for (int i = 0; i < 6; i ++) {
			time[i] = sc.next();
		}
		System.out.println("Quantas vezes o sorteio será feito?");
		TS = sc.nextInt();
		for (int z = 0; z < TS; z++) {
			int a;
			a = r.nextInt(6);
			
				if (time[a] == time[0]) {
					nv1 ++;
				}
				if (time[a] == time[1]) {
					nv2 ++;
				}
				if (time[a] == time[2]) {
					nv3 ++;
				}
				if (time[a] == time[3]) {
					nv4 ++;
				}
				if (time[a] == time[4]) {
					nv5 ++;
				}
				if (time[a] == time[5]) {
					nv6 ++;
				}

		}
		prc1 = (nv1 * 100) / TS;
		prc2 = (nv2 * 100) / TS;
		prc3 = (nv3 * 100) / TS;
		prc4 = (nv4 * 100) / TS;
		prc5 = (nv5 * 100) / TS;
		prc6 = (nv6 * 100) / TS;
		System.out.println("--------------------Porcentagens----------------");
		System.out.println(time[0] + "-" + prc1 + "%");
		System.out.println(time[1] + "-" + prc2 + "%");
		System.out.println(time[2] + "-" + prc3 + "%");
		System.out.println(time[3] + "-" + prc4 + "%");
		System.out.println(time[4] + "-" + prc5 + "%");
		System.out.println(time[5] + "-" + prc6 + "%");
		System.out.println("------------------------------------------------");
		for (int y = 0; y < 4; y++) {
			
			
		}
		
		
	}

}

//if (nv1 > nv2) {
//	if (nv1 > nv3) {
//		if (nv1 > nv4) {
//			if (nv1 > nv5) {
//				if (nv1 > nv6) {
//				}
//			}
//		}
//		else {
//				if (nv4 > nv5) {
//					if (nv4 > nv6) {
//					}
//				}
//			
//		
//	}
//	}
//	else {
//			if (nv3 > nv4) {
//				if (nv3 > nv5) {
//					if (nv3 > nv6) {
//					}
//				}
//			}
//		
//	}
//}
//else {
//	if (nv2 > nv3) {
//		if (nv2 > nv4) {
//			if (nv2 > nv5) {
//				if (nv2 > nv6) {
//				}
//			}
//		}
//	}
//}


