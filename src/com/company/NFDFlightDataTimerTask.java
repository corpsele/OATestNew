package com.company;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;
import java.util.Random;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import java.util.*;

//import com.sun.istack.internal.logging.Logger;

public class NFDFlightDataTimerTask extends TimerTask {

    //private static Logger log = Logger.getLogger(NFDFlightDataTimerTask.class);

    private String url;
    private String htmlDiv1;
    private String ieTaskIndex;
    private String strOld;
    private String strNew;
    private String strNewBook;
    private String strUserName;
    private String strPassword;
    private TimerDoneCallBack tdCallBack;

    public  NFDFlightDataTimerTask(String url){
        this.url = url;
    }

    public NFDFlightDataTimerTask(String url, String htmlDiv1, String ieTaskIndex, TimerDoneCallBack timerDoneCallBack) {
        this.url = url;
        System.out.println("flightdatatimer task htmldiv1 ="+htmlDiv1);
        this.htmlDiv1 = htmlDiv1;
        this.ieTaskIndex = ieTaskIndex;
        this.tdCallBack = timerDoneCallBack;
        readConfig();
    }

    @Override
    public void run() {
        try {
            // 在这里写你要执行的内容
            System.out.println("功能方法写在这里了...");
            new Thread(new Runnable() {
                @Override
                public void run() {
                    goToTimer();
                    
                }
            }).start();
        } catch (Exception e) {
            //log.info("-------------解析信息发生异常--------------");
            System.out.println("-------------解析信息发生异常--------------");
        }
    }

    public void goToTimer(){
                    if(this.url.contains("xdcoa")){
                        newTimeForWork();
                    }else{
                        timeForWork();
                    }
    }

    public void timeForWork() {
        // System.setProperty("webdriver.ie.driver", "src/test/resources/IEDriverServer.exe");
        // WebDriver driver = new InternetExplorerDriver();
        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get(this.url);

        
        //WebElement link1 = driver.findElement(By.id("mini-2$2"));
        //link1.click();
        WebElement link1;

        try {
            Thread.sleep(5000);
            String tmpDiv = "mini-2$2";
            if (this.htmlDiv1 != null || this.htmlDiv1.isEmpty() == false){
                tmpDiv = this.htmlDiv1;
            }
        link1 = driver.findElement(By.id(tmpDiv));
        link1.click();

            Thread.sleep(5000);
                        int ieTaskIndex = 0;
            if (this.ieTaskIndex != null || this.ieTaskIndex.isEmpty() == false){
                ieTaskIndex = Integer.valueOf(this.ieTaskIndex);
            }

            Set<String> handler = driver.getWindowHandles();
            Iterator ite = handler.iterator();
            ArrayList ss = new ArrayList();
            for (String s : handler) {
                System.out.println(s);
                ss.add(s);
            }
            
            System.out.println("ss ="+ss);
            driver.switchTo().window(ss.get(0).toString());
            System.out.println("switch to ="+ss.get(ieTaskIndex).toString());
//
            List<WebElement> link2s = driver.findElements(By.className("mini-outlookbar-groupBody "));
            JavascriptExecutor js = (JavascriptExecutor) driver;
//            for (WebElement we : link2s){
            js.executeScript("arguments[0].setAttribute('style', arguments[1])", link2s.get(1), "width: 178px; display: block; height: 257px;");
System.out.println("link2s = "+link2s+" js executescript = "+ js);
//            }

            Thread.sleep(2000);
            driver.switchTo().window(ss.get(ieTaskIndex).toString());
//
            List<WebElement> link2s1 = driver.findElements(By.className("mini-outlookbar-groupBody "));
//            for (WebElement we : link2s){
            js.executeScript("arguments[0].setAttribute('style', arguments[1])", link2s1.get(1), "width: 178px; display: block; height: 257px;");

//            }

            Thread.sleep(2000);
//
            WebElement link3 = driver.findElement(By.id("DA55224A8CE84C26970A28C6E87E7129"));
            link3.click();

//            Thread.sleep(2000);
////
//            WebElement link4 = driver.findElement(By.id("DA55224A8CE84C26970A28C6E87E7129"));
//            link4.click();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void newTimeForWork() {
        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get(this.url);

        
        //WebElement link1 = driver.findElement(By.id("mini-2$2"));
        //link1.click();
        WebElement link1;

        try {
            Thread.sleep(5000);

            String tmpInput = "el-input__inner";

            List<WebElement> listLink1 = driver.findElements(By.className(tmpInput));

            System.out.println("link1 = " + listLink1);

            for(WebElement we111 : listLink1){
                System.out.println("we111 = " + we111);
            }

            WebElement weUserName = listLink1.get(0);
            weUserName.sendKeys(strUserName);
            // JavascriptExecutor jsUserName = (JavascriptExecutor)driver;
            // jsUserName.executeScript("arguments[0].value = " + "'lihaipeng'" + ";", weUserName);
            WebElement wePassword = listLink1.get(1);
            wePassword.sendKeys(strPassword);
            // JavascriptExecutor jsPassword = (JavascriptExecutor)driver;
            // jsPassword.executeScript("arguments[0].value = " + "'Li1H2P386!'" + ";", wePassword);

            // WebDriverWait wdw = new WebDriverWait(driver, 10);
            // WebElement weRemember = new WebDriverWait(driver, 10).until(ExpectedConditions.visibilityOf(driver.findElement(By.className("el-checkbox__original"))));
            WebElement wdCheck = driver.findElement(By.className("el-checkbox__original"));
            System.out.println("wdCheck = " + wdCheck + " isselected = " + wdCheck.isSelected());
            JavascriptExecutor jsCheck = (JavascriptExecutor)driver;
            jsCheck.executeScript("arguments[0].click();", wdCheck);
            // if(!wdCheck.isSelected()){
                // wdCheck.click();
            // }

            Thread.sleep(2000);

            WebElement weLogin = driver.findElement(By.className("el-button--primary"));
            System.out.println("weLogin = " + weLogin);
            // weLogin.click();
            JavascriptExecutor jsLoginBtn = (JavascriptExecutor)driver;
            jsLoginBtn.executeScript("arguments[0].click();", weLogin);

            Thread.sleep(5000);
            
            // List<WebElement> listMenu = driver.findElements(By.className("el-submenu__title"));

            // System.out.println("listMenu = " + listMenu);

            // WebElement weMenuKao = listMenu.get(1);
            // weMenuKao.click();

            // Thread.sleep(5000);

            // List<WebElement> listItem = driver.findElements(By.className("nest-menu"));

            // System.out.println("listItem = " + listItem);
            // WebElement weItemRecord = listItem.get(0);

            // JavascriptExecutor jsItemRecord = (JavascriptExecutor)driver;
            // jsItemRecord.executeScript("arguments[0].click();", weItemRecord);
            // weItemRecord.click();

            // Date expirationDate = new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000);

            // // Cookie cookie = new Cookie("Admin-Token", "eyJhbGciOiJIUzUxMiJ9.eyJsb2dpbl91c2VyX2tleSI6Ijk3YTY4MDRhLTA2ZmYtNGYyNi05ZDQwLThkNTg3MWQ0YmJjZiJ9.FKbu94fk66xhdsTIshJaG9mH2aZ_-eaRP84K-FZS129rmue-l4BZ25G852t68ttHH4bdzJfCsbX0fIROx_r0aQ");
            // // driver.get(this.url);
            // // driver.manage().addCookie(cookie);
            // Cookie cookie = new Cookie("password", "pMJ6MA+9dfZ+AwnXd5xvlR+c4hMzR/oeSRZsug6QHSJzY8BuYQxWOlWdmJF5EDvQ90wOJKZ7Ftu/ET/Ied7qTg==");
            // // driver.get(this.url);
            // driver.manage().addCookie(cookie);
            // cookie = new Cookie("username", "lihaipeng");
            // // driver.get(this.url);
            // driver.manage().addCookie(cookie);
            // cookie = new Cookie("rememberMe", "true");
            // // driver.get(this.url);
            // driver.manage().addCookie(cookie);

            driver.get(this.strNewBook);

            // Thread.sleep(2000);

            driver.navigate().refresh();

            this.tdCallBack.timerDoneCallBack();


        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void readConfig(){
        try{
            FileReader fileReader = new FileReader("src/test/resources/config.json");
            JsonReader jsonReader = Json.createReader(fileReader);
            JsonObject jsonObject = jsonReader.readObject();
            String strOld = jsonObject.getString("old");
            String strNew = jsonObject.getString("new");
            String strNewBook = jsonObject.getString("newbook");
            this.strOld = strOld;
            this.strNew = strNew;
            this.strNewBook = strNewBook;
            this.strUserName = jsonObject.getString("userName");
            this.strPassword = jsonObject.getString("password");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}