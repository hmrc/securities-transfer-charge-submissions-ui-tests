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

package uk.gov.hmrc.ui.pages.Common

import org.openqa.selenium.By
import uk.gov.hmrc.ui.conf.TestConfiguration
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.util.TestDataConstants.*

object AuthWizard extends BasePage {

  override def pageUrl: String = TestConfiguration.url(TestConfiguration.authLoginStubService)

  private val affinityGroup: By             = By.id("affinityGroupSelect")
  private val enrolmentKey: By              = By.id("enrolment[0].name")
  private val identifierName: By            = By.id("input-0-0-name")
  private val identifierValue: By           = By.id("input-0-0-value")
  private val identifierNinoValue: By       = By.id("nino")
  private val identifierGivenNameValue: By  = By.id("itmp.givenName")
  private val identifierFamilyNameValue: By = By.id("itmp.familyName")
  private val btnSubmit: By                 = By.id("submit")

  def loginAs(userType: String, idValue: String): Unit = {
    navigateToPage(TestConfiguration.authLoginUrl(SubmissionsDashboardPage.pageUrl))
    driver.findElement(affinityGroup).sendKeys(userType)
    if (userType == affinityIndividual) {
      driver.findElement(identifierNinoValue).sendKeys(enrolmentsIdentifierNinoValue)
      driver.findElement(identifierGivenNameValue).sendKeys(enrolmentsIdentifierGivenNameValue)
      driver.findElement(identifierFamilyNameValue).sendKeys(enrolmentsIdentifierFamilyNameValue)
    }
    driver.findElement(enrolmentKey).sendKeys(enrolmentsEnrolmentKey)
    driver.findElement(identifierName).sendKeys(enrolmentsIdentifierName)
    driver.findElement(identifierValue).sendKeys(idValue)
    click(btnSubmit)
  }
}
