import java.util.*;
class OrderApp{
  public static void main(String[] args) {
	Scanner scn=new Scanner (System.in);	
        System.out.println("Welcome to Order Application!");
	System.out.println("Enter username: ");
	String uname=scn.nextLine();
	System.out.println("Enter password: ");
	String pword=scn.nextLine();

int logStat= verifyAcct(uname,pword);
	if (logStat==0){
		System.out.println("Login is successful!");
		System.out.println("Please select: [1]-Order, [2]-Billing, [3]-Payment");
			int iSel=scn.nextInt();
			if (iSel==1)
				//OrderTake();
			else if(iSel==2)
				//BillPrep();
			else if(iSel==3)
				//PayOrdr();
			else
				System.out.println("Wrong selection, Exit!");}
	else
		System.out.println("Login is unsuccessful!");




    }
}