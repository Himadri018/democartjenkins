package cleartrippom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemocartProductadd {
	WebDriver d;
	WebDriverWait wait;
	
	public DemocartProductadd(WebDriver d) {
		this.d = d;
		wait=new WebDriverWait(d,Duration.ofSeconds(10));
		PageFactory.initElements(d, this);
	}
	
	@FindBy(id="small-searchterms") WebElement searchBar;
	
	@FindBy(xpath="//input[@class='button-1 search-box-button']") WebElement searchBtn;
	
	@FindBy(xpath="//div[@class='product-item']") List<WebElement> productTitle;
	
	@FindBy(xpath="(//input[@value='Add to cart'])[1]") WebElement addtocartBtn;
	
	@FindBy(xpath="//div[contains(@class,'alert-success')]") WebElement succMsg;
	
	public void gtSearch(String s) {
		searchBar.sendKeys(s);
	}
	
	public void btnSearch() {
		searchBtn.click();
	}
	
	public void searchVeri(String s) {
		for (WebElement p : productTitle) {
            String productName = p.getText().toLowerCase();
            if (productName.contains(s.toLowerCase())) {
                System.out.println("Searched Product: "+p.getText());
            }
		}
	}
	
	public void atcBtn() {
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
	    WebElement addBtn = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value='Add to cart'])[1]"))
	    );
	    addBtn.click();
	    WebElement successMsg = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(By.id("bar-notification"))
	    );

	    System.out.println("Notification displayed: " + successMsg.getText());
	}
	
	public String successMsg() {
		WebElement msg = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("bar-notification"))
		    );
		    return msg.getText().trim();
	}
}
