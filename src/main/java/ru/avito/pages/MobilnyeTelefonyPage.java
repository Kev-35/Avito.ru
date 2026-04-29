package ru.avito.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class MobilnyeTelefonyPage {
    private final SelenideElement mobilePhonesSection = $("div[data-marker='breadcrumbs']");

    public MobilnyeTelefonyPage mobilePhonesSectionVisible(String value) {
        mobilePhonesSection.shouldHave(text(value));
        return this;
    }
}
