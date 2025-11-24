package finalprojecttester;

public class Inventory {
	
	private int ItemID;
	private int Quantity;
	private int Threshold;
	
	public Inventory()
	{
		this.ItemID = 0;
		this.Quantity = 0;
		this.Threshold = 0;
	}
	
	public Inventory(int aI, int aQ, int aT)
	{
		this.setItemID(aI);
		this.setQuantity(aQ);
		this.setThreshold(aT);
		
	}
	
	public int getItemID()
	{
		return this.ItemID;
	}
	
	public int getQuantity()
	{
		return this.Quantity;
	}
	
	public int getThreshold()
	{
		return this.Threshold;
	}
	
	public void setItemID(int aI)
	{
		if(aI > 0)
		{
			this.ItemID = aI;
		}
		else
		{
			this.ItemID = 0;
		}
	}
	
	public void setQuantity(int aQ)
	{
		if(aQ > 0)
		{
			this.Quantity = aQ;
		}
		else
		{
			this.Quantity = 0;
		}
	}
	
	public void setThreshold(int aT)
	{
		if(aT > 0)
		{
			this.Threshold = aT;
		}
		else
		{
			this.Threshold = 0;
		}
	}
	
	public String toString()
	{
		return "Item ID: " + this.ItemID + " Quantity: " + this.Quantity + " Threshold: " + this.Threshold;
	}

}
