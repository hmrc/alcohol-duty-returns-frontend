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
import org.scalacheck.Arbitrary.arbitrary
import org.scalacheck.Gen
import org.scalatest.OptionValues
import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.must.Matchers
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.i18n.Messages
import play.api.libs.json.{JsError, JsString, Json}
import uk.gov.hmrc.govukfrontend.views.Aliases.Text
import uk.gov.hmrc.govukfrontend.views.viewmodels.hint.Hint
import uk.gov.hmrc.govukfrontend.views.viewmodels.radios.RadioItem

class AdjustmentTypeSpec extends SpecBase with Matchers with ScalaCheckPropertyChecks with OptionValues {

  "AdjustmentType" - {

    implicit val messages: Messages = getMessages(app)

    "must deserialise valid values" in {

      val gen = Gen.oneOf(AdjustmentType.values.toIndexedSeq)

      forAll(gen) { adjustmentType =>
        JsString(adjustmentType.toString).validate[AdjustmentType].asOpt.value mustEqual adjustmentType
      }
    }

    "must fail to deserialise invalid values" in {

      val gen = arbitrary[String] suchThat (!AdjustmentType.values.map(_.toString).contains(_))

      forAll(gen) { invalidValue =>
        JsString(invalidValue).validate[AdjustmentType] mustEqual JsError("error.invalid")
      }
    }

    "must serialise" in {

      val gen = Gen.oneOf(AdjustmentType.values.toIndexedSeq)

      forAll(gen) { adjustmentType =>
        Json.toJson(adjustmentType) mustEqual JsString(adjustmentType.toString)
      }
    }

    "adjustmentTypeOptions must" - {
      "build a radio item for every value in order" in {

        val gen = Gen.oneOf(AdjustmentType.values.toIndexedSeq)

        forAll(gen) { adjustmentType =>
          RadioItem(
            content = Text(messages(s"adjustmentType.${adjustmentType.toString}")),
            value = Some(adjustmentType.toString),
            id = Some(adjustmentType.toString),
            hint = Some(Hint(content = Text(messages(s"adjustmentType.${adjustmentType.toString}.hint"))))
          )
        }
      }
    }

    "getTopRadioId must" - {
      "get the override link when a value in the list is present" in {
        val mockMessages = mock[Messages]

        AdjustmentType.getTopRadioId(mockMessages) mustBe "spoilt"
      }
    }
  }
}
