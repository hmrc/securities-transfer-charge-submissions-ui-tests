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

package uk.gov.hmrc.ui.pages.Sh03

import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.pages.Common.AddAReference.{input, saveAndReturnToDashboard}
import uk.gov.hmrc.ui.util.TestDataConstants.serviceName
import uk.gov.hmrc.ui.util.TestDataGenerator.generateRandomString

object CompanyDetails extends BasePage {

  override def pageUrl: String = "/securities-transfer-charge/sh03/agent/company-details"

  sealed trait ConfirmationOption {
    def selector: String
  }

  case object Yes extends ConfirmationOption {
    override val selector = "#isPlc"
  }

  case object No extends ConfirmationOption {
    override val selector = "#isPlc-no"
  }

  val pageTitles: Seq[String] = Seq(
    "Company details - Share buyback (SH03)" + serviceName
  )

  def enterValues(option: ConfirmationOption = Yes, check: Boolean = true): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    input(Locators.txtCompanyName, generateRandomString(10))
    input(Locators.txtCompanyRegistrationNumber, generateRandomString(8))
    if (check)
      radioButton(option.selector)
    saveAndContinue()
  }

  def enterValuesAndClickSaveAndReturnToDashboard(option: ConfirmationOption = Yes, check: Boolean = true): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    input(Locators.txtCompanyName, generateRandomString(10))
    input(Locators.txtCompanyRegistrationNumber, generateRandomString(8))
    if (check)
      radioButton(option.selector)
    saveAndReturnToDashboard()
  }
}
