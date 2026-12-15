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

import base.SpecBase
import org.scalacheck.Gen
import org.scalatest.OptionValues
import org.scalacheck.Arbitrary.arbitrary
import org.scalatest.matchers.must.Matchers
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.i18n.Messages
import play.api.libs.json.{JsError, JsString, Json}

class AdjustmentTypesSpec extends SpecBase with Matchers with ScalaCheckPropertyChecks with OptionValues {

  "AdjustmentTypes" - {

    implicit val messages: Messages = getMessages(app)

    "must deserialise valid values" in {

      val gen = Gen.oneOf(AdjustmentTypes.values.toIndexedSeq)

      forAll(gen) { adjustmentTypes =>
        JsString(adjustmentTypes.toString).validate[AdjustmentTypes].asOpt.value mustEqual adjustmentTypes
      }
    }

    "must fail to deserialise invalid values" in {

      val gen = arbitrary[String] suchThat (!AdjustmentTypes.values.map(_.toString).contains(_))

      forAll(gen) { invalidValue =>
        JsString(invalidValue).validate[AdjustmentTypes] mustEqual JsError("Invalid AdjustmentTypes")
      }
    }

    "must serialise" in {

      val gen = Gen.oneOf(AdjustmentTypes.values.toIndexedSeq)

      forAll(gen) { adjustmentTypes =>
        Json.toJson(adjustmentTypes) mustEqual JsString(adjustmentTypes.toString)
      }
    }

    "fromAdjustmentType must" - {
      "transform AdjustmentType data to AdjustmentTypes" in {
        AdjustmentTypes.fromAdjustmentType(AdjustmentType.Underdeclaration) mustEqual AdjustmentTypes.Underdeclaration
        AdjustmentTypes.fromAdjustmentType(AdjustmentType.Overdeclaration)  mustEqual AdjustmentTypes.Overdeclaration
        AdjustmentTypes.fromAdjustmentType(AdjustmentType.Spoilt)           mustEqual AdjustmentTypes.Spoilt
        AdjustmentTypes.fromAdjustmentType(
          AdjustmentType.RepackagedDraughtProducts
        )                                                                   mustEqual AdjustmentTypes.RepackagedDraughtProducts
        AdjustmentTypes.fromAdjustmentType(AdjustmentType.Drawback)         mustEqual AdjustmentTypes.Drawback
      }
    }
  }
}
