import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class hrmAdminPage extends BasePage {
    private static final By ADMIN_SPAN = By.xpath("//span[text()='Admin']");
    private static final By PIM_SPAN = By.xpath("//span[text()='PIM']");
    private static final By LEAVE_SPAN = By.xpath("//span[text()='Leave']");
    private static final By USER_INPUT =  By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private static final By USER_ROLE_SELECT = By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]");
    private static final By ADMIN_ROLE_OPTION = By.xpath("//div[@role='option']//span[text()='Admin']");
    private static final By ESS_ROLE_OPTION = By.xpath("//div[@role='option']//span[text()='ESS']");
    private static final By EMPLOYEE_NAME = By.xpath("//input[@placeholder='Type for hints...']");
    private static final By BUTTON_RESET = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--ghost']");
    private static final By SEARCH_BUTTON = By.xpath("//button[@type='submit']");
    private static final By USER_MANAGEMENT = By.xpath("(//span[@class='oxd-topbar-body-nav-tab-item'])[1]");
    private static final By USER_NAME_DATA = By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'][2]");
    private static final By USER_ROLE_DATA = By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'][3]");
    private static final By TRASH_BUTTON = By.xpath("(//i[@class='oxd-icon bi-trash'])[1]");
    private static final By PENCIL_BUTTON = By.xpath("(//i[@class='oxd-icon bi-pencil-fill'])[1]");
    private static final By USER_NAME_BUTTON = By.xpath("(//div[@role='columnheader'])[2]");
    private static final By USER_ROLE_BUTTON = By.xpath("(//div[@role='columnheader'])[3]");
    private static final By TILTLE = By.xpath("//div[@class='oxd-topbar-header-title']");
    private static final By BUTTON_MAIN_MENU = By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']");
    private static final By BUTTON_ICON_ADMIN = By.xpath("(//button[@class='oxd-icon-button'])[2]");
    private static final By BUTTON_ADD = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");

    public hrmAdminPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.driver = driver;
        this.wait = wait;
    }
}
