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

import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}

private[tasklist] enum DeclarationState:
  case NotStarted, InProgress, Completed

private[tasklist] object DeclarationState {
  given Format[DeclarationState] = new Format[DeclarationState] {
    def reads(json: JsValue): JsResult[DeclarationState] = json match {
      case JsString("NotStarted") => JsSuccess(NotStarted)
      case JsString("InProgress") => JsSuccess(InProgress)
      case JsString("Completed")  => JsSuccess(Completed)
      case s                      => JsError(s"$s is an invalid DeclarationState")
    }

    def writes(declarationState: DeclarationState): JsValue = JsString(
      declarationState.toString
    )
  }
}
