package finalprojecttester;

public class IceCreamShop {
	
	private String Name;
	
	public IceCreamShop()
	{
		this.Name = "Unknown";
	}
	
	public IceCreamShop(String aN)
	{
		
	}
	
	public String getName()
	{
		return this.Name;
	}
	
	public void setName(String aN)
	{
		if(aN != null)
		{
			this.Name = aN;
		}
		else
		{
			this.Name = "Unknown";
		}
	}
	
	public String toString()
	{
		return "Name of Shop: " + this.Name;
	}

}
