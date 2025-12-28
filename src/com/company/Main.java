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

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.List;
import java.util.*;
import java.util.Random;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonReader;

public class Main extends JFrame implements ActionListener {

    private static final long serialVersionUID = -7078030311369039390L;
    private JMenu menu;
    private JMenuBar jmenuBar;
    private String[] jmItemName = {"置于托盘", "系统退出"};
    private String url;
    private String htmlDiv1;
    private String ieTaskIndex;
    private List list;
    private int selectedUrlIndex;
    private String strOld;
    private String strNew;
    private String strNewBook;
    private String strUserName;
    private String strPassword;
    private JTextArea taAMMin;
    private JTextArea taPMMin;
    private JTextArea taAMHour;
    private JTextArea taPMHour;
    private JTextArea taHtmlDiv;
    private TimerDoneCallBack timerDoneCallBack;
    public Main() {
        super("OA打卡");
        readConfig();
        init();
        this.setSize(720, 600);
        this.setJMenuBar(jmenuBar);
        this.setLocationRelativeTo(null);
        systemTray();    //系统托盘
        setRandomMin();
        TimerManager tm1 = new TimerManager(Integer.valueOf(taAMHour.getText()), Integer.valueOf(taAMMin.getText()), "http://10.99.209.28:18888/xdcoa/#/login?redirect=%2Fhome", taHtmlDiv.getText(), "", null);
        list.add(tm1);
        TimerManager tm2 = new TimerManager(Integer.valueOf(taPMHour.getText()), Integer.valueOf(taPMMin.getText()), "http://10.99.209.28:18888/xdcoa/#/login?redirect=%2Fhome", taHtmlDiv.getText(), "", null);
        list.add(tm2);

    }

    public static void main(String[] args) {
        // write your code here

        new Main().setVisible(true);
    }

    /**
     * 初始化界面
     */
    public void init() {
        list = new ArrayList();
        menu = new JMenu("系统窗体");
        for (int i = 0; i < jmItemName.length; i++) {
            JMenuItem menuItem = new JMenuItem(jmItemName[i]);
            menuItem.addActionListener(this);
            menu.add(menuItem);
        }
        this.jmenuBar = new JMenuBar();
        this.jmenuBar.add(menu);
        this.setLayout(null);

        JTextArea lblFirst = new JTextArea();
        lblFirst.setLocale(new Locale("zh-CN, UTF-8"));
        lblFirst.setForeground(Color.red);
        lblFirst.setLineWrap(true);
        lblFirst.setEditable(false);
        lblFirst.setText("第一步：请在IE浏览器里打开OA首页，登录自己账户并收藏，在收藏夹打开保存的OA地址，\n 将其复制到下方的URL中，只需首次使用，以后则不需要");
        lblFirst.setBounds(10, 10, 700, 50);
        this.add(lblFirst);

        JTextArea textArea = new JTextArea();
        textArea.setText("请粘贴URL地址");
        textArea.setLineWrap(true);
        textArea.setEditable(true);
        textArea.setBounds(10, 70, 400, 50);
        this.add(textArea);
        textArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                textArea.setText("");
            }
        });
        textArea.setText("http://10.99.209.28:18886/dcoa/doNdcDesLogin.jsp?permission=hr&username=26DCA80C7BFE8DD1E600CAF3E8D7BBDE2809174835AF771F&password=F2E87B9AF0739420F40B9B1B34E46D74");

// {"http://10.99.209.28:18886/dcoa/doNdcDesLogin.jsp?permission=hr&username=26DCA80C7BFE8DD1E600CAF3E8D7BBDE2809174835AF771F&password=F2E87B9AF0739420F40B9B1B34E46D74",
//         "http://10.99.209.28:18888/xdcoa/#/login?redirect=%2Fhome"};
        ArrayList<String> urls = new ArrayList<>();
        if(!this.strOld.isEmpty()){
            urls.add(this.strOld);
        }
        if(!this.strNew.isEmpty()){
            urls.add(this.strNew);
        }
        String[] strUrls = urls.toArray(new String[urls.size()]);
        if(strUrls.length < 1) {
           strUrls = new String[]{"http://10.99.209.28:18886/dcoa/doNdcDesLogin.jsp?permission=hr&username=26DCA80C7BFE8DD1E600CAF3E8D7BBDE2809174835AF771F&password=F2E87B9AF0739420F40B9B1B34E46D74", "http://10.99.209.28:18888/xdcoa/#/login?redirect=%2Fhome"};
        }
        JComboBox<String> cbUrl = new JComboBox<>(strUrls);
        cbUrl.setBounds(410, 70 , 200, 50);
        cbUrl.setEditable(false);
        this.add(cbUrl);
        cbUrl.addActionListener(e -> {
            selectedUrlIndex = cbUrl.getSelectedIndex();
            System.out.println("combobox selected index = " + selectedUrlIndex);
            String strUrl = (String)cbUrl.getSelectedItem();
            System.out.println("combobox selected url = " + strUrl);
            // this.url = strUrl;
            textArea.setText(strUrl);
        });

        JTextArea taSecond = new JTextArea();
        taSecond.setText("第二步：下方输入上午/下午自动打卡时间，时间格式24小时制");
        taSecond.setEditable(false);
        taSecond.setLineWrap(true);
        taSecond.setForeground(Color.red);
        taSecond.setBounds(10, 130, 400, 30);
        this.add(taSecond);

        JCheckBox cbRandomMethod = new JCheckBox("随机数定时器");
        cbRandomMethod.setBounds(410, 130, 150, 30);
        this.add(cbRandomMethod);

        JTextArea taAM = new JTextArea();
        taAM.setText("上午小时");
        taAM.setForeground(Color.red);
        taAM.setBounds(10, 170, 60, 30);
        this.add(taAM);
        taAM.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                taAM.setText("");
            }
        });
        taAM.setText("8");
        taAMHour = taAM;

        JTextArea taAMM = new JTextArea();
        taAMM.setText("上午分钟");
        taAMM.setForeground(Color.red);
        taAMM.setBounds(75, 170, 60, 30);
        this.add(taAMM);
        taAMM.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                taAMM.setText("");
            }
        });
        taAMM.setText("05");
        this.taAMMin = taAMM;

        JTextArea taPM = new JTextArea();
        taPM.setText("下午小时");
        taPM.setForeground(Color.red);
        taPM.setBounds(140, 170, 60, 30);
        this.add(taPM);
        taPM.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                taPM.setText("");
            }
        });
        taPM.setText("17");
        taPMHour = taPM;

        JTextArea taPMM = new JTextArea();
        taPMM.setText("下午分钟");
        taPMM.setForeground(Color.red);
        taPMM.setBounds(210, 170, 60, 30);
        this.add(taPMM);
        taPMM.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                taPMM.setText("");
            }
        });
        taPMM.setText("42");
        this.taPMMin = taPMM;

        JTextArea taTip = new JTextArea();
        taTip.setText("");
        taTip.setForeground(Color.red);
        taTip.setBounds(280, 170, 200, 30);
        taTip.setEditable(false);
        this.add(taTip);




        JButton btnRandomMin = new JButton();
        btnRandomMin.setText("随机分钟");
        btnRandomMin.setBounds(350, 220, 100, 30);
        this.add(btnRandomMin);
        btnRandomMin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("随机分钟");
                setRandomMin();
            }
        });
        

                JTextArea jtaHtmlDiv = new JTextArea();
        //jtaHtmlDiv.setText("截取的第一个div id");
        jtaHtmlDiv.setForeground(Color.red);
        jtaHtmlDiv.setBounds(10,260, 60, 30);
        this.add(jtaHtmlDiv);
        jtaHtmlDiv.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                //jtaHtmlDiv.setText("");
            }
        });
        jtaHtmlDiv.setText("mini-2$2");
        taHtmlDiv = jtaHtmlDiv;

        JTextArea jtaIETaskIndex = new JTextArea();
        //jtaIETaskIndex.setText("ie任务窗口序列");
        jtaIETaskIndex.setForeground(Color.red);
        jtaIETaskIndex.setBounds(10,360, 60, 30);
        this.add(jtaIETaskIndex);
        jtaIETaskIndex.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                //jtaIETaskIndex.setText("");
            }
        });
        jtaIETaskIndex.setText("0");


        JButton btnSet = new JButton();
        btnSet.setText("执行计划");
        btnSet.setBounds(10, 220, 100, 30);
        this.add(btnSet);
        btnSet.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                url = textArea.getText();
                if (textArea.getText().length() < 1 || textArea.getText().isEmpty() || textArea.getText().equals("请粘贴URL地址")) {
                    taTip.setText("URL不能为空");
                    return;
                }

                if (taAM.getText().length() < 1 || taAM.getText().isEmpty() || taAM.getText().equals("上午小时")) {
                    taTip.setText("上午时间不能为空");
                    return;
                }
                if (taAMM.getText().length() < 1 || taAMM.getText().isEmpty() || taAMM.getText().equals("上午分钟")) {
                    taTip.setText("上午时间不能为空");
                    return;
                }
                if (taPM.getText().length() < 1 || taPM.getText().isEmpty() || taPM.getText().equals("下午小时")) {
                    taTip.setText("下午时间不能为空");
                    return;
                }
                if (taPMM.getText().length() < 1 || taPMM.getText().isEmpty() || taPMM.getText().equals("下午分钟")) {
                    taTip.setText("下午时间不能为空");
                    return;
                }
                htmlDiv1 = jtaHtmlDiv.getText();
                ieTaskIndex = jtaIETaskIndex.getText();

                timerDoneCallBack = new TimerDoneCallBack() {
                    @Override
                    public void timerDoneCallBack() {
                        System.out.println("TimerDoneCallBack done");
                        if(cbRandomMethod.isSelected()){
                            System.out.println("cbRandomMethod selected random timermanager");
                        killAllTimer();
                        setRandomMin();
                        TimerManager tm1 = new TimerManager(Integer.valueOf(taAM.getText()), Integer.valueOf(taAMM.getText()), textArea.getText(), htmlDiv1, ieTaskIndex, timerDoneCallBack);
                        list.add(tm1);
                        TimerManager tm2 = new TimerManager(Integer.valueOf(taPM.getText()), Integer.valueOf(taPMM.getText()), textArea.getText(), htmlDiv1, ieTaskIndex, timerDoneCallBack);
                        list.add(tm2);
                        }

                    }
                };

                TimerManager tm1 = new TimerManager(Integer.valueOf(taAM.getText()), Integer.valueOf(taAMM.getText()), textArea.getText(), htmlDiv1, ieTaskIndex, timerDoneCallBack);
                list.add(tm1);
                TimerManager tm2 = new TimerManager(Integer.valueOf(taPM.getText()), Integer.valueOf(taPMM.getText()), textArea.getText(), htmlDiv1, ieTaskIndex, timerDoneCallBack);
                list.add(tm2);

                setRandomMin();
            }
        });

        JButton btnNow = new JButton();
        btnNow.setText("立即打卡");
        btnNow.setBounds(120, 220, 100, 30);
        this.add(btnNow);
        btnNow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                url = textArea.getText();
                htmlDiv1 = jtaHtmlDiv.getText();
                ieTaskIndex = jtaIETaskIndex.getText();
                if (textArea.getText().length() < 1 || textArea.getText().isEmpty() || textArea.getText().equals("请粘贴URL地址")) {
                    taTip.setText("URL不能为空");
                    return;
                }

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        setRandomMin();
                        if(selectedUrlIndex == 0){
                            timeForWork();
                        }else{
                            newTimeForWork();
                        }

                        
                        
                    }
                }).start();

            }
        });

        JButton btnCancel = new JButton();
        btnCancel.setText("清除计时器");
        btnCancel.setBounds(230, 220, 100, 30);
        this.add(btnCancel);
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        killAllTimer();
                    }
                }).start();
            }
        });

        setRandomMin();

    }

    public void killAllTimer(){
                                for (int i = 0; i < list.size(); i++) {
                            TimerManager tm = (TimerManager) list.get(i);
                            tm.killTimer();
                        }
    }

    public void setRandomMin(){
                Random randomAM = new Random();
                Random randomPM = new Random();
                int minRandomAM = randomAM.nextInt(29);
                int minRandomPM = randomPM.nextInt(50);
                this.taAMMin.setText(String.valueOf(minRandomAM));
                this.taPMMin.setText(String.valueOf(minRandomPM));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actions = e.getActionCommand();
        if ("置于托盘".equals(actions)) {
            this.setVisible(false);
        }
        if ("系统退出".equals(actions)) {
            System.exit(0);
        }

    }

    /**
     * 系统托盘图标处理.
     */
    private void systemTray() {
        if (SystemTray.isSupported()) {    //判断系统是否支持托盘功能.
            URL resource = this.getClass().getResource("");    //获得图片路径
            ImageIcon icon = new ImageIcon(resource); //创建图片对象
            PopupMenu popupMenu = new PopupMenu(); //创建弹出菜单对象
            MenuItem itemExit = new MenuItem("退出系统");    //创建弹出菜单中的退出项
            MenuItem itemShow = new MenuItem("显示窗体"); //创建弹出菜单中的显示主窗体项.
            itemExit.addActionListener(new ActionListener() {     //给退出像添加事件监听
                @Override
                public void actionPerformed(ActionEvent e) {
                    System.exit(0);
                }
            });
            itemShow.addActionListener(new ActionListener() { //给窗体最小化添加事件监听.
                @Override
                public void actionPerformed(ActionEvent e) {
                    setVisible(true);
                }
            });
            popupMenu.add(itemExit);
            popupMenu.add(itemShow);
            TrayIcon trayIcon = new TrayIcon(icon.getImage(), "OA系统", popupMenu);
            SystemTray sysTray = SystemTray.getSystemTray();
            try {
                sysTray.add(trayIcon);
            } catch (AWTException e1) {
            }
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
            // mini-2$3  kaoqin
            String tmpDiv = "mini-2$2";
            if (this.htmlDiv1 != null || this.htmlDiv1.isEmpty() == false){
                System.out.println("htmldiv1 not null not empty =" + this.htmlDiv1);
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
            driver.switchTo().window(ss.get(ieTaskIndex).toString());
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

