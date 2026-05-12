package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	
		//From today's date to 30 days
		public String togetReqDate(int days)
		{
			
			Date date=new Date();
			SimpleDateFormat sim=new SimpleDateFormat("MM/dd/yyyy");
			sim.format(date);
			Calendar cal = sim.getCalendar();
			cal.add(Calendar.DAY_OF_MONTH,days);
			String datereq = sim.format(cal.getTime());
			return datereq;
		}
		
		//Random number generate from 0 to 999
		public int getRandomNumber()
		{
			Random ran=new Random();
			int rand = ran.nextInt(1000);
			return rand;
		}
		
		//to get the current date
		public String getCurrentDate()
		{
			Date date=new Date();
			SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
			String currentDate = sim.format(date);
			return currentDate;
			
		}

	}


