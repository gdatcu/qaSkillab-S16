package qa16.chapter3.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

// În clasa HomePage
public class HomePage {
    public SelenideElement userProfile = $(".user_details");

    public HomePage checkUserIsLoggedIn() {
        userProfile.shouldBe(visible); // Assert integrat
        return this;
    }
}
