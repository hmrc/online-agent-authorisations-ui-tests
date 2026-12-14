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

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.AuthWizard.{click, sendKeys}
import uk.gov.hmrc.ui.util
import uk.gov.hmrc.ui.util.AgentService
import uk.gov.hmrc.ui.util.Env
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.Organisation
import uk.gov.hmrc.ui.util.Users.{LoginTypes, UserTypes}

import scala.annotation.unused

object AuthWizard extends BasePage {

  override def pageUrl: String = s"${Env.baseUrl}/auth-login-stub/gg-sign-in"

  override def pageTitle: String = "auth login stub"

  val url: String = s"${Env.baseUrl}/auth-login-stub/gg-sign-in"

  val redirectUrl: By     = By.id("redirectionUrl")
  val affinityGroup: By   = By.id("affinityGroupSelect")
  val confidenceLevel: By = By.id("confidenceLevel")
  val nino: By            = By.id("nino")
  val enrolmentKey: By    = By.id(s"enrolment[0].name") // Enrolment Key
  val enrolmentId: By     = By.name(s"enrolment[0].taxIdentifier[0].name") // Identifier Name
  val enrolmentValue: By  = By.name(s"enrolment[0].taxIdentifier[0].value") // Identifier Value
  val enrolmentKey2: By   = By.id(s"enrolment[1].name") // Enrolment Key
  val enrolmentId2: By    = By.name(s"enrolment[1].taxIdentifier[0].name")
  val enrolmentValue2: By = By.name(s"enrolment[1].taxIdentifier[0].value")
  val enrolmentKey3: By   = By.id(s"enrolment[2].name") // Enrolment Key
  val enrolmentId3: By    = By.name(s"enrolment[2].taxIdentifier[0].name")
  val enrolmentValue3: By = By.name(s"enrolment[2].taxIdentifier[0].value")
  val enrolmentKey4: By   = By.id(s"enrolment[3].name") // Enrolment Key
  val enrolmentId4: By    = By.name(s"enrolment[3].taxIdentifier[0].name")
  val enrolmentValue4: By = By.name(s"enrolment[3].taxIdentifier[0].value")
  val oAuthIdToken: By    = By.id("idToken")
  val addPreset: By       = By.id("add-ident-btn-0")
  val credId: By          = By.id("authorityId")
  val saPreset: By        = By.id("presets-dropdown")
  val btnSubmit: By       = By.id("submit")
  val btnAddEnrolment: By = By.id("add-ident-btn-0")

  def buildRedirectUrl(
    @unused loginType: LoginTypes,
    @unused userType: UserTypes
  ): String =
    if (
      Env.baseUrl.equals(
        s"http://localhost:9949/auth-login-stub/gg-sign-in?continue=http://localhost:20110/online-agent-authorisations-frontend/agent-authorisation"
      )
    ) s"http://localhost:20110/online-agent-authorisations-frontend/agent-authorisation"
    else s"/online-agent-authorisations-frontend/agent-authorisation"

  private def fillInputs(service: AgentService): Unit = {
    val (key, value) = AgentService.enrolmentsFor(service)

    populateField(affinityGroup, "Agent")
    populateField(enrolmentKey, key)
    populateField(enrolmentId, "IRAgentReference")
    populateField(enrolmentValue, value)
  }

  def login(
    loginType: LoginTypes,
    userType: UserTypes,
    service: AgentService
  ): Unit = {
    AuthWizard.navigateToPage(url)
    sendKeys(
      redirectUrl,
      buildRedirectUrl(loginType, userType)
    )
    fillInputs(service)
    click(btnSubmit)
  }

  private def populateField(locator: By, value: String): Unit =
    driver.findElement(locator).sendKeys(value)
}
