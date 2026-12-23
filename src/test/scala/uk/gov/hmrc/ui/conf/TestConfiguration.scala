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

package uk.gov.hmrc.ui.conf

import com.typesafe.config.{Config, ConfigFactory}

/** Single source of truth for environment and URLs. Every value comes from application.conf; `-Denvironment=<env>`
  * selects the block, and anything an environment block doesn't define falls back to `local`.
  */
object TestConfiguration {

  val config: Config    = ConfigFactory.load()
  val env: String       = config.getString("environment").toLowerCase
  val isLocal: Boolean  = env == "local"
  val envConfig: Config = config.getConfig(env).withFallback(config.getConfig("local"))

  val submissionsService: String   = "securities-transfer-charge-submissions"
  val authLoginStubService: String = "auth-login-stub"

  def environmentHost: String = envConfig.getString("services.host")

  def servicePort(service: String): String = envConfig.getString(s"services.$service.port")

  def serviceRoute(service: String): String = envConfig.getString(s"services.$service.productionRoute")

  /** Host for a service: `host:port` locally, the shared environment host everywhere else. */
  def baseUrl(service: String): String =
    if (isLocal) s"$environmentHost:${servicePort(service)}" else environmentHost

  /** Base URL plus the service's configured `productionRoute`. */
  def url(service: String): String = s"${baseUrl(service)}${serviceRoute(service)}"

  /** Absolute URL for a path on the submissions frontend, e.g. a page object's `pageUrl`. */
  def fullUrl(path: String): String = s"${baseUrl(submissionsService)}$path"

  /** auth-login-stub sign-in page that redirects to `continuePath` (absolute locally, relative elsewhere). */
  def authLoginUrl(continuePath: String): String = {
    val continueUrl = if (isLocal) fullUrl(continuePath) else continuePath
    s"${url(authLoginStubService)}?continue=$continueUrl"
  }
}
