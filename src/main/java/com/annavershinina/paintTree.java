package com.annavershinina;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class paintTree {

    static void main() throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.get("https://jspaint.app/#local:a6db047b8acf78");

        WebElement canvas = driver.findElement(By.cssSelector(".main-canvas"));
        WebElement tools = driver.findElement(By.cssSelector(".tools"));
        WebElement painter = tools.findElement(By.cssSelector("[title='Заливка']"));
        WebElement spray = driver.findElement(By.cssSelector("[title='Распылитель']"));
      //  WebElement brush = tools.findElement(By.cssSelector("[title='Кисть']"));

        WebElement backgroundcolor = driver.findElement(By.cssSelector("[data-color ='hsla(200deg, 100%, 25%, 100)']"));
        WebElement treecolor = driver.findElement(By.cssSelector("[data-color = '#04ce1f"));
        WebElement spraycolor = driver.findElement(By.cssSelector("[data-color ='hsla(200deg, 100%, 100%, 100)']"));

        new Actions(driver)
                .clickAndHold(canvas)
                .moveByOffset(30, 30)
                .moveByOffset(-30, 0)
                .moveByOffset(80, 50)
                .moveByOffset(-80, 0)
                .moveByOffset(110, 50)
                .moveByOffset(-90, 0)
                .moveByOffset(0, 30)
                .moveByOffset(-40, 0)
                .moveByOffset(0, -30)

                .moveByOffset(-90, 0)
                .moveByOffset(108, -50)
                .moveByOffset(-80, 0)
                .moveByOffset(78, -50)
                .moveByOffset(-30, 0)
                .moveByOffset(33, -30)
                .release()

                .click(painter)
                .click(backgroundcolor)
                .moveToElement(canvas, -50,0)
                .click()

                .click(painter)
                .click(treecolor)
                .moveToElement(canvas, 0, 10).click()

                .click(spray)
                .click(spraycolor)
                .clickAndHold(canvas)
                .moveByOffset(-10,-30)
                .moveByOffset(20,-50)
                .moveByOffset(50,-10)
                .moveByOffset(-20,-40)
                .moveByOffset(-22,-42)
                .moveByOffset(30,50)
                .moveByOffset(-40,60)
                .moveByOffset(-70,30)
                .moveByOffset(-29,-40)
                .moveByOffset(-60,10)
                .pause(2000L)
                .perform();
        Screenshot.takeScreenshot();
        driver.quit();
    }
}
