package finalprojecttester;
import java.util.Date;

public class Report {
	
	private int ReportID;
	private String Type;
	private Date ReportDate;
	
	public Report()
	{
		this.ReportID = 0;
		this.Type = "Unknown";
		this.ReportDate = new Date();
	}
	
	public Report(int aRID, String aT)
	{
		this.setReportID(aRID);
		this.setType(aT);
		this.ReportDate = new Date();
		
	}
	
	public int getReportID()
	{
		return this.ReportID;
	}
	
	public String getType()
	{
		return this.Type;
	}
	
	public Date getReportDate()
	{
		return this.ReportDate;
	}
	
	public void setReportID(int aRID)
	{
		if(aRID > 0)
		{
			this.ReportID = aRID;
		}
		else
		{
			this.ReportID = 0;
		}
		
	}
	
	public void setType(String aT)
	{
		if(aT != null)
		{
			this.Type = aT;
		}
		else
		{
			this.Type = "Unknown";
		}
	}
	
	public String toString()
	{
		return "Report ID: " + this.ReportID + " Report Type: " + this.Type 
				+ " Report Date: " + this.ReportDate;
	}

}
