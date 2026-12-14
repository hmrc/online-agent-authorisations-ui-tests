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

package uk.gov.hmrc.ui.pages.SA

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage
import uk.gov.hmrc.ui.pages.OAA.RequestAuthorisationPage.click

object UniqueTaxPayerReferencePage extends BasePage {

  override def pageUrl: String =
    "http://localhost:20110/online-agent-authorisations-frontend/agent-authorisation/request-authorisation/self-assessment/unique-taxpayer-reference"

  def pageUrlNoVendor: String =
    "http://localhost:20110/online-agent-authorisations-frontend/agent-authorisation/request-authorisation/self-assessment/unique-taxpayer-reference"

  override def pageTitle: String =
    "What is your client’s Unique Taxpayer Reference (UTR)? - Online Agent Authorisation - GOV.UK"

  def enterUTR(utr: String): Unit =
    input(By.id("value"), utr)

  def btnContinue(): Unit =
    click(By.cssSelector("button.govuk-button[type='submit']"))
}
