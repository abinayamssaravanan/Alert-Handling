package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //  FIXED (stable locator)
    @FindBy(name = "proceed")
    private WebElement signInBtn;

    @FindBy(linkText = "Forgot Password?")
    private WebElement forgotPwd;

    @FindBy(name = "next")
    private WebElement nextBtn;

    @FindBy(linkText = "Privacy Policy")
    private WebElement privacyPolicy;

    public WebElement getSignInBtn() {
        return signInBtn;
    }

    public void clickSignIn() {
        signInBtn.click();
    }

    public void clickForgotPassword() {
        forgotPwd.click();
    }

    public void clickNext() {
        nextBtn.click();
    }

    public WebElement getPrivacyPolicyElement() {
        return privacyPolicy;
    }
}
