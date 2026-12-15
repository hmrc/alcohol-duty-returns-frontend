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

package models.checkAndSubmit

import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}

enum AdrDutySuspendedAlcoholRegime:
  case Beer, Cider, Wine, Spirits, OtherFermentedProduct

object AdrDutySuspendedAlcoholRegime {
  given format: Format[AdrDutySuspendedAlcoholRegime] = new Format[AdrDutySuspendedAlcoholRegime] {
    def reads(json: JsValue): JsResult[AdrDutySuspendedAlcoholRegime] = json match {
      case JsString("Beer")                  => JsSuccess(Beer)
      case JsString("Cider")                 => JsSuccess(Cider)
      case JsString("Wine")                  => JsSuccess(Wine)
      case JsString("Spirits")               => JsSuccess(Spirits)
      case JsString("OtherFermentedProduct") => JsSuccess(OtherFermentedProduct)
      case _                                 => JsError("Invalid AdrDutySuspendedAlcoholRegime")
    }

    override def writes(adrDutySuspendedAlcoholRegime: AdrDutySuspendedAlcoholRegime): JsValue = JsString(
      adrDutySuspendedAlcoholRegime.toString
    )
  }
}
