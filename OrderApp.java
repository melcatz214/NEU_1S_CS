import java.util.*;
class OrderApp{
  public static void main(String[] args) {
	Scanner scn=new Scanner (System.in);	
        System.out.println("Welcome to Order Application!");
	System.out.println("Enter username: ");
	String uname=scn.nextLine();
	System.out.println("Enter password: ");
	String pword=scn.nextLine();
Login_OrderApp vAcct=new Login_OrderApp();

int logStat= vAcct.verifyAcct(uname,pword);
//System.out.println(logStat);
	if (logStat==1){
		System.out.println("Login is successful!");
		System.out.println("Please select: [1]-Order, [2]-Billing, [3]-Payment");
			int iSel=scn.nextInt();
			if (iSel==1)
				//OrderTake();
				System.out.println("1");
			else if(iSel==2)
				//BillPrep();
				System.out.println("2");
			else if(iSel==3)
				//PayOrdr();
				System.out.println("3");
			else
				System.out.println("Wrong selection, Exit!");
			}
	else {
		System.out.println("Login is unsuccessful!");
			}




    }
}