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

import base.SpecBase
import generators.ModelGenerators
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}

class UnitsOfMeasureSpec extends SpecBase with MockitoSugar with ScalaCheckPropertyChecks with ModelGenerators {

  "UnitsOfMeasure" - {
    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[UnitsOfMeasure](UnitsOfMeasure.Tonnes) mustEqual JsString("Tonnes")
        Json.toJson[UnitsOfMeasure](UnitsOfMeasure.Litres) mustEqual JsString("Litres")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("Tonnes").as[UnitsOfMeasure] mustEqual UnitsOfMeasure.Tonnes
        JsString("Litres").as[UnitsOfMeasure] mustEqual UnitsOfMeasure.Litres
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[UnitsOfMeasure] mustEqual JsError("\"some-other\" is an invalid UnitsOfMeasure")
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[UnitsOfMeasure](JsBoolean(true))
        result mustBe a[JsError]
      }
    }
  }
}
