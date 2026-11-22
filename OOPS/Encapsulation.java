package encapsulation;
public class order {
	private int orderid;
	private String customerName;
	private int totalAmount;
	private String orderStatus;
	
	public void setorderid(int orderid) {
		this.orderid = orderid;
	}
	public int getorderid() {
		return orderid;
	}
	public void setcustomerName(String customerName) {
		this.customerName=customerName;
	}
	public String getcustomerName() {
		return customerName;
	}
	public void settotalAmount(int totalAmount) {
		if(totalAmount>0) {
			this.totalAmount=totalAmount;
		}else {
			System.out.println("Total Amount cannot be negative");
		}
	}
	public int gettotalAmount() {
		return totalAmount;
	}
	public void setorderStatus(String orderStatus) {
		if( orderStatus=="Pending"   || 
			orderStatus=="Preparing" || 
			orderStatus=="Delivered" || 
			orderStatus=="Cancelled") {
			this.orderStatus=orderStatus;
		}
	}
	public String getorderStatus() {
		return orderStatus;
	}
	public static void main(String[] args) {
		order o = new order();
		
		o.setorderid(39);
		o.setcustomerName("davi");
		o.settotalAmount(2000);
		o.setorderStatus("Delivered");
		
		System.out.println("OderId : "+o.getorderid());
		System.out.println("Customer Name : "+o.getcustomerName());
		System.out.println("Total Amount : "+o.gettotalAmount());
		System.out.println("Order Status : "+o.getorderStatus());
	}
}
