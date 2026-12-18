/*
 * Copyright 2026 HM Revenue & Customs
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

import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.verbs.ShouldVerb
import org.scalatest.{BeforeAndAfterAll, BeforeAndAfterEach, GivenWhenThen}
import uk.gov.hmrc.selenium.webdriver.{Browser, ScreenshotOnFailure}
import uk.gov.hmrc.ui.pages.Common.*
import uk.gov.hmrc.ui.pages.Sh03.*
import uk.gov.hmrc.ui.pages.Sh03.RolePurchasingCompany.*
import uk.gov.hmrc.ui.pages.Sh03.SharePurchase.ToPlaceIntoTreasury
import uk.gov.hmrc.ui.pages.Single.*
import uk.gov.hmrc.ui.tags.Smoke
import uk.gov.hmrc.ui.util.TestDataConstants.*

class S7SH03BusinessSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {

  Feature("SH03 Business Journeys") {
    Scenario("Submission of a user as a Business", Smoke) {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues()
      SharePurchase.select()
      TreasuryShares.select()
      ConnectedPersonsPage.select(ConnectedPersonsPage.Yes)
      ApplyingForReliefPage.select(ApplyingForReliefPage.Yes)
      ReliefApplyingForPage.enterRelief(CRRelief)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      TotalMarketValuePage.enterValues()
      MaximumAmountShares.enterMaxValue()
      MinimumAmountShares.enterMinValue()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select()

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - No Treasury shares") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues(CompanyDetails.No)
      SharePurchase.select(ToPlaceIntoTreasury)
      ConnectedPersonsPage.select(ConnectedPersonsPage.Yes)
      ApplyingForReliefPage.select(ApplyingForReliefPage.No)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      TotalMarketValuePage.enterValues()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(Secretary)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - To place into treasury") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues()
      SharePurchase.select()
      TreasuryShares.select(TreasuryShares.No)
      ConnectedPersonsPage.select(ConnectedPersonsPage.No)
      ApplyingForReliefPage.select(ApplyingForReliefPage.Yes)
      ReliefApplyingForPage.enterRelief(IRRelief)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      MaximumAmountShares.enterMaxValue()
      MinimumAmountShares.enterMinValue()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(PersonAuthorised)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - No PLC") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues(CompanyDetails.No)
      SharePurchase.select(ToPlaceIntoTreasury)
      ConnectedPersonsPage.select(ConnectedPersonsPage.No)
      ApplyingForReliefPage.select(ApplyingForReliefPage.No)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(Administrator)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - Receiver") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues()
      SharePurchase.select()
      TreasuryShares.select()
      ConnectedPersonsPage.select(ConnectedPersonsPage.Yes)
      ApplyingForReliefPage.select(ApplyingForReliefPage.Yes)
      ReliefApplyingForPage.enterRelief(CRRelief)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      TotalMarketValuePage.enterValues()
      MaximumAmountShares.enterMaxValue()
      MinimumAmountShares.enterMinValue()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(Receiver)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - Receiver manager") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues(CompanyDetails.No)
      SharePurchase.select(ToPlaceIntoTreasury)
      ConnectedPersonsPage.select(ConnectedPersonsPage.Yes)
      ApplyingForReliefPage.select(ApplyingForReliefPage.No)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      TotalMarketValuePage.enterValues()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(ReceiverManager)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - CIC Manager") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues()
      SharePurchase.select()
      TreasuryShares.select(TreasuryShares.No)
      ConnectedPersonsPage.select(ConnectedPersonsPage.No)
      ApplyingForReliefPage.select(ApplyingForReliefPage.Yes)
      ReliefApplyingForPage.enterRelief(IRRelief)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      MaximumAmountShares.enterMaxValue()
      MinimumAmountShares.enterMinValue()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(CICManager)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - UKSocietas") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues(CompanyDetails.No)
      SharePurchase.select(ToPlaceIntoTreasury)
      ConnectedPersonsPage.select(ConnectedPersonsPage.No)
      ApplyingForReliefPage.select(ApplyingForReliefPage.No)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(UKSocietas)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyDues()
      SubmissionConfirmationPage.verifyDues()
    }

    Scenario("Submission of a user as a Business - Not Provided") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to SH03 start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore()

      And("User selects and enters transfer details")
      CompanyDetails.enterValues()
      SharePurchase.select()
      TreasuryShares.select()
      ConnectedPersonsPage.select(ConnectedPersonsPage.Yes)
      ApplyingForReliefPage.select(ApplyingForReliefPage.Yes)
      ReliefApplyingForPage.enterRelief(CRRelief)
      TransferDetailsPage.enterValues(withNominalValue = true)
      HowMuchPaidPage.enterValues()
      TotalMarketValuePage.enterValues()
      MaximumAmountShares.enterMaxValue()
      MinimumAmountShares.enterMinValue()
      BuyDatePage.enterDate()
      RolePurchasingCompany.select(NotProvided)

      Then("User verifies check your answers for details entered")
      YouCannotSubmitThisForm.verify(CannotSubmitForm)
    }
  }

  Scenario("Submission of a user as a Business draft") {
    Given("User enters login using the Authority Wizard page")
    AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

    When("User navigates to SH03 start page")
    SubmissionsDashboardPage.createNewSh03()
    BeforeYouStart.clickOnContinue()
    AboutYourSecuritiesTransfersPage.selectOneOrMore()
    CompanyDetails.enterValuesAndClickSaveAndReturnToDashboard()
    SubmissionsDashboardPage.ClickOnDrafts()
    SubmissionsPage.viewDrafts()
    DraftOfSubmissionPage.clickOnDeleteDraft()
    AreYouSureDeleteDraftPage.clickOnYes()
    SubmissionsPage.validateDeleteBannerMessage()
  }
}
