/*
 * Copyright 2025 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.specs

import org.openqa.selenium.By
import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.verbs.ShouldVerb
import org.scalatest.{BeforeAndAfterAll, BeforeAndAfterEach, GivenWhenThen}
import uk.gov.hmrc.ui.util.AgentService.SA
import uk.gov.hmrc.ui.util.AgentService.CT
import uk.gov.hmrc.ui.pages.PAYE._
import uk.gov.hmrc.ui.util.AgentService.PAYE
import uk.gov.hmrc.ui.pages.CIS._
import uk.gov.hmrc.ui.util.AgentService.CIS
import uk.gov.hmrc.ui.pages.ERS._
import uk.gov.hmrc.ui.util.AgentService.ERS
import uk.gov.hmrc.ui.pages.CT._
import uk.gov.hmrc.selenium.webdriver.{Browser, ScreenshotOnFailure}
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.Agent
import uk.gov.hmrc.ui.tags.*
import uk.gov.hmrc.selenium.webdriver.Driver.instance
import uk.gov.hmrc.ui.pages.OAA._
import uk.gov.hmrc.ui.pages.SA._

class e2eSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {
  /*
  Feature("OAA End-to-End Journeys") {
    Scenario(
      "Agent can access the authorise a client page",
      e2eJourney
    ) {
      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Agent)

      Then("the OAA page is shown")
      HomePage.verifyPageTitle(HomePage.pageTitle)
    }
  }
   */

  Scenario(
    "Agent can request an authorisation for SA",
    e2eJourney
  ) {
    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent, SA)

    When("the user selects Request an authorisation")
    HomePage.clickLink(HomePage.requestAuthorisation)

    And("the Request an authorisation page is shown and I click continue")
    RequestAuthorisationPage.verifyPageTitle(RequestAuthorisationPage.pageTitle)
    RequestAuthorisationPage.btnContinue()

    And("the Client's UTR page is shown and I enter the Client's UTR and click continue")
    UniqueTaxPayerReferencePage.verifyPageTitle(UniqueTaxPayerReferencePage.pageTitle)
    UniqueTaxPayerReferencePage.enterUTR("1234567890")
    UniqueTaxPayerReferencePage.btnContinue()

    And("the do you know your client's NI number page is shown and the NI is known and then click continue")
    IsNIKnownPage.verifyPageTitle(IsNIKnownPage.pageTitle)
    IsNIKnownPage.utrIsKnown()
    IsNIKnownPage.btnContinue()

    And("the enter your clients NI number page is shown and entered then click continue")
    ClientNationalInsuranceNumberPage.verifyPageTitle(ClientNationalInsuranceNumberPage.pageTitle)
    ClientNationalInsuranceNumberPage.enterNINumber("QQ 12 34 56 C")
    ClientNationalInsuranceNumberPage.btnContinue()

    And("the does your client live aborad page is shown and does not then click continue")
    DoesClientLiveAbroadPage.verifyPageTitle(DoesClientLiveAbroadPage.pageTitle)
    DoesClientLiveAbroadPage.clientDoesNotLiveAbroad()
    DoesClientLiveAbroadPage.btnContinue()

    And("the what is your client's postcode page is shown and known then click continue")
    ClientsPostcodePage.verifyPageTitle(ClientsPostcodePage.pageTitle)
    ClientsPostcodePage.addClientPostcode("AB12 1GB")
    ClientsPostcodePage.btnContinue()

    And("the add your own reference page is shown and required then click continue")
    AddOwnReferenceToClientPage.verifyPageTitle(AddOwnReferenceToClientPage.pageTitle)
    AddOwnReferenceToClientPage.addOwnReference()
    AddOwnReferenceToClientPage.btnContinue()

    And("the add your own reference page is shown and inputted then click continue")
    YourClientReferencePage.verifyPageTitle(YourClientReferencePage.pageTitle)
    YourClientReferencePage.addReference("1234567890")
    YourClientReferencePage.btnContinue()

    And("the check your answers page is shown and click Add Request")
    CheckYourAnswersPage.verifyPageTitle(CheckYourAnswersPage.pageTitle)
    CheckYourAnswersPage.btnAddRequest()

    Then("the successfully unsubmitted request page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(UnsubmittedRequestsPage.pageTitle)
  }

  Scenario(
    "Agent can request an authorisation for CT using CRN",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent, CT)

    When("the Home Page is shown")
    HomePage.verifyPageTitle(HomePage.pageTitle)
    HomePage.clickLink(HomePage.requestAuthorisation)

    And("the Request an authorisation page is shown and I click continue")
    RequestAuthorisationPage.verifyPageTitle(RequestAuthorisationPage.pageTitle)
    RequestAuthorisationPage.btnContinue()

    And("the Corporation Tax reference page is shown and I enter the CT reference")
    CorporationTaxReferencePage.verifyPageTitle(CorporationTaxReferencePage.pageTitle)
    CorporationTaxReferencePage.enterCTReference("1234567890")
    CorporationTaxReferencePage.btnContinue()

    And("the company details page is shown and I select CRN")
    CompanyDetailsPage.verifyPageTitle(CompanyDetailsPage.pageTitle)
    CompanyDetailsPage.selectCRN()
    CompanyDetailsPage.btnContinue()

    And("the Company Registration Number page is shown and I enter the CRN")
    CompanyRegistrationNumberPage.verifyPageTitle(CompanyRegistrationNumberPage.pageTitle)
    CompanyRegistrationNumberPage.enterCRN("SC123456")
    CompanyRegistrationNumberPage.btnContinue()

    And("the add your own reference page is shown and required then click continue")
    CTAddOwnReferencePage.verifyPageTitle(CTAddOwnReferencePage.pageTitle)
    CTAddOwnReferencePage.addOwnReference()
    CTAddOwnReferencePage.btnContinue()

    And("the your reference page is shown and I enter the reference")
    CTYourReferencePage.verifyPageTitle(CTYourReferencePage.pageTitle)
    CTYourReferencePage.addReference("1234567890")
    CTYourReferencePage.btnContinue()

    And("the check your answers page is shown and click Add Request")
    CTCheckYourAnswersPage.verifyPageTitle(CTCheckYourAnswersPage.pageTitle)
    CTCheckYourAnswersPage.btnAddRequest()

    Then("the successfully unsubmitted request page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(UnsubmittedRequestsPage.pageTitle)
  }

  Scenario(
    "Agent can request an authorisation for CT using Postcode",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent, CT)

    When("the Home Page is shown")
    HomePage.verifyPageTitle(HomePage.pageTitle)
    HomePage.clickLink(HomePage.requestAuthorisation)

    And("the Request an authorisation page is shown and I click continue")
    RequestAuthorisationPage.verifyPageTitle(RequestAuthorisationPage.pageTitle)
    RequestAuthorisationPage.btnContinue()

    And("the Corporation Tax reference page is shown and I enter the CT reference")
    CorporationTaxReferencePage.verifyPageTitle(CorporationTaxReferencePage.pageTitle)
    CorporationTaxReferencePage.enterCTReference("1234567890")
    CorporationTaxReferencePage.btnContinue()

    And("the company details page is shown and I select Postcode")
    CompanyDetailsPage.verifyPageTitle(CompanyDetailsPage.pageTitle)
    CompanyDetailsPage.selectPostcode()
    CompanyDetailsPage.btnContinue()

    And("the registered office postcode page is shown and I enter the postcode")
    RegisteredOfficePostcodePage.verifyPageTitle(RegisteredOfficePostcodePage.pageTitle)
    RegisteredOfficePostcodePage.enterPostcode("AB12 1GB")
    RegisteredOfficePostcodePage.btnContinue()

    And("the add your own reference page is shown and required then click continue")
    CTAddOwnReferencePage.verifyPageTitle(CTAddOwnReferencePage.pageTitle)
    CTAddOwnReferencePage.addOwnReference()
    CTAddOwnReferencePage.btnContinue()

    And("the your reference page is shown and I enter the reference")
    CTYourReferencePage.verifyPageTitle(CTYourReferencePage.pageTitle)
    CTYourReferencePage.addReference("1234567890")
    CTYourReferencePage.btnContinue()

    And("the check your answers page is shown and click Add Request")
    CTCheckYourAnswersPage.verifyPageTitle(CTCheckYourAnswersPage.pageTitle)
    CTCheckYourAnswersPage.btnAddRequest()

    Then("the successfully unsubmitted request page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(UnsubmittedRequestsPage.pageTitle)
  }

  Scenario(
    "Agent can request an authorisation for PAYE",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent, PAYE)

    When("the Home Page is shown")
    HomePage.verifyPageTitle(HomePage.pageTitle)
    HomePage.clickLink(HomePage.requestAuthorisation)

    And("the Request an authorisation page is shown and I click continue")
    RequestAuthorisationPage.verifyPageTitle(RequestAuthorisationPage.pageTitle)
    RequestAuthorisationPage.btnContinue()

    And("the Select Service page is shown and select PAYE and I click continue")
    SelectServicePage.verifyPageTitle(SelectServicePage.pageTitle)
    SelectServicePage.selectPAYE()
    SelectServicePage.btnContinue()

    And("the employer PAYE reference page is shown and I enter the PAYE reference")
    EmployerPAYEReferencePage.verifyPageTitle(EmployerPAYEReferencePage.pageTitle)
    EmployerPAYEReferencePage.enterPAYEReference("123/AB45678")
    EmployerPAYEReferencePage.btnContinue()

    And("the Accounts Office reference page is shown and I enter the reference")
    AccountsOfficeReferencePage.verifyPageTitle(AccountsOfficeReferencePage.pageTitle)
    AccountsOfficeReferencePage.enterAccountsOfficeReference("123PA 0004 5678")
    AccountsOfficeReferencePage.btnContinue()

    And("the add your own reference page is shown and required then click continue")
    PAYEAddOwnReferencePage.verifyPageTitle(PAYEAddOwnReferencePage.pageTitle)
    PAYEAddOwnReferencePage.addOwnReference()
    PAYEAddOwnReferencePage.btnContinue()

    And("the your reference page is shown and I enter the reference")
    PAYEYourReferencePage.verifyPageTitle(PAYEYourReferencePage.pageTitle)
    PAYEYourReferencePage.addReference("1234567890")
    PAYEYourReferencePage.btnContinue()

    And("the check your answers page is shown and click Add Request")
    PAYECheckYourAnswersPage.verifyPageTitle(PAYECheckYourAnswersPage.pageTitle)
    PAYECheckYourAnswersPage.btnAddRequest()

    Then("the successfully unsubmitted request page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(UnsubmittedRequestsPage.pageTitle)
  }

  Scenario(
    "Agent can request an authorisation for CIS",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent, CIS)

    When("the Home Page is shown")
    HomePage.verifyPageTitle(HomePage.pageTitle)
    HomePage.clickLink(HomePage.requestAuthorisation)

    And("the Request an authorisation page is shown and I click continue")
    RequestAuthorisationPage.verifyPageTitle(RequestAuthorisationPage.pageTitle)
    RequestAuthorisationPage.btnContinue()

    And("the Select Service page is shown and select CIS and I click continue")
    SelectServicePage.verifyPageTitle(SelectServicePage.pageTitle)
    SelectServicePage.selectCIS()
    SelectServicePage.btnContinue()

    And("the employer PAYE reference page is shown and I enter the PAYE reference")
    CISEmployerPAYEReferencePage.verifyPageTitle(CISEmployerPAYEReferencePage.pageTitle)
    CISEmployerPAYEReferencePage.enterPAYEReference("456/CD67890")
    CISEmployerPAYEReferencePage.btnContinue()

    And("the Accounts Office reference page is shown and I enter the reference")
    CISAccountsOfficeReferencePage.verifyPageTitle(CISAccountsOfficeReferencePage.pageTitle)
    CISAccountsOfficeReferencePage.enterAccountsOfficeReference("456PB 0065 4321")
    CISAccountsOfficeReferencePage.btnContinue()

    And("the add your own reference page is shown and required then click continue")
    CISAddOwnReferencePage.verifyPageTitle(CISAddOwnReferencePage.pageTitle)
    CISAddOwnReferencePage.addOwnReference()
    CISAddOwnReferencePage.btnContinue()

    And("the your reference page is shown and I enter the reference")
    CISYourReferencePage.verifyPageTitle(CISYourReferencePage.pageTitle)
    CISYourReferencePage.addReference("1234567890")
    CISYourReferencePage.btnContinue()

    And("the check your answers page is shown and click Add Request")
    CISCheckYourAnswersPage.verifyPageTitle(CISCheckYourAnswersPage.pageTitle)
    CISCheckYourAnswersPage.btnAddRequest()

    Then("the successfully unsubmitted request page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(UnsubmittedRequestsPage.pageTitle)
  }

  Scenario(
    "Agent can request an authorisation for ERS",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent, ERS)

    When("the Home Page is shown")
    HomePage.verifyPageTitle(HomePage.pageTitle)
    HomePage.clickLink(HomePage.requestAuthorisation)

    And("the Request an authorisation page is shown and I click continue")
    RequestAuthorisationPage.verifyPageTitle(RequestAuthorisationPage.pageTitle)
    RequestAuthorisationPage.btnContinue()

    And("the Select Service page is shown and select ERS and I click continue")
    SelectServicePage.verifyPageTitle(SelectServicePage.pageTitle)
    SelectServicePage.selectERS()
    SelectServicePage.btnContinue()

    And("the employer PAYE reference page is shown and I enter the PAYE reference")
    ERSEmployerPAYEReferencePage.verifyPageTitle(ERSEmployerPAYEReferencePage.pageTitle)
    ERSEmployerPAYEReferencePage.enterPAYEReference("123/AB12345")
    ERSEmployerPAYEReferencePage.btnContinue()

    And("the Accounts Office reference page is shown and I enter the reference")
    ERSAccountsOfficeReferencePage.verifyPageTitle(ERSAccountsOfficeReferencePage.pageTitle)
    ERSAccountsOfficeReferencePage.enterAccountsOfficeReference("123PA 0012 3456")
    ERSAccountsOfficeReferencePage.btnContinue()

    And("the check your answers page is shown and click Add Request")
    ERSCheckYourAnswersPage.verifyPageTitle(ERSCheckYourAnswersPage.pageTitle)
    ERSCheckYourAnswersPage.btnAddRequest()

    Then("the successfully unsubmitted request page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(UnsubmittedRequestsPage.pageTitle)
  }
  /*
  Scenario(
    "Agent can view unsubmitted requests",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent)

    When("the user selects Unsubmitted requests")
    HomePage.clickLink(HomePage.unsubmittedRequests)

    Then("the Unsubmitted requests page is shown")
    UnsubmittedRequestsPage.verifyPageTitle(
      UnsubmittedRequestsPage.pageTitle
    )
  }

  Scenario(
    "Agent can view requests waiting for an authorisation code",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent)

    When("the user selects Waiting for an authorisation code")
    HomePage.clickLink(HomePage.pendingRequests)

    Then("the Pending requests page is shown")
    PendingRequestsPage.verifyPageTitle(
      PendingRequestsPage.pageTitle
    )
  }

  Scenario(
    "Agent can change their details",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent)

    When("the user selects Change your details")
    HomePage.clickLink(HomePage.changeDetails)

    Then("the Change your details page is shown")
    ChangeYourDetailsPage.verifyPageTitle(
      ChangeYourDetailsPage.pageTitle
    )
  }

  Scenario(
    "Agent can change their password",
    e2eJourney
  ) {

    Given("the user is logged in through the AuthWizard page")
    AuthWizard.login(HASDIRECT, Agent)

    When("the user selects Change your password")
    HomePage.clickLink(HomePage.changePassword)

    Then("the Change your password page is shown")
    ChangeYourPasswordPage.verifyPageTitle(
      ChangeYourPasswordPage.pageTitle
    )
  }

  Scenario(
    "Manage your team is shown",
    e2eJourney
  ) {

    Given("the user is on the Authorise a client page")
    AuthWizard.login(HASDIRECT, Agent)

    When("the user selects Manage your team")
    HomePage.clickLink(HomePage.manageTeam)

    Then("the Manage your team page is shown")
    ManageYourTeamPage.verifyPageTitle(
      HomePage.pageTitle
    )
  }

  Scenario(
    "Manage your team's access link is shown",
    e2eJourney
  ) {

    Given("the user is on the Authorise a client page")
    AuthWizard.login(HASDIRECT, Agent)

    When("the user selected Manage your team's access")
    HomePage.clickLink(HomePage.manageTeamAccess)

    Then("the Manage your team's access page is shown")
    ManageTeamAccessPage.verifyPageTitle(
      ManageTeamAccessPage.pageTitle
    )
  }
   */
}
