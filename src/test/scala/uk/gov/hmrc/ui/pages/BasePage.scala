/*
 * Copyright 2023 HM Revenue & Customs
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

package uk.gov.hmrc.ui.pages

import com.typesafe.scalalogging.LazyLogging
import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait, WebDriverWait}
import org.openqa.selenium.{By, JavascriptExecutor, TimeoutException, WebDriver, WebElement}
import org.scalatest.concurrent.Eventually
import org.scalatest.matchers.must.Matchers
import org.scalatest.time.{Millis, Span}
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.conf.TestConfiguration
import uk.gov.hmrc.ui.driver.BrowserDriver

import java.time.Duration
import scala.jdk.CollectionConverters._

trait BasePage extends PageObject with Eventually with Matchers with LazyLogging with BrowserDriver {

  /** Implicit wait */
  implicit def w: WebDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30))

  logger.info(
    s"Instantiating Browser: ${sys.props.getOrElse("browser", "'browser' System property not set. This is required")}"
  )

  /** Locator values */
  object Locators {
    val fileInput                    = "#file-input-input"
    val btnContinue                  = ".govuk-button"
    val btnContinueStfInd            = "//a[normalize-space()='Tell us about a securities transfer (STF)']"
    val btnContinueStfOrgAndAgent    = "(//a[normalize-space()='securities transfer (STF)'])[1]"
    val btnContinueSho3              = "//a[normalize-space()='share buyback (SH03)']"
    val btnReturn                    = ".govuk-button.govuk-button--secondary"
    val btnSaveAndReturn             = "button[name='save-and-return-button']"
    val btnUpload                    = "button[type='submit'].govuk-button"
    val lnkBack                      = "Back"
    val lnkBackToFileUpload          = "Back to file upload"
    val btnSubmit                    = ".govuk-button"
    val lnkHeader                    = ".govuk-header__link.govuk-header__service-name"
    val rdoYes                       = "#value_0"
    val rdoNo                        = "#value_1"
    val txtFileName                  = ".govuk-body"
    val txtBannerTitle               = "#govuk-notification-banner-title"
    val lnkRemoveFile                = "dd[class='govuk-summary-list__actions'] a[class='govuk-link']"
    val lnkViewDraftSubmissions      = "a[href='/securities-transfer-charge/submissions#drafts']"
    val lnkFirstViewDraftSubmissions = "a[href*='/securities-transfer-charge/draft-submission/']"
    val lnkViewRecentSubmissions1    = "a[href='/securities-transfer-charge/submissions#recent-submissions']"
    val lnkAllRecentSubmissions      = "a[href='/securities-transfer-charge/recent-submissions']"
    val lnkViewSubmissionDetails     = "a[href*='/securities-transfer-charge/submission-details/']"
    val txtValue: By                 = By.ById("value")
    val txtDate: By                  = By.ById("value.day")
    val txtMonth: By                 = By.ById("value.month")
    val txtYear: By                  = By.ById("value.year")
    val dropDownCountry: By          = By.ById("countryCode")
    val dropDownRelief: By           = By.ById("reliefs")
    val rdoFirstAddress: By          = By.cssSelector("label[for='addressId']")
    val txtEmailAddress: By          = By.cssSelector("#value")
    val txtContactNumber: By         = By.cssSelector("#value")
    val cbxConfirm                   = "#value_0"
    val txtHeader: By                = By.xpath("//h1")
    val lnkAddrManually              = By.ById("manualAddress")
    val lnkEditAddr                  = By.ById("editAddressLink")
    val txtPostCode: By              = By.ById("postcode")
    val txtSaPostCode: By            = By.ById("saPostcode")
    val txtAddress1: By              = By.ById("line1")
    val txtTown: By                  = By.ById("town")
    val txtAddressPostCode           = By.ById("postcode")
    val txtCompanyRegNumber          = By.ById("companyNumber")
    val txtCompanyRegistrationNumber = By.ById("companyRegistrationNumber")
    val txtUtr                       = By.ById("utr")
    val txtCtUtr                     = By.ById("ctutr")
    val txtSaUtr                     = By.ById("sa-utr")
    val txtBusinessName: By          = By.ById("businessName")
    val txtCRN: By                   = By.ById("crn")
    val txtNumberOfShares: By        = By.ById("numberOfShares")
    val txtTypeOfShares: By          = By.ById("typeOfShares")
    val txtNominalValue: By          = By.ById("nominalValue")
    val txtAmountPaid: By            = By.ById("amountPaid")
    val txtMarketValue: By           = By.ById("marketValue")
    val txtCompanyName: By           = By.ById("companyName")
    val txtUKSOrgan: By              = By.ById("uksOrgan")
    val banner                       = ".govuk-notification-banner"
    val successBanner: By            = By.cssSelector("h1.govuk-panel__title")
    val signOut                      = "Sign out"
  }

  def pageUrl: String
//  def pageTitle: String

  private def describeSelector(selector: By): String = selector match {
    case by: By.ByCssSelector => s"cssSelector '${by.toString}'"
    case by: By.ById          => s"id '${by.toString}'"
    case by: By.ByXPath       => s"xpath '${by.toString}'"
    case by: By.ByLinkText    => s"linkText '${by.toString}'"
    case _                    => selector.toString
  }

  private def pageContext: String = {
    val pageName = this.getClass.getSimpleName
    val url      =
      try getCurrentUrlInBrowser
      catch { case _: Throwable => "unknown-url" }
    val title    =
      try getPageTitle
      catch { case _: Throwable => "unknown-title" }
    s"page=$pageName, url=$url, title=$title"
  }

  private def pageSourcePreview: String = {
    val source =
      try driver.getPageSource
      catch { case _: Throwable => "<page source unavailable>" }
    if (source.length > 500) source.take(500) + "..." else source
  }

  /** Wait for visibility of an element */
  def waitForVisibilityOfElement(selector: By): WebElement =
    try w.until(ExpectedConditions.visibilityOfElementLocated(selector))
    catch {
      case e: TimeoutException =>
        throw new TimeoutException(
          s"Timed out waiting for visible element ${describeSelector(selector)} on $pageContext. Page source preview: $pageSourcePreview",
          e
        )
    }

  /** Generic input method */
  def input(selector: By, value: String): Unit = {
    val element = waitForVisibilityOfElement(selector)
    element.clear()
    element.sendKeys(value)
  }

  /** Method to input values into month and year fields */
  def inputMonthAndYear(monthSelector: By, yearSelector: By, monthValue: String, yearValue: String): Unit = {
    val monthElement = waitForVisibilityOfElement(monthSelector)
    monthElement.clear()
    monthElement.sendKeys(monthValue)

    val yearElement = waitForVisibilityOfElement(yearSelector)
    yearElement.clear()
    yearElement.sendKeys(yearValue)
  }

  /** Generic click method */
  override def click(selector: By): Unit = {
    val element = waitForVisibilityOfElement(selector)
    element.click()
  }

  /** Generic clear method */
  def clear(selector: By): Unit = {
    val element = waitForVisibilityOfElement(selector)
    element.clear()
  }

  /** Specific actions */
  def clickSubmitButton(): Unit =
    click(By.cssSelector(Locators.btnSubmit))

  def clickBackLink(): Unit =
    click(By.linkText(Locators.lnkBack))

  def clickBackToFileUpload(): Unit =
    click(By.linkText(Locators.lnkBackToFileUpload))

  def continue(): Unit =
    click(By.cssSelector(Locators.btnContinue))

  def continueStfInd(): Unit =
    click(By.xpath(Locators.btnContinueStfInd))

  def continueStfOrgAndAgent(): Unit =
    click(By.xpath(Locators.btnContinueStfOrgAndAgent))

  def continueSho3(): Unit =
    click(By.xpath(Locators.btnContinueSho3))

  def saveAndContinue(): Unit =
    click(By.cssSelector(Locators.btnContinue))

  def saveAndReturnToDashboard(): Unit =
    click(By.cssSelector(Locators.btnReturn))

  def deleteDraft(): Unit =
    click(By.cssSelector(Locators.btnReturn))

  def acceptAndContinue(): Unit =
    click(By.cssSelector(Locators.btnContinue))

  def header(): Unit =
    click(By.cssSelector(Locators.lnkHeader))

  def removeFile(): Unit =
    click(By.cssSelector(Locators.lnkRemoveFile))

  def selectDrafts(): Unit =
    click(By.cssSelector(Locators.lnkViewDraftSubmissions))

  def selectAllRecentSubmissions(): Unit =
    click(By.cssSelector(Locators.lnkAllRecentSubmissions))

  def viewDrafts(): Unit =
    w.until[WebElement](driver =>
      driver
        .findElements(By.cssSelector(Locators.lnkFirstViewDraftSubmissions))
        .asScala
        .find(_.isDisplayed)
        .orNull
    ).click()

  def viewRecentSubmissions(): Unit =
    w.until[WebElement](driver =>
      driver
        .findElements(By.cssSelector(Locators.lnkViewSubmissionDetails))
        .asScala
        .find(_.isDisplayed)
        .orNull
    ).click()

  def viewTransfer(): Unit =
    w.until[WebElement](driver =>
      driver
        .findElements(By.cssSelector(Locators.lnkViewSubmissionDetails))
        .asScala
        .find(_.isDisplayed)
        .orNull
    ).click()

  def uploadFile(filePath: String): Unit = {
    val js = driver.asInstanceOf[JavascriptExecutor]
    js.executeScript(
      "document.querySelector('#file-input-input').removeAttribute('hidden');" +
        "document.querySelector('#file-input-input').removeAttribute('aria-hidden');" +
        "document.querySelector('#file-input-input').style.display='block';"
    )
    driver.findElement(By.cssSelector(Locators.fileInput)).sendKeys(filePath)
  }
  def clickUploadButton(): Unit          =
    click(By.cssSelector(Locators.btnUpload))
  def clickSignOutLink(): Unit           =
    click(By.ByLinkText(Locators.signOut))

  /** Navigation methods */
  def navigateToPage(url: String): Unit = driver.navigate().to(url)
  def navigateTo(page: BasePage): Unit  = navigateToPage(TestConfiguration.fullUrl(page.pageUrl))
  def navigateBackToPage(): Unit        = driver.navigate().back()

  /** Page validation methods */
//  def isCurrentPage: Boolean         = pageTitle.startsWith(getPageTitle)
  def isCurrentUrl: Boolean          = getCurrentUrlInBrowser.contains(pageUrl)
  def getCurrentUrlInBrowser: String = driver.getCurrentUrl
  def getPageTitle: String           = driver.getTitle

  /** Wait for page to load */
  def waitForPage(): Unit =
    try fluentWait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("footer")))
    catch {
      case e: TimeoutException =>
        throw new TimeoutException(
          s"Timed out waiting for the page footer on $pageContext. Page source preview: $pageSourcePreview",
          e
        )
    }

  private def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(30))
    .pollingEvery(Duration.ofMillis(500))
    .ignoring(classOf[NoSuchElementException])

  /** Radio button interaction */
  def radioButton(optionalValue: String): Unit = {
    val element: WebElement    = driver.findElement(By.cssSelector(optionalValue))
    val ex: JavascriptExecutor = driver.asInstanceOf[JavascriptExecutor]
    ex.executeScript("arguments[0].click()", element)
    eventually(timeout(Span(200, Millis))) {}
  }

  /** Checkbox interaction */
  def checkbox(optionalValue: String, shouldSelect: Boolean): Unit = {
    val element: WebElement    = driver.findElement(By.cssSelector(optionalValue))
    val ex: JavascriptExecutor = driver.asInstanceOf[JavascriptExecutor]
    val isChecked: Boolean     = element.isSelected
    if (shouldSelect && !isChecked) {
      ex.executeScript("arguments[0].click()", element)
    } else if (!shouldSelect && isChecked) {
      ex.executeScript("arguments[0].click()", element)
    }
  }

  def clickLinkById(linkId: String): Unit =
    try {
      click(By.id(linkId))
      logger.info(s"Successfully clicked the link with ID: $linkId")
    } catch {
      case e: Exception =>
        logger.info(s"Failed to click the link with ID: $linkId. Error: ${e.getMessage}")
    }

  def verifyPageTitleIsOneOf(expectedTitles: Seq[String]): Unit = {
    logger.info(s"Expected page titles are: ${expectedTitles.mkString(", ")}")
    waitForPageTitleOneOf(expectedTitles)
    logger.info(s"Actual page title is: ${driver.getTitle}")
  }

  def verifyPageTitleMatches(expectedPattern: String): Unit = {
    logger.info(s"Expected page title pattern: $expectedPattern")

    val wait = new WebDriverWait(driver, Duration.ofSeconds(20))

    wait.until { driver =>
      expectedPattern.r.matches(driver.getTitle)
    }

    logger.info(s"Actual page title is: ${driver.getTitle}")
  }

  def waitForPageTitleOneOf(expectedTitles: Seq[String]): Unit =
    try fluentWait.until((driver: WebDriver) => expectedTitles.contains(driver.getTitle))
    catch {
      case e: TimeoutException =>
        throw new TimeoutException(
          s"Timed out waiting for page title to be one of ${expectedTitles.mkString("[", ", ", "]")} on $pageContext. Page source preview: $pageSourcePreview",
          e
        )
    }

  def verifyPageHeader(expectedHeader: String): Unit = {
    waitForVisibilityOfElement(Locators.txtHeader)
    val actualHeader = driver.findElement(Locators.txtHeader).getText
    assert(
      actualHeader == expectedHeader,
      s"Page header mismatch! Expected: $expectedHeader, Actual: $actualHeader"
    )
    logger.info("Actual page header is: " + driver.findElement(Locators.txtHeader).getText)
  }

  def waitForElementToBeClickable(selector: By): WebElement =
    try
      new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.elementToBeClickable(selector))
    catch {
      case e: TimeoutException =>
        throw new TimeoutException(
          s"Timed out waiting for clickable element ${describeSelector(selector)} on $pageContext. Page source preview: $pageSourcePreview",
          e
        )
    }

  def verifySuccessBannerMessage(successMessage: String): Unit = {

    // Banner element
    val bannerEle     = driver.findElement(By.cssSelector(Locators.banner))
    val bannerClasses = bannerEle.getAttribute("class")

    // Validate success class
    assert(
      bannerClasses.contains("govuk-notification-banner--success"),
      s"Expected success banner, but class was: $bannerClasses"
    )

    // Title text "Success"
    val title     = bannerEle.findElement(By.id("govuk-notification-banner-title"))
    val titleText = title.getText.trim
    assert(
      titleText == "Success",
      s"Expected title 'Success', but found: '$titleText'"
    )

    // Main heading
    val heading     = bannerEle.findElement(By.cssSelector(".govuk-notification-banner__heading"))
    val headingText = heading.getText.trim
    assert(
      headingText == successMessage,
      s"Unexpected banner heading: '$headingText'"
    )
  }

}
