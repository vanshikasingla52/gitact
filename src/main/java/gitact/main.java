package gitact;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
         driver.manage().window().maximize();
         driver.findElement(By.className("login_logo"));
         System.out.println("Test Passed");
        driver.quit();

	}

}
