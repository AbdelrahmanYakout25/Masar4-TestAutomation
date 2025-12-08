package registration;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.RegistrationsPage;

public class RegistrationTests extends BaseTests {


    /**
     * End-to-End Scenario: Create and delegate a transaction
     * Steps:
     * 1. Login using valid username and password.
     * 2. Create a new transaction by following the guided steps.
     * 3. Select "Secret" as the confidentiality level.
     * 4. Enter a subject for the transaction.
     * 5. Click on the "Next Step" button.
     * 6. In the attachment step, click on the "Next Step" button again.
     * 7. Open the organization dropdown list.
     * 8. Choose the required organization.
     * 9. Click on the "Delegation" button.
     * 10. Capture the transaction number when it appears.
     * 11. Assert that the transaction number is displayed at the top of the Outbox transactions list.
     */
    @Test
    public void testRegisterOutSecretTransactionToOrg() {
        DashboardPage dashboardPage = loginPage.login("admin","P@$$w0rd");
        dashboardPage.hoverOnRegistratinsIcon();
        RegistrationsPage registrationsPage = dashboardPage.clickOnTransactionRegistration();
        registrationsPage.clickOnSecretConfidentialLevel();
        String subject = "test automation";
        registrationsPage.enterTransactionSubject(subject);
        registrationsPage.clickOnNextButton();
        registrationsPage.clickOnAttachmentNextStepButton();
//        registrationsPage.clickOnAttachmentNextStepButton();
        registrationsPage.openDropdownFOrOrg();
        registrationsPage.chooseOrg();
        registrationsPage.clickOnDelegationButton();
        String expect = registrationsPage.getTransactionNumber();
        registrationsPage.clickOnGoToDashboardButton();
        dashboardPage.clickOnOutboxTab();
        String actual =dashboardPage.getTransactionNumber();
        Assert.assertEquals(actual,expect,"not match");
    }

    /**
     * End-to-End Scenario: Create and delegate a transaction
     * Steps:
     * 1. Login using valid username and password.
     * 2. Create a new transaction by following the guided steps.
     * 3. Select "Un Secret" as the confidentiality level(it is default).
     * 4. Enter a subject for the transaction.
     * 5. Click on the "Next Step" button.
     * 6. In the attachment step Upload file.
     * 7. wait for the attachement Uploaded and click on the "Next Step" button again.
     * 8. Open the organization dropdown list.
     * 9. Choose the required organization.
     * 10. Click on the "Delegation" button.
     * 11. Capture the transaction number when it appears.
     * 12. Assert that the transaction number is displayed at the top of the Outbox transactions list.
     */
    @Test
    public void testRegisterOutUnSecretTransactionToOrg() {
        DashboardPage dashboardPage = loginPage.login("admin","P@$$w0rd");
        dashboardPage.hoverOnRegistratinsIcon();
        RegistrationsPage registrationsPage = dashboardPage.clickOnTransactionRegistration();
        String subject = "test automation";
        registrationsPage.enterTransactionSubject(subject);
        registrationsPage.clickOnNextButton();
        String filePath = "F:\\MASAR_test.png";
        registrationsPage.uploadFile(filePath);
        registrationsPage.getAttachmentFirestPage();
        registrationsPage.clickOnNextButton();
        registrationsPage.openDropdownFOrOrg();
        registrationsPage.chooseOrg();
        registrationsPage.clickOnDelegationButton();
        String expect = registrationsPage.getTransactionNumber();
        registrationsPage.clickOnGoToDashboardButton();
        dashboardPage.clickOnOutboxTab();
        String actual =dashboardPage.getTransactionNumber();
        Assert.assertEquals(actual,expect,"not match");
    }

    @Test
    public void testRegisterOutSecretTransactionForOrgMoreAdvanced() {
        DashboardPage dashboardPage = loginPage.login("admin","P@$$w0rd");
        dashboardPage.hoverOnRegistratinsIcon();
        RegistrationsPage registrationsPage = dashboardPage.clickOnTransactionRegistration();
        registrationsPage.delegateToOrgAdvanced("test 25");
//        registrationsPage.clickOnSecretConfidentialLevel();
//        String subject = "test automation";
//        registrationsPage.enterTransactionSubject(subject);
//        registrationsPage.clickOnNextButton();
//        registrationsPage.clickOnAttachmentNextStepButton();
//        registrationsPage.clickOnAttachmentNextStepButton();
//        registrationsPage.openDropdownFOrOrg();
//        registrationsPage.chooseOrg();
//        registrationsPage.clickOnDelegationButton();
        String expect = registrationsPage.getTransactionNumber();
        registrationsPage.clickOnGoToDashboardButton();
        dashboardPage.clickOnOutboxTab();
        String actual =dashboardPage.getTransactionNumber();
        Assert.assertEquals(actual,expect,"not match");
    }

    /**
     * End-to-End Scenario: Create and delegate a transaction
     * Steps:
     * 1. Login using valid username and password.
     * 2. Create a new transaction by following the guided steps.
     * 3. Select "Secret" as the confidentiality level.
     * 4. Enter a subject for the transaction.
     * 5. Click on the "Next Step" button.
     * 6. In the attachment step, click on the "Next Step" button again.
     * 7.choose delegate to emploee
     * 8. Open the employees dropdown list.
     * 9. Choose the required employee.
     * 10. Click on the "Delegation" button.
     * 11. Capture the transaction number when it appears.
     * 12. Assert that the transaction number is displayed at the top of the Outbox transactions list.
     */
    @Test
    public void testRegisterOutSecretTransactionToEmp() {
        DashboardPage dashboardPage = loginPage.login("admin", "P@$$w0rd");
        dashboardPage.hoverOnRegistratinsIcon();
        RegistrationsPage registrationsPage = dashboardPage.clickOnTransactionRegistration();
        registrationsPage.clickOnSecretConfidentialLevel();
        String subject = "test automation to Emp";
        registrationsPage.enterTransactionSubject(subject);
        registrationsPage.clickOnNextButton();
        registrationsPage.clickOnAttachmentNextStepButton();
        registrationsPage.chooseDelegateToEmp();
        registrationsPage.openDropdownFOrEmp();
        registrationsPage.chooseEmp();
        registrationsPage.clickOnDelegationButton();
        String expect = registrationsPage.getTransactionNumber();
        registrationsPage.clickOnGoToDashboardButton();
        dashboardPage.clickOnOutboxTab();
        String actual = dashboardPage.getTransactionNumber();
        Assert.assertEquals(actual, expect, "not match");
    }

    /**
     * End-to-End Scenario: Create and delegate a transaction
     * Steps:
     * 1. Login using valid username and password.
     * 2. Create a new transaction by following the guided steps.
     * * 3. Select "Un Secret" as the confidentiality level(it is default).
     * 4. Enter a subject for the transaction.
     * 5. Click on the "Next Step" button.
     * 6. In the attachment step Upload file.
     * 6. In the attachment step, click on the "Next Step" button again.
     * 7. wait for the attachement Uploaded and click on the "Next Step" button again.
     * 8. Open the employee dropdown list.
     * 9. Choose the required employee.
     * 10. Click on the "Delegation" button.
     * 11. Capture the transaction number when it appears.
     * 12. Assert that the transaction number is displayed at the top of the Outbox transactions list.
     */
    @Test
    public void testRegisterOutUnSecretTransactionToEmp() {
        DashboardPage dashboardPage = loginPage.login("admin", "P@$$w0rd");
        dashboardPage.hoverOnRegistratinsIcon();
        RegistrationsPage registrationsPage = dashboardPage.clickOnTransactionRegistration();
        String subject = "test automation";
        registrationsPage.enterTransactionSubject(subject);
        registrationsPage.clickOnNextButton();
        String filePath = "F:\\MASAR_test.png";
        registrationsPage.uploadFile(filePath);
        registrationsPage.getAttachmentFirestPage();
        registrationsPage.clickOnNextButton();
        registrationsPage.chooseDelegateToEmp();
        registrationsPage.openDropdownFOrEmp();
        registrationsPage.chooseEmp();
        registrationsPage.clickOnDelegationButton();
        String expect = registrationsPage.getTransactionNumber();
        registrationsPage.clickOnGoToDashboardButton();
        dashboardPage.clickOnOutboxTab();
        String actual = dashboardPage.getTransactionNumber();
        Assert.assertEquals(actual, expect, "not match");
    }


    /**
     * End-to-End Scenario: Create and delegate a transaction
     * Steps:
     * 1. Login using valid username and password.
     * 2. Create a new transaction by following the guided steps.
     * 3. Select "Un Secret" as the confidentiality level(it is default).
     * 4. Enter a subject for the transaction.
     * 5. Click on the "Next Step" button.
     * 6. In the attachment step Upload file.
     * 7. wait for the attachement Uploaded and click on the "Next Step" button again.
     * 8. choose Export
     * 8. Open the organization dropdown list.
     * 9. Choose the required organization.
     * 10. Click on the "Delegation" button.
     * 11. Capture the transaction number when it appears.
     * 12. go to ReceivingExportingDelegations page
     * 13. accept export
     * 14. go to ExportedMail page
     * 15. Assert that the transaction number is displayed at the top of the exported mail page transactions list.
     */

    










}
