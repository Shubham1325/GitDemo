package pageobjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import abstractcomponents.AbstractComponents;
public class WelcomePage extends AbstractComponents {
    // Books
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Books']")
    WebElement books;

    // Computers
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Computers']")
    WebElement computers;

    // Electronics
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Electronics']")
    WebElement electronics;

    // Apparel & Shoes
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Apparel & Shoes']")
    WebElement apparelAndShoes;

    // Digital Downloads
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Digital downloads']")
    WebElement digitalDownloads;

    // Jewelry
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Jewelry']")
    WebElement jewelry;

    // Gift Cards
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Gift Cards']")
    WebElement giftCards;

    // Constructor
    public WelcomePage(WebDriver driver) {
    	super(driver);
        PageFactory.initElements(driver, this);
    }

    // Page actions
    public void clickBooks() {
        waitForElementToBeClickable(books).click();
    }

    public void clickComputers() {
        waitForElementToBeClickable(computers).click();
    }

    public void clickElectronics() {
        waitForElementToBeClickable(electronics).click();
    }

    public void clickApparelAndShoes() {
        waitForElementToBeClickable(apparelAndShoes).click();
    }

    public void clickDigitalDownloads() {
        waitForElementToBeClickable(digitalDownloads).click();
    }

    public void clickJewelry() {
        waitForElementToBeClickable(jewelry).click();
    }

    public void clickGiftCards() {
        waitForElementToBeClickable(giftCards).click();
    }
    
    public void selectProduct(String productName)
    {
		if (productName.equalsIgnoreCase("Books")) {
			clickBooks();
		} else if (productName.equalsIgnoreCase("Computers")) {
			clickComputers();
		} else if (productName.equalsIgnoreCase("Electronics")) {
			clickElectronics();
		} else if (productName.equalsIgnoreCase("Apparel & Shoes")) {
			clickApparelAndShoes();
		} else if (productName.equalsIgnoreCase("Digital downloads")) {
			clickDigitalDownloads();
		} else if (productName.equalsIgnoreCase("Jewelry")) {
			clickJewelry();
		} else if (productName.equalsIgnoreCase("Gift Cards")) {
			clickGiftCards();
		}
    }
}
