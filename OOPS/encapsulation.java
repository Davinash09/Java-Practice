package encapsulation;
public class Recharge {
	//private variables
	private String mobilenumber;
	private String operatorname;
	private double rechargeamount;
	//setter for mobilenumber
	public void setmobilenumber(String mobilenumber) {
		if(mobilenumber.length()==10) {
			this.mobilenumber=mobilenumber;
		}else {
			System.out.println("Invalid MobileNumber");
		}
	}
	//getter for mobilenumber
	public String getmobilenumber() {
		return mobilenumber;
	}
	//setter for operatorname
	public void setoperatorname(String operatorname) {
		this.operatorname=operatorname;
	}
	//getter for operatorname
	public String getoperatorname() {
		return operatorname;
	}
	//setter for rechargeamount
	public void setrechargeamount(double rechargeamount) {
		if(rechargeamount>=10) {
			this.rechargeamount=rechargeamount;
		}else {
			System.out.println("Recharge amount not valid min 10!!");
		}
	}
	//getter for rechargeamount
	public double getrechargeamount() {
		return rechargeamount;
	}
	public static void main(String[] args) {
		Recharge r1 = new Recharge();
		
		r1.setmobilenumber("9000783780");
		r1.setoperatorname("davi");
		r1.setrechargeamount(500);
		
		System.out.println("Mobile:"+r1.getmobilenumber());
		System.out.println("Operatorname:"+r1.getoperatorname());
		System.out.println("RechargeAmnt:"+r1.getrechargeamount());
	}
}
