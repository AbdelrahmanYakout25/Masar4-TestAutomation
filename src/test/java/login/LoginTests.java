package login;
import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;

public class LoginTests extends BaseTests  {
    @Test
    public void testvalidUsernameandPassword() {
        DashboardPage dashboardPage = loginPage.login("admin", "P@$$w0rd");
        Assert.assertTrue(dashboardPage.assertOnLogo());
    }

    @Test
    public void testInvalidUsername(){
        loginPage.login("admin","P@$$w0rd");
        String actual = loginPage.getValidationMassage();
        String expect = "خطأ في إسم المستخدم أو كلمة المرور";
        Assert.assertEquals(actual,expect,"not match");
    }

    @Test
    public void testInvalidPassword(){
        loginPage.login("admin","P@$$w0rd");
        String actual = loginPage.getValidationMassage();
        String expect = "خطأ في إسم المستخدم أو كلمة المرور";
        Assert.assertEquals(actual,expect,"not match");
    }

    @Test
    public void testChangeLang(){
        String actual =loginPage.changeLang();
        String expect = "Masar system is one of the most important technical solutions in the field of management communication systems management.";
        Assert.assertEquals(actual,expect,"not match");
    }

}
