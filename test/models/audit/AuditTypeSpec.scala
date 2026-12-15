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

package models.audit

import base.SpecBase
import generators.ModelGenerators
import org.scalatest.matchers.should.Matchers.should
import models.audit.AuditType.*
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}

class AuditTypeSpec extends SpecBase with MockitoSugar with ScalaCheckPropertyChecks with ModelGenerators {

  "AuditType Enum" - {

    " must contain the correct values" in {
      AuditType.values should contain theSameElementsInOrderAs Seq(
        ContinueReturn,
        PaymentStarted,
        ReturnStarted,
        ReturnSubmitted
      )
    }

    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[AuditType](AuditType.ContinueReturn)  mustEqual JsString("ContinueReturn")
        Json.toJson[AuditType](AuditType.PaymentStarted)  mustEqual JsString("PaymentStarted")
        Json.toJson[AuditType](AuditType.ReturnStarted)   mustEqual JsString("ReturnStarted")
        Json.toJson[AuditType](AuditType.ReturnSubmitted) mustEqual JsString("ReturnSubmitted")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("ContinueReturn").as[AuditType]  mustEqual AuditType.ContinueReturn
        JsString("PaymentStarted").as[AuditType]  mustEqual AuditType.PaymentStarted
        JsString("ReturnStarted").as[AuditType]   mustEqual AuditType.ReturnStarted
        JsString("ReturnSubmitted").as[AuditType] mustEqual AuditType.ReturnSubmitted
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[AuditType] mustEqual JsError("\"some-other\" is an invalid AuditType")
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[AuditType](JsBoolean(true))
        result mustBe a[JsError]
      }
    }
  }
}
