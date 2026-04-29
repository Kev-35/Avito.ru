package ru.avito;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    @BeforeAll
    static void setupEnvironment() {
        Configuration.baseUrl = "https://www.avito.ru/";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
        Configuration.headless = true;
        Configuration.holdBrowserOpen = true;
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
