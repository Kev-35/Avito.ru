package ru.avito.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {
    private final SelenideElement fieldSearchInput = $("[data-marker='search-form/suggest/input']");

    public MainPage openMainPage (String baseUrl){
        open(baseUrl);
        return this;
    }

    public void setTextInFieldSearch(String value) {
        fieldSearchInput.setValue(value).pressEnter();
    }
}
