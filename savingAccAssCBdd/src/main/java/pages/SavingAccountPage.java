package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ElementUtil;
public class SavingAccountPage {

    private WebDriver driver;
    private ElementUtil elementUtil;
   public SavingAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        elementUtil = new ElementUtil(driver);
    }

    @FindBy(id = "fullname")
    private WebElement fullName;

   @FindBy(id = "fathername")
   private WebElement fatherName;

    @FindBy(id = "occupation")
    private WebElement occupation;

    @FindBy(id = "companyname")
    private WebElement companyName;

    @FindBy(id = "dob")
    private WebElement dob;

    @FindBy(id = "email")
    private WebElement email;

    @FindBy(id = "phone")
    private WebElement phone;

    @FindBy(id = "address")
    private WebElement address;

    @FindBy(id = "idProof")
    private WebElement idProof;

    @FindBy(id = "accountType")
    private WebElement accountType;

    @FindBy(id = "initialDeposit")
    private WebElement initialDeposit;

    @FindBy(xpath = "//button[text()='Submit Application']")
    private WebElement submitButton;

     //Enter methods
    public void enterName(String name) { elementUtil.type(fullName, name); }
    public void enterFatherName(String name) { elementUtil.type(fatherName, name); }
    public void enterOccupation(String value) { elementUtil.type(occupation, value); }
    public void enterCompanyName(String value) { elementUtil.type(companyName, value); }
    public void enterDob(String value) { elementUtil.type(dob, value); }
    public void enterEmail(String value) { elementUtil.type(email, value); }
    public void enterPhone(String value) { elementUtil.type(phone, value); }
    public void enterAddress(String value) { elementUtil.type(address, value); }
    public void enterIdProof(String value) { elementUtil.type(idProof, value); }
    public void selectAccountType(String value) { elementUtil.selectByVisibleText(accountType, value); }
    public void enterInitialDeposit(String value) { elementUtil.type(initialDeposit, value); }
    public void submitForm() { elementUtil.click(submitButton); }
}
