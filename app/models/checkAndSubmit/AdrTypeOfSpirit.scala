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

import models.SpiritType
import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}

enum AdrTypeOfSpirit:
  case Malt, Grain, NeutralAgricultural, NeutralIndustrial, Beer, CiderOrPerry, WineOrMadeWine, Other

object AdrTypeOfSpirit {
  given format: Format[AdrTypeOfSpirit] = new Format[AdrTypeOfSpirit] {
    def reads(json: JsValue): JsResult[AdrTypeOfSpirit] = json match {
      case JsString("Grain")               => JsSuccess(Grain)
      case JsString("Malt")                => JsSuccess(Malt)
      case JsString("NeutralAgricultural") => JsSuccess(NeutralAgricultural)
      case JsString("NeutralIndustrial")   => JsSuccess(NeutralIndustrial)
      case JsString("Beer")                => JsSuccess(Beer)
      case JsString("CiderOrPerry")        => JsSuccess(CiderOrPerry)
      case JsString("WineOrMadeWine")      => JsSuccess(WineOrMadeWine)
      case JsString("Other")               => JsSuccess(Other)
      case _                               => JsError("Invalid AdrTypeOfSpirit")
    }

    def writes(adrTypeOfSpirit: AdrTypeOfSpirit): JsValue = JsString(adrTypeOfSpirit.toString)
  }

  def fromSpiritsType(spiritsType: SpiritType): AdrTypeOfSpirit = spiritsType match {
    case SpiritType.Maltspirits               => Malt
    case SpiritType.Grainspirits              => Grain
    case SpiritType.NeutralAgriculturalOrigin => NeutralAgricultural
    case SpiritType.NeutralIndustrialOrigin   => NeutralIndustrial
    case SpiritType.Beer                      => Beer
    case SpiritType.CiderOrPerry              => CiderOrPerry
    case SpiritType.WineOrMadeWine            => WineOrMadeWine
    case SpiritType.Other                     => Other
  }
}
