package com.getir.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BasketPage extends BasePage{

    @FindBy(xpath = "//*[@text='Basket']")
    public WebElement basketPageTitle;

    @FindBy(id="com.getir.casestudy.dev:id/tvTitle")
    public WebElement emptyBasketMessage;

    @FindBy(id="com.getir.casestudy.dev:id/ga_toolbar_leftIconImageView")
    public WebElement backArrow;

    @FindBy(id="com.getir.casestudy.dev:id/tvTotalTitle")
    public WebElement totalAmount;



}
