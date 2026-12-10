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

import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.util.TestDataConstants.serviceName

object BeforeYouStart extends BasePage {

  override def pageUrl: String = "/securities-transfer-charge/sh03/agent/before-you-start"

  // placeholder yet to finalize the title
  val pageTitles: Seq[String] = Seq(
    "Before you start - Share buyback (SH03)" + serviceName,
    "Before you start" + serviceName,
    "Before you start - Tell us about a securities transfer - Securities Transfers Charge - GOV.UK"
  )

  def clickOnContinue(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    continue()
  }
}
