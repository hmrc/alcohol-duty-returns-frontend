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

package models

import generators.ModelGenerators
import models.SpiritType.*
import org.scalacheck.Gen
import play.api.test.Helpers.*
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.must.Matchers
import org.scalatest.OptionValues
import org.scalatest.matchers.should.Matchers.should
import org.scalatestplus.mockito.MockitoSugar.mock
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}
import uk.gov.hmrc.govukfrontend.views.Aliases.Text
import play.api.i18n.Messages
import uk.gov.hmrc.govukfrontend.views.viewmodels.content.Text
import viewmodels.govuk.all.CheckboxItemViewModel

class SpiritTypeSpec
    extends AnyFreeSpec
    with Matchers
    with ScalaCheckPropertyChecks
    with OptionValues
    with ModelGenerators {

  "SpiritType" - {

    " must contain the correct values" in {
      SpiritType.values should contain theSameElementsInOrderAs Seq(
        Maltspirits,
        Grainspirits,
        NeutralAgriculturalOrigin,
        NeutralIndustrialOrigin,
        Beer,
        WineOrMadeWine,
        CiderOrPerry,
        Other
      )
    }

    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[SpiritType](SpiritType.Maltspirits)               mustEqual JsString("maltSpirits")
        Json.toJson[SpiritType](SpiritType.Grainspirits)              mustEqual JsString("grainSpirits")
        Json.toJson[SpiritType](SpiritType.NeutralAgriculturalOrigin) mustEqual JsString("neutralAgriculturalOrigin")
        Json.toJson[SpiritType](SpiritType.NeutralIndustrialOrigin)   mustEqual JsString("neutralIndustrialOrigin")
        Json.toJson[SpiritType](SpiritType.Beer)                      mustEqual JsString("beer")
        Json.toJson[SpiritType](SpiritType.WineOrMadeWine)            mustEqual JsString("wineOrMadeWine")
        Json.toJson[SpiritType](SpiritType.CiderOrPerry)              mustEqual JsString("ciderOrPerry")
        Json.toJson[SpiritType](SpiritType.Other)                     mustEqual JsString("other")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("maltSpirits").as[SpiritType]               mustEqual SpiritType.Maltspirits
        JsString("grainSpirits").as[SpiritType]              mustEqual SpiritType.Grainspirits
        JsString("neutralAgriculturalOrigin").as[SpiritType] mustEqual SpiritType.NeutralAgriculturalOrigin
        JsString("neutralIndustrialOrigin").as[SpiritType]   mustEqual SpiritType.NeutralIndustrialOrigin
        JsString("beer").as[SpiritType]                      mustEqual SpiritType.Beer
        JsString("ciderOrPerry").as[SpiritType]              mustEqual SpiritType.CiderOrPerry
        JsString("wineOrMadeWine").as[SpiritType]            mustEqual SpiritType.WineOrMadeWine
        JsString("other").as[SpiritType]                     mustEqual SpiritType.Other
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[SpiritType] mustEqual JsError("error.invalid")
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[SpiritType](JsBoolean(true))
        result mustBe a[JsError]
      }
    }

    "checkboxItems must" - {
      "build a checkbox item for every value in order" in {

        val mockMessages = mock[Messages]

        val gen = Gen.oneOf(SpiritType.values.toIndexedSeq.zipWithIndex)

        forAll(gen) { case (spiritType, index) =>
          CheckboxItemViewModel(
            content = Text(mockMessages(s"spiritType.${value.toString}")),
            fieldId = "value",
            index = index,
            value = spiritType.toString
          )
        }
      }
    }
  }
}
