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

package uk.gov.hmrc.ui.pages.OAA

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage

object SelectServicePage extends BasePage {

  override def pageUrl: String =
    "http://localhost:20110/online-agent-authorisations-frontend/agent-authorisation/request-authorisation/select-service"

  def pageUrlNoVendor: String =
    "http://localhost:20110/online-agent-authorisations-frontend/agent-authorisation/request-authorisation/select-service"

  override def pageTitle: String =
    "Which service do you want your client to authorise you for? - Online Agent Authorisation - GOV.UK"

  def selectSelfAssessment(): Unit =
    radioButton("input[name='value'][value='SA']")

  def selectPAYE(): Unit =
    radioButton("input[name='value'][value='PAYE']")

  def selectCIS(): Unit =
    radioButton("input[name='value'][value='CIS']")

  def selectERS(): Unit =
    radioButton("input[name='value'][value='PAYERS']")

  def btnContinue(): Unit =
    click(By.cssSelector("button.govuk-button[type='submit']"))
}
