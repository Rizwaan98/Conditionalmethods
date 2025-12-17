package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class conditionalmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  WebDriver driver = new ChromeDriver();
		  
		  // Maximize the browser window
	        driver.manage().window().maximize();
		  
	        driver.get("https://www.amazon.in/");
	        //1.isDisplayed() Purpose: Checks if an element is visible on the page.
	       boolean log=driver.findElement(By.xpath("//a[@id='nav-logo-sprites']")).isDisplayed();
	       System.out.println("Log is displayed: "+log);
	       //2.isEnabled() Purpose: Checks if an element is enabled (can be clicked or typed into).
	      boolean search=driver.findElement(By.id("twotabsearchtextbox")).isEnabled();
	      System.out.println("search is enabled: "+ search);
	   // 3.isSelected() Purpose: Checks if a checkbox, radio button, or option is selected
	      boolean allElement = driver.findElement(By.xpath("/html/body")).isDisplayed();
	      System.out.println("All element is displayed: " + allElement);
	      driver.quit();
	}
	

}
