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

import uk.gov.hmrc.ui.pages.Bulk.*
import uk.gov.hmrc.ui.pages.Bulk.UploadFileTransfersPage.FileName
import uk.gov.hmrc.ui.pages.Common.AboutYourSecuritiesTransfersPage.More
import uk.gov.hmrc.ui.pages.Common.{AboutYourSecuritiesTransfersPage, BeforeYouStart, SubmissionsDashboardPage}
import uk.gov.hmrc.ui.pages.Single.CheckYourAnswersPage
import uk.gov.hmrc.ui.tags.{QAOnly, Smoke}
import uk.gov.hmrc.ui.util.TestDataConstants.affinityIndividual

class S4SubmissionsIndividualBulkSpec extends BaseSpec {

  Feature("STC Bulk Submission Individual Journeys") {

    Scenario("Bulk submission of a user as an Individual - one valid row", Smoke) {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.Filled)

      Then("User verifies check your answers for details entered")
      CheckYourAnswersPage.verifyBulkDues("£75.00", "31 January 2026")
    }

    Scenario("Bulk submission of a user as an Individual - less than 25 errors or fewer") {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.ErrorList)

      Then("User verifies check your answers for details entered")
      BulkErrorPage.verifyErrors()
    }

    Scenario("Bulk submission of a user as an Individual - more than 25 errors") {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.ManyErrors)

      Then("User verifies check your answers for details entered")
      BulkErrorListPage.verifyErrors()
    }

    Scenario("Bulk submission of a user as an Individual - wrong file format", QAOnly) {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.Formatting)

      Then("User verifies check your answers for details entered")
      BulkErrorTypePage.verifyError()
    }

    Scenario("Bulk submission of a user as an Individual - Empty File") {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.Empty)

      Then("User verifies check your answers for details entered")
      BulkErrorEmptyPage.verifyError()
    }

    Scenario("Bulk submission of a user as an Individual - Empty Row") {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.EmptyRow)

      Then("User verifies check your answers for details entered")
      BulkErrorEmptyPage.verifyError()
    }

    Scenario("Bulk submission of a user as an Individual - Password protected file", QAOnly) {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.PasswordProtected)

      Then("User verifies check your answers for details entered")
      BulkErrorPasswordPage.verifyError()
    }

    Scenario("Bulk submission of a user as an Individual - Error Template file") {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.Template)

      Then("User verifies check your answers for details entered")
      BulkErrorTemplatePage.verifyError()
    }

    Scenario("Bulk submission of a user as an Individual - Too Many rows") {
      Given("User enters login using the Authority Wizard page")
      login(affinityIndividual)

      When("User navigates to Submissions start page")
      SubmissionsDashboardPage.createNewSubmissionInd()
      BeforeYouStart.clickOnContinue()
      AboutYourSecuritiesTransfersPage.selectOneOrMore(More)
      HowUseTemplateTransfersPage.selectContinue()

      And("User uploads a file")
      uploadBulkFile(affinityIndividual, FileName.MoreThanMaxRows)

      Then("User verifies check your answers for details entered")
      BulkErrorRowsPage.verifyError()
    }
  }
}
