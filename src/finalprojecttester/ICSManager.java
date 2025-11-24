package finalprojecttester;

public class ICSManager
{
	private Order[] orders;
	private Report[] reports;
	
	public static final int DEF_SIZE = 10;
	
	public enum IceCreamFlavor
	{
		VANILLA, CHOCOLATE, SRTAWBERRY, MINT, ROCKYROAD;
	}
	
	public enum Threshold
	{
		YES, NO;
	}
	
	public enum Position
	{
		CASHIER, DRIVETHRU, MANAGER;
	}
	
	public enum ClockedIn
	{
		YES, NO;
	}
	
	public ICSManager()
	{
		init(DEF_SIZE);		
	}
	
	public ICSManager(int size)
	{
		init(size);		
	}
	
	public void init(int size)
	{
		if(size >= 1)
		{
			orders = new Order[size];
			reports = new Report[size];
		}
		else
		{
			orders = new Order[DEF_SIZE];
			reports = new Report[DEF_SIZE];			
		}
	}
	
	public void addOrder(Order aOrder)
	{
		if (aOrder == null) return;
		if (orders[orders.length - 1] != null) return;
		for (int i = 0; i < orders.length; i++) 
		{
			if (orders[i] == null) 
			{
				orders[i] = aOrder;
				break;
			}
		}	
	}
	
	public void addReport(Report aReport)
	{
		if (aReport == null) return;
		if (reports[reports.length - 1] != null) return;
		for (int i = 0; i < reports.length; i++) 
		{
			if (reports[i] == null) 
			{
				reports[i] = aReport;
				break;
			}
		}	
	}
	
	public void removeOrder(int aOrderID) 
	{
		int removeIndex = -1;
		for (int i = 0; i < orders.length; i++) 
		{
			if (orders[i] != null && orders[i].getOrderID() == aOrderID) 
			{
				removeIndex = i;
				break;
			}
		}
		if (removeIndex == -1) return;
		for (int i = removeIndex; i < orders.length - 1; i++) 
		{
			orders[i] = orders[i + 1];
		}
		orders[orders.length - 1] = null;
	}
	
	public void removeReport(int aReportID) 
	{
		int removeIndex = -1;
		for (int i = 0; i < reports.length; i++) 
		{
			if (reports[i] != null && reports[i].getReportID() == aReportID) 
			{
				removeIndex = i;
				break;
			}
		}
		if (removeIndex == -1) return;
		for (int i = removeIndex; i < reports.length - 1; i++) 
		{
			reports[i] = reports[i + 1];
		}
		reports[reports.length - 1] = null;
	}
	
	
	
	
}
