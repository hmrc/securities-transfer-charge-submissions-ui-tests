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

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.util.TestDataConstants.serviceName

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

object CheckYourAnswersPage extends BasePage {

  override def pageUrl: String = "/securities-transfer-charge/stf/check-your-answers"

  // placeholder yet to finalize the title
  val pageTitles: Seq[String] = Seq(
    "Check your answers" + serviceName,
    "Check your answers - Securities Transfer (STF)" + serviceName,
    "Check your answers - Share buyback (SH03)" + serviceName
  )

  // Test data values
  private val currencyPattern                  = "£\\s*([0-9,]+(?:\\.[0-9]{1,2})?)".r
  private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ENGLISH)

  private def parseCurrency(text: String): BigDecimal =
    currencyPattern
      .findFirstMatchIn(text)
      .map(_.group(1))
      .map(s => BigDecimal(s.replace(",", "")))
      .getOrElse(throw new AssertionError(s"Could not parse currency from '$text'"))

  var consideration: BigDecimal         = BigDecimal(0)
  var marketValue: BigDecimal           = BigDecimal(0)
  var nominalValue: BigDecimal          = BigDecimal(0)
  var taxRate: Double                   = 0.005
  var reliefMultiplier: Double          = 1
  var expectedPaymentDueDate: LocalDate = _

  def setTestData(
    considerationBD: BigDecimal = 0.00,
    marketValueBD: BigDecimal = 0.00,
    nominalValueBD: BigDecimal = 0.00,
    taxRateD: Double = 0.005,
    reliefMultD: Double = 1.0,
    expectedPaymentDateOpt: Option[LocalDate] = None
  ): Unit = {
    consideration = considerationBD
    marketValue = marketValueBD
    nominalValue = nominalValueBD
    taxRate = taxRateD
    reliefMultiplier = reliefMultD
    expectedPaymentDateOpt.foreach(d => expectedPaymentDueDate = d)
  }

  def readTaxDueAmount(): BigDecimal = {
    val text = waitForVisibilityOfElement(By.xpath("//h2[contains(normalize-space(.), 'Tax due:')]")).getText
    logger.info(s"Tax due raw text: $text")
    parseCurrency(text)
  }

  def readPaymentDueText(): String = {
    val text = driver.findElement(By.xpath("//p[contains(., 'Payment due by')]/strong")).getText.trim
    logger.info(s"Payment due raw text: $text")
    text
  }

  def readPaymentDueDate(): LocalDate = LocalDate.parse(readPaymentDueText(), dateFormatter)

  /** Tax due = higher of consideration / market value x tax rate x relief multiplier, to 2dp. */
  def verifyTaxDue(): Unit = {
    logger.info(s"Consideration: $consideration, Market value: $marketValue")
    logger.info(s"Tax rate: $taxRate, Relief multiplier: $reliefMultiplier")
    val expectedTaxDue =
      (consideration.max(marketValue) * taxRate * reliefMultiplier).setScale(2, BigDecimal.RoundingMode.HALF_UP)
    verifyBulkTaxDue(expectedTaxDue)
  }

  def verifyBulkTaxDue(expectedTaxDue: BigDecimal): Unit = {
    val actualTaxDue = readTaxDueAmount()
    logger.info(s"Actual tax due: $actualTaxDue")
    logger.info(s"Expected tax due: $expectedTaxDue")
    assert(actualTaxDue == expectedTaxDue, s"Expected tax due $expectedTaxDue but found $actualTaxDue")
  }

  def verifyPaymentDue(): Unit =
    verifyBulkPaymentDue(expectedPaymentDueDate)

  def verifyBulkPaymentDue(expectedPaymentDueDate: LocalDate): Unit = {
    val actualPaymentDueDate = readPaymentDueDate()
    logger.info(s"Actual payment due date: $actualPaymentDueDate")
    logger.info(s"Expected payment due date: $expectedPaymentDueDate")
    assert(
      actualPaymentDueDate == expectedPaymentDueDate,
      s"Expected payment due date $expectedPaymentDueDate but found $actualPaymentDueDate"
    )
  }

  def verifyDues(): Unit = verifyAndContinue {
    verifyTaxDue()
    verifyPaymentDue()
  }

  def verifyBulkDues(taxDue: String, paymentDueDate: String): Unit = verifyAndContinue {
    verifyBulkTaxDue(parseCurrency(taxDue))
    verifyBulkPaymentDue(LocalDate.parse(paymentDueDate, dateFormatter))
  }

  private def verifyAndContinue(checks: => Unit): Unit = {
    verifyPageTitleIsOneOf(pageTitles)
    checks
    continue()
  }
}
