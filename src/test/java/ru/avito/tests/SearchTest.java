package ru.avito.tests;

import org.junit.jupiter.api.Test;
import ru.avito.BaseTest;
import ru.avito.pages.MainPage;
import ru.avito.pages.MobilnyeTelefonyPage;

import static com.codeborne.selenide.Configuration.baseUrl;
import static ru.avito.enums.Phones.IPHONE_11;

public class SearchTest extends BaseTest {
    MainPage dataMainPage = new MainPage();
    MobilnyeTelefonyPage dataMobilnyeTelefonyPage = new MobilnyeTelefonyPage();

    @Test
    public void searchMainPageTest() {
        dataMainPage
                .openMainPage(baseUrl)
                .setTextInFieldSearch(IPHONE_11.getPhone());
        dataMobilnyeTelefonyPage
                .mobilePhonesSectionVisible("Мобильные телефоны");

    }
}
