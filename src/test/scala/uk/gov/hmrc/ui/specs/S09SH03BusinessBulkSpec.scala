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
import uk.gov.hmrc.ui.pages.Bulk.*
import uk.gov.hmrc.ui.pages.Bulk.UploadFileTransfersPage.*
import uk.gov.hmrc.ui.pages.Common.AboutYourSecuritiesTransfersPage.More
import uk.gov.hmrc.ui.pages.Common.{AboutYourSecuritiesTransfersPage, AreYouSureDeleteDraftPage, AuthWizard, BeforeYouStart, DraftOfSubmissionPage, SubmissionsDashboardPage, SubmissionsPage}
import uk.gov.hmrc.ui.pages.Sh03.RolePurchasingCompany.{NotProvided, UKSocietas}
import uk.gov.hmrc.ui.pages.Sh03.{CompanyDetails, RolePurchasingCompany, YouCannotSubmitThisForm}
import uk.gov.hmrc.ui.pages.Single.CheckYourAnswersPage
import uk.gov.hmrc.ui.tags.{QAOnly, Smoke}
import uk.gov.hmrc.ui.util.TestDataConstants.{CannotSubmitForm, affinityOrganisation, enrolmentsIdentifierValue, sh03}

class S09SH03BusinessBulkSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {

  Feature("STC Bulk SH03 Business Journeys") {

    Scenario("Bulk SH03 of a user as an Organisation - one valid row", Smoke) {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.Filled, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()
      RolePurchasingCompany.select()

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyBulkDues("£100.00", "31 January 2026")
    }

    Scenario("Bulk SH03 of a user as an Organisation - UKSocietas") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.Filled, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()
      RolePurchasingCompany.select(UKSocietas)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyBulkDues("£100.00", "31 January 2026")
    }

    Scenario("Bulk SH03 of a user as an Organisation - Not Provided") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.Filled, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()
      RolePurchasingCompany.select(NotProvided)

      Then("User verifies check your answers for details entered")
      YouCannotSubmitThisForm.verify(CannotSubmitForm)
    }

    Scenario("Bulk SH03 of a user as an Business - less than 25 errors or fewer") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.ErrorList, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorPage.verifyErrors()
    }

    Scenario("Bulk SH03 of a user as an Business - more than 25 errors") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.ManyErrors, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
//      BulkErrorListPage.verifyErrors()
    }

    Scenario("Bulk SH03 of a user as an Business - wrong file format", QAOnly) {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.Formatting, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorTypePage.verifyError()
    }

    Scenario("Bulk SH03 of a user as an Business - Empty File") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.Empty, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorEmptyPage.verifyError()
    }

    Scenario("Bulk SH03 of a user as an Business - Empty Row") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.EmptyRow, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorEmptyPage.verifyError()
    }

    Scenario("Bulk SH03 of a user as an Business - Password protected file", QAOnly) {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.PasswordProtected, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorPasswordPage.verifyError()
    }

    Scenario("Bulk SH03 of a user as an Business - Error Template file") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.Template, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorTemplatePage.verifyError()
    }

    Scenario("Bulk SH03 of a user as an Business - Too Many rows") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValues(CompanyDetails.Yes, false)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      UploadFileTransfersPage.chooseFile(affinityOrganisation, FileName.MoreThanMaxRows, sh03)
      UploadFileTransfersPage.selectUpload()
      WeAreCheckingYourFilePage.verify()

      Then("User verifies check your answers for details entered")
      BulkErrorRowsPage.verifyError()
    }

    Scenario("Bulk SH03 of a user as an Organisation draft - one valid row") {
      Given("User enters login using the Authority Wizard page")
      AuthWizard.loginAs(affinityOrganisation, enrolmentsIdentifierValue)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSh03()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      CompanyDetails.enterValuesAndClickSaveAndReturnToDashboard(CompanyDetails.Yes, false)
      SubmissionsDashboardPage.ClickOnDrafts()
      SubmissionsPage.viewDrafts()
      DraftOfSubmissionPage.clickOnDeleteDraft()
      AreYouSureDeleteDraftPage.clickOnYes()
      SubmissionsPage.validateDeleteBannerMessage()
    }
  }
}
