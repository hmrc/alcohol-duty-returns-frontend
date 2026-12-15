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
import models.TransactionType.*
import models.OutstandingPaymentStatusToDisplay.*
import org.scalatest.matchers.should.Matchers.should
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}

class OpenPaymentsSpec extends SpecBase with MockitoSugar with ScalaCheckPropertyChecks with ModelGenerators {

  "TransactionType Enum" - {

    " must contain the correct values" in {
      TransactionType.values should contain theSameElementsInOrderAs Seq(
        Return,
        LPI,
        RPI,
        CA,
        CAI,
        OfficerAssessment,
        OfficerAssessmentLPI
      )
    }

    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[TransactionType](TransactionType.Return)               mustEqual JsString("Return")
        Json.toJson[TransactionType](TransactionType.LPI)                  mustEqual JsString("LPI")
        Json.toJson[TransactionType](TransactionType.RPI)                  mustEqual JsString("RPI")
        Json.toJson[TransactionType](TransactionType.CA)                   mustEqual JsString("CA")
        Json.toJson[TransactionType](TransactionType.CAI)                  mustEqual JsString("CAI")
        Json.toJson[TransactionType](TransactionType.OfficerAssessment)    mustEqual JsString("OfficerAssessment")
        Json.toJson[TransactionType](TransactionType.OfficerAssessmentLPI) mustEqual JsString("OfficerAssessmentLPI")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("Return").as[TransactionType]               mustEqual TransactionType.Return
        JsString("LPI").as[TransactionType]                  mustEqual TransactionType.LPI
        JsString("RPI").as[TransactionType]                  mustEqual TransactionType.RPI
        JsString("CA").as[TransactionType]                   mustEqual TransactionType.CA
        JsString("CAI").as[TransactionType]                  mustEqual TransactionType.CAI
        JsString("OfficerAssessment").as[TransactionType]    mustEqual TransactionType.OfficerAssessment
        JsString("OfficerAssessmentLPI").as[TransactionType] mustEqual TransactionType.OfficerAssessmentLPI
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[TransactionType] mustEqual JsError("Invalid TransactionType")
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[TransactionType](JsBoolean(true))
        result mustBe a[JsError]
      }

      "isOfficerAssessment" - {
        "should return true if the TransactionType is an OfficerAssessment" in {
          isOfficerAssessment(TransactionType.OfficerAssessmentLPI) mustEqual true
        }

        "should return false if the TransactionType is not an OfficerAssessment type" in {
          isOfficerAssessment(TransactionType.CAI) mustEqual false
        }
      }
    }
  }

  "OutstandingPaymentStatusToDisplay Enum" - {

    " must contain the correct values" in {
      OutstandingPaymentStatusToDisplay.values should contain theSameElementsInOrderAs Seq(
        Due,
        Overdue,
        NothingToPay,
        UnderReview
      )
    }

    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[OutstandingPaymentStatusToDisplay](OutstandingPaymentStatusToDisplay.Due)     mustEqual JsString("Due")
        Json.toJson[OutstandingPaymentStatusToDisplay](OutstandingPaymentStatusToDisplay.Overdue) mustEqual JsString(
          "Overdue"
        )
        Json.toJson[OutstandingPaymentStatusToDisplay](
          OutstandingPaymentStatusToDisplay.NothingToPay
        )                                                                                         mustEqual JsString("NothingToPay")
        Json.toJson[OutstandingPaymentStatusToDisplay](
          OutstandingPaymentStatusToDisplay.UnderReview
        )                                                                                         mustEqual JsString("UnderReview")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("Due").as[OutstandingPaymentStatusToDisplay]     mustEqual OutstandingPaymentStatusToDisplay.Due
        JsString("Overdue").as[OutstandingPaymentStatusToDisplay] mustEqual OutstandingPaymentStatusToDisplay.Overdue
        JsString("NothingToPay")
          .as[OutstandingPaymentStatusToDisplay]                  mustEqual OutstandingPaymentStatusToDisplay.NothingToPay
        JsString("UnderReview")
          .as[OutstandingPaymentStatusToDisplay]                  mustEqual OutstandingPaymentStatusToDisplay.UnderReview
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[OutstandingPaymentStatusToDisplay] mustEqual JsError(
          "Invalid OutstandingPaymentStatusToDisplay"
        )
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[OutstandingPaymentStatusToDisplay](JsBoolean(true))
        result mustBe a[JsError]
      }
    }
  }

}
