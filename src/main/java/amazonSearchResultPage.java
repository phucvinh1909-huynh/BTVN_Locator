import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class amazonSearchResultPage extends BasePage{
    private static final By HINH_GIAY = By.xpath("(//div[@class='a-section aok-relative s-image-square-aspect'])[2]");
    private static final By GIA_GOC = By.xpath("//div[@class='a-section aok-inline-block']");
    private static final By GIA_GIAM = By.xpath("//span[@class='a-price-whole']");
    private static final By INPUT_SEARCH = By.xpath("//input[@type='text']");
    private static final By BUTTON_SHOPPING_CART = By.xpath("//a[@id='nav-cart']");
    private static final By BUTTON_MEN_SHOE_SIZE = By.xpath("//button[@class='a-button-text a-text-center'][@value='6'][@id='a-autoid-53-announce']");
    private static final By NAME_PRODUCT = By.xpath("//h2[@class='a-size-base-plus a-spacing-none a-color-base a-text-normal']");
    private static final By DAY_DELIVERY = By.xpath("//span[@id='WVCRIAFWG']");
    private static final By NAME_BRAND = By.xpath("//span[@class='a-size-base-plus a-color-base']");
    private static final By CHECK_BOX_MEN = By.xpath("(//input[@type='checkbox'])[1]");
    private static final By RESULT = By.xpath("//span[contains(text(), '1-48 of over')]");


    public amazonSearchResultPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.driver = driver;
        this.wait = wait;
    }
}
