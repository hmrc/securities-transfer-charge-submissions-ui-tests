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

package uk.gov.hmrc.ui.util

object TestDataConstants {

  // ==== Auth

  // -- Affinity Group
  final val affinityIndividual: String   = "Individual"
  final val affinityOrganisation: String = "Organisation"
  final val affinityAgent: String        = "Agent"

  // -- Types
  final val stf: String  = "STF"
  final val sh03: String = "SH03"

  // -- Enrolment
  final val enrolmentsEnrolmentKey: String              = "HMRC-STC-ORG"
  final val enrolmentsIdentifierName: String            = "STCID"
  final val enrolmentsIdentifierValue: String           = "XASTC0000000009"
  final val enrolmentsIdentifierNinoValue: String       = "AB123456C"
  final val enrolmentsIdentifierGivenNameValue: String  = "TEST GIVEN NAME"
  final val enrolmentsIdentifierFamilyNameValue: String = "TEST FAMILY NAME "

  // ==== Test data
  // -- Common
  final val serviceName: String      = " - Tell us about a security transfer - GOV.UK"
  final val serviceName1: String     = " - Report and pay for a securities transfer - GOV.UK"
  final val ukCountry: String        = "United Kingdom"
  final val nonUkCountry: String     = "India"
  final val CannotSubmitForm: String = "You cannot submit this form"
  final val addressLine1: String     = "A1"
  final val nonUkPostCode: String    = "123456"
  final val CRRelief: String         = "Transfers to Charities etc exemption"
  final val IRRelief: String         = "Intermediaries Relief"
  final val validCRN: String         = "SN898989"

  // -- Local
  final val ukPostCode: String = "ZZ11ZZ"

  // -- QA
  final val ukPostCodeQA: String = "NE32 5JU"
}
