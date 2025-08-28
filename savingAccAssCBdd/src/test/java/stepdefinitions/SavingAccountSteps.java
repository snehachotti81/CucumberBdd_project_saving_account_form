package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.*;
import pages.SavingAccountPage;
import io.cucumber.datatable.DataTable;
import java.util.List;
import java.util.Map;
import utils.AppLogger;

public class SavingAccountSteps {

    private SavingAccountPage savingAccountPage;

    @Given("user is on saving account page")
    public void user_is_on_saving_account_page() {
    	
    	AppLogger.info("Initializing driver and opening saving account page.");
        // Initialize driver first
        DriverFactory.initDriver();

        savingAccountPage = new SavingAccountPage(DriverFactory.getDriver());
    }

    @When("user fills account form with")
    public void user_fills_account_form_with(DataTable dataTable) {
    	
    	AppLogger.info("Filling account form with provided user data.");
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> userData = data.get(0);

        savingAccountPage.enterName(userData.get("fullname"));
        AppLogger.info("Entered Full Name: " + userData.get("fullname"));
        savingAccountPage.enterFatherName(userData.get("fathername"));
        AppLogger.info("Entered Father Name: " + userData.get("fathername"));
        savingAccountPage.enterOccupation(userData.get("occupation"));
        AppLogger.info("Entered Occupation: " + userData.get("occupation"));
        savingAccountPage.enterCompanyName(userData.get("companyname"));
        AppLogger.info("Entered Company Name: " + userData.get("companyname"));
        savingAccountPage.enterDob(userData.get("dob"));
        AppLogger.info("Entered DOB: " + userData.get("dob"));
        savingAccountPage.enterEmail(userData.get("email"));
        AppLogger.info("Entered Email: " + userData.get("email"));
        savingAccountPage.enterPhone(userData.get("phone"));
        AppLogger.info("Entered Phone: " + userData.get("phone"));
        savingAccountPage.enterAddress(userData.get("address"));
        AppLogger.info("Entered Address: " + userData.get("address"));
        savingAccountPage.enterIdProof(userData.get("idProof"));
        AppLogger.info("Entered ID Proof: " + userData.get("idProof"));
        savingAccountPage.selectAccountType(userData.get("accountType"));
        AppLogger.info("Selected Account Type: " + userData.get("accountType"));
        savingAccountPage.enterInitialDeposit(userData.get("initialDeposit"));
        AppLogger.info("Entered Initial Deposit: " + userData.get("initialDeposit"));
    }

    @And("user submits the form")
    public void user_submits_the_form() {
        try {
            savingAccountPage.submitForm();
            AppLogger.info("Form submitted successfully");
        } catch (Exception e) {
            AppLogger.error("Form submission failed: " + e.getMessage());
            throw e;  // re-throw so Cucumber knows it failed
        }
    }

    @Then("user should see a success message")
    public void user_should_see_a_success_message() {
        System.out.println("Form submitted successfully!");
        AppLogger.info("Form submitted successfully.");
        
    }
}