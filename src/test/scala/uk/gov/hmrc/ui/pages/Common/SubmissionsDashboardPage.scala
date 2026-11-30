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

object SubmissionsDashboardPage extends BasePage {

  override def pageUrl: String = "/securities-transfer-charge/dashboard"

  val pageTitles: Seq[String] = Seq(
    "Dashboard" + serviceName
  )

  def createNewSubmissionInd(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    continueStfInd()
  }

  def createNewSubmissionOrgAndAgent(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    continueStfOrgAndAgent()
  }

  def createNewSh03(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    continueSho3()
  }

  def ClickOnDrafts(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    selectDrafts()
  }

  def ClickOnAllRecentSubmissions(): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    selectAllRecentSubmissions()
  }
}
