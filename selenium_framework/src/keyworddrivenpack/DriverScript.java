package keyworddrivenpack;

import java.io.IOException;

public class DriverScript {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		String sPath="C:\\testfolder_seleniumtest\\keywd.xlsx";
		ReadExcelData.setExcelFile(sPath,"Testexcel");
		for(int iRow=1;iRow<=7;iRow++)
		{
			String sActions=ReadExcelData.getCellData(iRow,1);
			if(sActions.equals("openbrowser"))
			{
				Methods.openbrowser();
			}
			else if(sActions.equals("navigate"))
			{
				Methods.navigate();
			}
			else if(sActions.equals("input_username"))
			{
				Methods.input_username();
			}
			else if(sActions.equals("input_Password"))
			{
				Methods.input_Password();
			}
			
			else if(sActions.equals("click_login"))
			{
				Methods.click_login();
			
			}
			else if(sActions.equals("verify_login"))
			{
				Methods.verify_login();
			
			}
			
			else if(sActions.equals("closebrowser"))
			{
				Methods.closebrowser();
			
			}
		}}

	}


