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
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.pages.Common.SubmissionCompletePage.{assert, driver}
import uk.gov.hmrc.ui.pages.Common.SubmissionsPage.{verifyPageTitleIsOneOf, viewRecentSubmissions}
import uk.gov.hmrc.ui.util.TestDataConstants.serviceName1

object SubmissionsPage extends BasePage {

  override def pageUrl: String = "/securities-transfer-charge/submissions#drafts"

  // placeholder yet to finalize the title
  val pageTitles: Seq[String] = Seq(
    "Submissions" + serviceName1
  )

  def verifyDues(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    continue()
  }

  def ClickOnRecentSubmissions(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    viewRecentSubmissions()
  }

  def clickViewDrafts(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    viewDrafts()
  }

  def validateDeleteBannerMessage(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)

    val banner = driver.findElement(
      By.cssSelector(".govuk-notification-banner--success")
    )

    assert(
      banner.isDisplayed,
      "Success notification banner is not displayed"
    )

    val actualText = banner
      .findElement(By.cssSelector(".govuk-notification-banner__heading"))
      .getText
      .trim

    val expectedPattern = """Draft submission STC-\d+ has been deleted\.""".r

    assert(
      expectedPattern.matches(actualText),
      s"Expected deletion confirmation message matching '$expectedPattern' but found '$actualText'"
    )
  }
}
