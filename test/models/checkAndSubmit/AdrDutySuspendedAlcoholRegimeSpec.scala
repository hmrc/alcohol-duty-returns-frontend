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
import models.checkAndSubmit.AdrDutySuspendedAlcoholRegime.*
import org.scalatest.matchers.should.Matchers.should
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}

class AdrDutySuspendedAlcoholRegimeSpec
    extends SpecBase
    with MockitoSugar
    with ScalaCheckPropertyChecks
    with ModelGenerators {

  "AdrDutySuspendedAlcoholRegime Enum" - {

    " must contain the correct values" in {
      AdrDutySuspendedAlcoholRegime.values should contain theSameElementsInOrderAs Seq(
        Beer,
        Cider,
        Wine,
        Spirits,
        OtherFermentedProduct
      )
    }

    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[AdrDutySuspendedAlcoholRegime](AdrDutySuspendedAlcoholRegime.Beer)    mustEqual JsString("Beer")
        Json.toJson[AdrDutySuspendedAlcoholRegime](AdrDutySuspendedAlcoholRegime.Cider)   mustEqual JsString("Cider")
        Json.toJson[AdrDutySuspendedAlcoholRegime](AdrDutySuspendedAlcoholRegime.Wine)    mustEqual JsString("Wine")
        Json.toJson[AdrDutySuspendedAlcoholRegime](AdrDutySuspendedAlcoholRegime.Spirits) mustEqual JsString("Spirits")
        Json.toJson[AdrDutySuspendedAlcoholRegime](
          AdrDutySuspendedAlcoholRegime.OtherFermentedProduct
        )                                                                                 mustEqual JsString("OtherFermentedProduct")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("Beer").as[AdrDutySuspendedAlcoholRegime]    mustEqual AdrDutySuspendedAlcoholRegime.Beer
        JsString("Cider").as[AdrDutySuspendedAlcoholRegime]   mustEqual AdrDutySuspendedAlcoholRegime.Cider
        JsString("Wine").as[AdrDutySuspendedAlcoholRegime]    mustEqual AdrDutySuspendedAlcoholRegime.Wine
        JsString("Spirits").as[AdrDutySuspendedAlcoholRegime] mustEqual AdrDutySuspendedAlcoholRegime.Spirits
        JsString("OtherFermentedProduct")
          .as[AdrDutySuspendedAlcoholRegime]                  mustEqual AdrDutySuspendedAlcoholRegime.OtherFermentedProduct
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[AdrDutySuspendedAlcoholRegime] mustEqual JsError(
          "Invalid AdrDutySuspendedAlcoholRegime"
        )
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[AdrDutySuspendedAlcoholRegime](JsBoolean(true))
        result mustBe a[JsError]
      }
    }
  }

}
