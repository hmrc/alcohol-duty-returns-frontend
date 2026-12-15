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

package models.adjustment

import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}

enum AdjustmentTypes:
  case Spoilt, Underdeclaration, Overdeclaration, RepackagedDraughtProducts, Drawback

object AdjustmentTypes {
  given format: Format[AdjustmentTypes] = new Format[AdjustmentTypes] {
    def reads(json: JsValue): JsResult[AdjustmentTypes] = json match {
      case JsString("Underdeclaration")          => JsSuccess(Underdeclaration)
      case JsString("Overdeclaration")           => JsSuccess(Overdeclaration)
      case JsString("Spoilt")                    => JsSuccess(Spoilt)
      case JsString("RepackagedDraughtProducts") => JsSuccess(RepackagedDraughtProducts)
      case JsString("Drawback")                  => JsSuccess(Drawback)
      case _                                     => JsError("Invalid AdjustmentTypes")
    }

    def writes(adjustmentTypes: AdjustmentTypes): JsValue = JsString(adjustmentTypes.toString)
  }

  def fromAdjustmentType(adjustmentType: AdjustmentType): AdjustmentTypes =
    adjustmentType match {
      case AdjustmentType.Underdeclaration          => Underdeclaration
      case AdjustmentType.Overdeclaration           => Overdeclaration
      case AdjustmentType.Spoilt                    => Spoilt
      case AdjustmentType.RepackagedDraughtProducts => RepackagedDraughtProducts
      case AdjustmentType.Drawback                  => Drawback
    }

}
