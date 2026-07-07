import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class airbnbHomePage extends BasePage {
    private static final By CYBER_HEADER = By.xpath("//span[@class='self-center text-2xl font-semi font-bold whitespace-nowrap  text-[#FE6B6E] duration-500 hover:text-rose-600']");
    private static final By HOME_BUTTON = By.xpath("//a[@class='text-[#FE6B6E] smm:px-3 smm:py-2 smm:block ']");
    private static final By ABOUT_BUTTON = By.xpath("//a[@class='block py-2 px-3  rounded hover:bg-gray-100 hover:text-main md:hover:bg-transparent  md:p-0 duration-300 active']");
    private static final By LOGIN_BUTTON = By.xpath("//button[@class=' text-sm bg-main  rounded-full md:me-0 focus:ring-4 focus:ring-gray-300 font-bold duration-300 hover:scale-105 hover:bg-white hover:text-white']");
    private static final By DIADIEM = By.xpath("//div[@class='col-span-3  flex-1 px-6 py-3 flex flex-col justify-center items-center cursor-pointer ']");
    private static final By DAY_TIME = By.xpath("//div[@class='col-span-4 flex-1 smm:h-16 p-3 flex flex-col justify-center items-center cursor-pointer relative']");
    private static final By THEM_KHACH = By.xpath("//div[@class='col-span-3 flex-1 p-3 flex justify-center items-center cursor-pointer relative gap-3']");
    private static final By BUTTON_CONG = By.xpath("//button[@class='font-bold w-6 h-6 text-white bg-[#FF5A5F] hover:bg-[#9e3e4e] rounded-full duration-300 flex items-center justify-center']");
    private static final By BUTTON_TRU = By.xpath("//button[@class='font-bold w-6 h-6 text-white bg-[#FF5A5F] hover:bg-[#9e3e4e] rounded-full duration-300 flex items-center justify-center cursor-not-allowed opacity-50']");
    private static final By KHUNG_HOCHIMINH = By.xpath("//div[@class='ant-card ant-card-bordered ant-card-hoverable w-full flex items-center cursor-pointer hover:bg-gray-100 hover:scale-105 transition duration-300 ease-in-out css-zl9ks2']");
    private static final By CHU_CANTHO = By.xpath("(//h2[@class='font-bold'])[2]");
    private static final By BUTTON_LOAI_NOI_O = By.xpath("//button[contains(text(), 'Loại nơi ở')]");
    private static final By BUTTON_GIA = By.xpath("//button[contains(text(), 'Giá')]");
    private static final By GIO_LSI_XE = By.xpath("//h2[text()='Nha Trang']/following-sibling::p[contains(@class, 'text-sm')]");

    public airbnbHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.driver = driver;
        this.wait = wait;
    }

}
