package tests;

import calc.CalcSteps;
import listener.RetryListenerTestNG;
import models.People;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestNGMethod;
import org.testng.annotations.*;
import tests.testng.DataTestArguments;

import java.util.ArrayList;
import java.util.List;

@Listeners(RetryListenerTestNG.class)
public class NGTests {
    @BeforeSuite
    public void setAnalyzer(ITestContext context){
        for (ITestNGMethod testMethod : context.getAllTestMethods()) {
            testMethod.setRetryAnalyzer(new RetryListenerTestNG());
        }
    }

    @AfterSuite
    public void saveFailed(){
        RetryListenerTestNG.saveFailedTests();
    }

    @Test (groups = {"sum1"})
    public void sumTestNGTest(){
        CalcSteps calcSteps = new CalcSteps();
        Assert.assertTrue(calcSteps.isPositive(-10));
    }

    @Test (groups = {"sum2"})
    public void sumTestNGTest2(){
        CalcSteps calcSteps = new CalcSteps();
        Assert.assertTrue(calcSteps.isPositive(-20));
    }



    @DataProvider(name = "testUsers")
    public Object[] dataWithUsers(){
        People stas = new People("Stas", 25, "male");
        People katya = new People("Katya", 20, "female");
        People oleg = new People("Oleg", 30, "male");
        return new Object[]{stas, katya, oleg};
    }

    @Test(dataProvider = "testUsers")
    public void testUsersWithRole(People people) {
        System.out.println(people.getName());
        Assert.assertTrue(people.getAge() > 18);
        //some magic
        Assert.assertTrue(people.getName().contains("a"));
    }

    @DataProvider(name = "ips")
    public Object[][] testIpAddresses(){
        List<String> ips = new ArrayList<>();
        ips.add("127.0.0.1");
        ips.add("localhost");
        ips.add("58.43.121.90");

        return ips.stream()
                .map(x->new Object[]{x})
                .toArray(Object[][]::new);
    }

    @Test(dataProvider = "ips")
    public void ipsTest(String ip){
        System.out.println(ip);
        Assert.assertTrue(ip.matches("^([0-9]+(\\.|$)){4}"));
    }

    @Test(dataProviderClass = DataTestArguments.class, dataProvider = "diffArgs")
    public void someMagicTransform(int a, String b){
        Assert.assertEquals(convert(a), b);
    }

    private String convert(int a){
        switch (a) {
            case 1:
                return "one";
            case 2:
                return "two";
            case 5:
                return "five";
            default:
                return null;
        }
    }

}
