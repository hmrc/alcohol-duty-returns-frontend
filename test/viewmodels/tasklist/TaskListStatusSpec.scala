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

package viewmodels.tasklist

import base.SpecBase
import play.api.libs.json.{JsBoolean, JsError, JsString, Json}

class TaskListStatusSpec extends SpecBase {
  "taskListStatus" - {
    "when serialize to JSON" - {
      "must return the correct string representation" in {
        Json.toJson[TaskListStatus](TaskListStatus.Completed)  mustEqual JsString("Completed")
        Json.toJson[TaskListStatus](TaskListStatus.Incomplete) mustEqual JsString("Incomplete")
      }
    }

    "when deserialize from JSON" - {
      "must translate from the string rep, to the correct case object" in {
        JsString("completed").as[TaskListStatus]  mustEqual TaskListStatus.Completed
        JsString("incomplete").as[TaskListStatus] mustEqual TaskListStatus.Incomplete
      }

      "must return an exception in response to an unrecognised string" in {
        JsString("some-other").validate[TaskListStatus] mustEqual JsError("\"some-other\" is an invalid TaskListStatus")
      }
      "must return a JsError when passed a type that is not a string" in {
        val result = Json.fromJson[TaskListStatus](JsBoolean(true))
        result mustBe a[JsError]
      }
    }
    "must return the correct message key" in {
      TaskListStatus.Incomplete.messageKey mustBe "incomplete"
      TaskListStatus.Completed.messageKey  mustBe "completed"
    }
  }
}
