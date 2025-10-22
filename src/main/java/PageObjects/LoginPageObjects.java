package PageObjects;

import Utility.CommonFunctions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObjects {

    WebDriver driver;

    public LoginPageObjects(WebDriver driver){
        this.driver =driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath ="//*[@name='username']")
    private WebElement userNameInput;

    @FindBy(xpath = "//*[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath="//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[text()='Invalid credentials']")
    private WebElement errorMessage;


    public void login(String userName, String password){
        CommonFunctions.explictWaitVisibilityOf(driver,userNameInput);
        userNameInput.sendKeys(userName);
        passwordInput.sendKeys(password);
        loginButton.click();
    }

    public String loginErrorMessage(){
        CommonFunctions.explictWaitVisibilityOf(driver,errorMessage);
        return errorMessage.getText();
    }


}
