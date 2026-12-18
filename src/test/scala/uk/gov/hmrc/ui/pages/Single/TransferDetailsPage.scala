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

package uk.gov.hmrc.ui.pages.Single

import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.pages.Single.CheckYourAnswersPage.{consideration, marketValue, nominalValue}
import uk.gov.hmrc.ui.util.TestDataConstants.serviceName
import uk.gov.hmrc.ui.util.TestDataGenerator.{generateRandomAmount, generateRandomString, randomIntFromOne}

object TransferDetailsPage extends BasePage {

  override def pageUrl: String = "/securities-transfer-charge/stf/share-details"

  // placeholder yet to finalize the title
  val pageTitles: Seq[String] = Seq(
    "What are the details of this transfer? - Transfer details" + serviceName,
    "What are the details of this share purchase? - Share buyback (SH03)" + serviceName
  )

  def enterValues(connectedPersons: Boolean = true, withNominalValue: Boolean = false): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    input(Locators.txtNumberOfShares, randomIntFromOne(9))
    input(Locators.txtTypeOfShares, generateRandomString(9))

    if (withNominalValue) {
      nominalValue = generateRandomAmount(9)
      input(Locators.txtNominalValue, nominalValue.toString)
    } else {
      consideration = generateRandomAmount(9)
      input(Locators.txtAmountPaid, consideration.toString)
      if (connectedPersons) {
        marketValue = generateRandomAmount(9)
        input(Locators.txtMarketValue, marketValue.toString)
      }
    }

    continue()
  }
}
