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

import play.api.libs.json.{Format, JsError, JsPath, JsResult, JsString, JsSuccess, JsValue, Json, OFormat}
import queries.{Gettable, Settable}

import java.time.LocalDate

enum ObligationStatus:
  case Open, FulFilled

object ObligationStatus {
  given format: Format[ObligationStatus] = new Format[ObligationStatus] {
    def reads(json: JsValue): JsResult[ObligationStatus] = json match {
      case JsString("Open")      => JsSuccess(Open)
      case JsString("FulFilled") => JsSuccess(FulFilled)
      case _                     => JsError("Invalid ObligationStatus")
    }

    def writes(obligationStatus: ObligationStatus): JsValue = JsString(obligationStatus.toString)
  }
}

case class ObligationData(
  status: ObligationStatus,
  fromDate: LocalDate,
  toDate: LocalDate,
  dueDate: LocalDate,
  periodKey: String
)

object ObligationData extends Gettable[ObligationData] with Settable[ObligationData] {
  implicit val format: Format[ObligationData] = Json.format[ObligationData]

  override def toString     = "obligationData"
  override def path: JsPath = JsPath \ toString
}

case class FulfilledObligations(
  year: Int,
  obligations: Seq[ObligationData]
)

object FulfilledObligations {
  implicit val fulfilledObligationsFormat: OFormat[FulfilledObligations] = Json.format[FulfilledObligations]
}

enum ObligationStatusToDisplay:
  case Due, Overdue, Completed

object ObligationStatusToDisplay {
  given format: Format[ObligationStatusToDisplay] = new Format[ObligationStatusToDisplay] {
    def reads(json: JsValue): JsResult[ObligationStatusToDisplay] = json match {
      case JsString("Due")       => JsSuccess(Due)
      case JsString("Overdue")   => JsSuccess(Overdue)
      case JsString("Completed") => JsSuccess(Completed)
      case _                     => JsError("Invalid ObligationStatusToDisplay")

    }

    def writes(obligationStatusToDisplay: ObligationStatusToDisplay): JsValue = JsString(
      obligationStatusToDisplay.toString
    )
  }
}
