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

import base.SpecBase
import generators.ModelGenerators
import models.SpiritType
import models.checkAndSubmit.AdrTypeOfSpirit.*
import org.scalatest.matchers.should.Matchers.should
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}

class AdrTypeOfSpiritSpec extends SpecBase with MockitoSugar with ScalaCheckPropertyChecks with ModelGenerators {

  "AdrTypeOfSpirit Enum" - {

    " must contain the correct values" in {
      AdrTypeOfSpirit.values should contain theSameElementsInOrderAs Seq(
        Malt,
        Grain,
        NeutralAgricultural,
        NeutralIndustrial,
        Beer,
        CiderOrPerry,
        WineOrMadeWine,
        Other
      )
    }

    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.Malt)                mustEqual JsString("Malt")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.Grain)               mustEqual JsString("Grain")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.NeutralAgricultural) mustEqual JsString("NeutralAgricultural")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.NeutralIndustrial)   mustEqual JsString("NeutralIndustrial")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.Beer)                mustEqual JsString("Beer")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.CiderOrPerry)        mustEqual JsString("CiderOrPerry")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.WineOrMadeWine)      mustEqual JsString("WineOrMadeWine")
        Json.toJson[AdrTypeOfSpirit](AdrTypeOfSpirit.Other)               mustEqual JsString("Other")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("Malt").as[AdrTypeOfSpirit]                mustEqual AdrTypeOfSpirit.Malt
        JsString("Grain").as[AdrTypeOfSpirit]               mustEqual AdrTypeOfSpirit.Grain
        JsString("NeutralAgricultural").as[AdrTypeOfSpirit] mustEqual AdrTypeOfSpirit.NeutralAgricultural
        JsString("NeutralIndustrial").as[AdrTypeOfSpirit]   mustEqual AdrTypeOfSpirit.NeutralIndustrial
        JsString("Beer").as[AdrTypeOfSpirit]                mustEqual AdrTypeOfSpirit.Beer
        JsString("CiderOrPerry").as[AdrTypeOfSpirit]        mustEqual AdrTypeOfSpirit.CiderOrPerry
        JsString("WineOrMadeWine").as[AdrTypeOfSpirit]      mustEqual AdrTypeOfSpirit.WineOrMadeWine
        JsString("Other").as[AdrTypeOfSpirit]               mustEqual AdrTypeOfSpirit.Other
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[AdrTypeOfSpirit] mustEqual JsError("Invalid AdrTypeOfSpirit")
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[AdrTypeOfSpirit](JsBoolean(true))
        result mustBe a[JsError]
      }
    }

    "fromSpiritsType" - {
      "must translate SpiritTypes to the correct AdrTypeOfSprit" in {
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.Maltspirits)             mustEqual AdrTypeOfSpirit.Malt
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.Grainspirits)            mustEqual AdrTypeOfSpirit.Grain
        AdrTypeOfSpirit.fromSpiritsType(
          SpiritType.NeutralAgriculturalOrigin
        )                                                                   mustEqual AdrTypeOfSpirit.NeutralAgricultural
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.NeutralIndustrialOrigin) mustEqual AdrTypeOfSpirit.NeutralIndustrial
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.Beer)                    mustEqual AdrTypeOfSpirit.Beer
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.CiderOrPerry)            mustEqual AdrTypeOfSpirit.CiderOrPerry
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.WineOrMadeWine)          mustEqual AdrTypeOfSpirit.WineOrMadeWine
        AdrTypeOfSpirit.fromSpiritsType(SpiritType.Other)                   mustEqual AdrTypeOfSpirit.Other
      }
    }
  }
}
