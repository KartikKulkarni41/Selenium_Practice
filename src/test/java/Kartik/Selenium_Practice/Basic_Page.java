package Kartik.Selenium_Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basic_Page {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		String basewindow = driver.getWindowHandle();
		System.out.println(basewindow);
		driver.manage().window().maximize();
		WebDriver googleTab = driver.switchTo().newWindow(WindowType.TAB);
		googleTab.get("https://www.google.com/");
		WebDriver AmazonTab = driver.switchTo().newWindow(WindowType.TAB);
		AmazonTab.get("https://www.amazon.in/");

		driver.switchTo().window(basewindow);

		Set<String> windows = driver.getWindowHandles();
		Iterator it = windows.iterator();
		while(it.hasNext())
		{
			it.next();
		}

	}
}