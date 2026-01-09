package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExtentReportManager;
import utils.Log;
import utils.ExcelUtils;

import java.io.IOException;

public class LoginTest extends BaseTest {

    @DataProvider(name="LoginData")
    public Object[][] getLoginData() throws IOException {

        String filePath = System.getProperty("user.dir")+"/src/test/resources/testdata/TestData.xlsx";
        ExcelUtils.loadExcel(filePath, "Sheet1");
        int rowCount = ExcelUtils.getRowCount();
        Object[][] data = new Object[rowCount-1][2];

        for(int i=1; i<rowCount; i++) {

            data[i-1][0] = ExcelUtils.getCellData(i, 0);	// Username
            data[i-1][1] = ExcelUtils.getCellData(i, 1);	// Password
        }
        ExcelUtils.closeExcel();
        return data;
    }
    @DataProvider(name="LoginData2")
    public Object[][] getData(){

        return new Object[][] {
                {"user1","pass1"},
                {"user2","pass2"},
                {"user3","pass3"}
        };
    }

    //@Test(dataProvider = "LoginData")

    //@Parameters({"username","password"})
    @Test
    public void testValidLogin()
    {
        Log.info("Starting login test...");
        //test = ExtentReportManager.createTest("Login Test - with: "+username+" and "+password);
        test = ExtentReportManager.createTest("Login Test -");

        test.info("Navigating to URL");
        LoginPage loginPage = new LoginPage(driver);

        Log.info("Adding credentials");
        test.info("Adding Credentails");
        loginPage.enterUsername("admin@yourstore.com");
        loginPage.enterPassword("admin");
        //loginPage.enterUsername(username);
		//loginPage.enterPassword(password);
        test.info("Clicking on Login button");
        loginPage.clickLogin();
        System.out.println("Title of the page is : " + driver.getTitle());
        Log.info("Verifying page title");
        test.info("Verifying page title");
        Assert.assertEquals(driver.getTitle(), "Just a moment...");

        test.pass("Login Successful");
    }
//    @Test
//    public void testInvalidLogin()
//    {
//        Log.info("Starting login test...");
//        test = ExtentReportManager.createTest("Login Test - ");
//
//        test.info("Navigating to URL");
//        LoginPage loginPage = new LoginPage(driver);
//
//        Log.info("Adding credentials");
//        test.info("Adding Credentails");
//        loginPage.enterUsername("admin@yourstore.com");
//        loginPage.enterPassword("admin");
//        test.info("Clicking on Login button");
//        loginPage.clickLogin();
//        System.out.println("Title of the page is : " + driver.getTitle());
//        Log.info("Verifying page title");
//        Assert.assertEquals(driver.getTitle(), "Just a moment...123");
//
//        test.pass("Login Successful");
//    }
}
