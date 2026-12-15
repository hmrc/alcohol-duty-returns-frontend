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

import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue, Json, OFormat}

import java.time.LocalDate

enum TransactionType:
  case Return, LPI, RPI, CA, CAI, OfficerAssessment, OfficerAssessmentLPI

object TransactionType {
  given Format[TransactionType] = new Format[TransactionType] {
    def reads(json: JsValue): JsResult[TransactionType] = json match {
      case JsString("Return")               => JsSuccess(Return)
      case JsString("LPI")                  => JsSuccess(LPI)
      case JsString("RPI")                  => JsSuccess(RPI)
      case JsString("CA")                   => JsSuccess(CA)
      case JsString("CAI")                  => JsSuccess(CAI)
      case JsString("OfficerAssessment")    => JsSuccess(OfficerAssessment)
      case JsString("OfficerAssessmentLPI") => JsSuccess(OfficerAssessmentLPI)
      case _                                => JsError("Invalid TransactionType")
    }

    def writes(transactionType: TransactionType): JsValue = JsString(transactionType.toString)
  }

  def isOfficerAssessment(tt: TransactionType): Boolean =
    tt.equals(TransactionType.OfficerAssessment) || tt.equals(TransactionType.OfficerAssessmentLPI)
}

sealed trait OpenPayment

case class OutstandingPayment(
  taxPeriodFrom: Option[LocalDate],
  taxPeriodTo: Option[LocalDate],
  transactionType: TransactionType,
  dueDate: LocalDate,
  chargeReference: Option[String],
  remainingAmount: BigDecimal,
  runningLock: Option[String]
) extends OpenPayment

object OutstandingPayment {
  implicit val outstandingPaymentFormat: OFormat[OutstandingPayment] = Json.format[OutstandingPayment]
}

case class UnallocatedPayment(
  paymentDate: LocalDate,
  unallocatedAmount: BigDecimal
) extends OpenPayment

object UnallocatedPayment {
  implicit val unallocatedPaymentFormat: OFormat[UnallocatedPayment] = Json.format[UnallocatedPayment]
}

case class OpenPayments(
  outstandingPayments: Seq[OutstandingPayment],
  totalOutstandingPayments: BigDecimal,
  unallocatedPayments: Seq[UnallocatedPayment],
  totalUnallocatedPayments: BigDecimal,
  totalOpenPaymentsAmount: BigDecimal
)

object OpenPayments {
  implicit val openPaymentsPaymentsFormat: OFormat[OpenPayments] = Json.format[OpenPayments]
}
enum OutstandingPaymentStatusToDisplay:
  case Due, Overdue, NothingToPay, UnderReview

object OutstandingPaymentStatusToDisplay {
  given Format[OutstandingPaymentStatusToDisplay] = new Format[OutstandingPaymentStatusToDisplay] {
    def reads(json: JsValue): JsResult[OutstandingPaymentStatusToDisplay] = json match {
      case JsString("Due")          => JsSuccess(Due)
      case JsString("Overdue")      => JsSuccess(Overdue)
      case JsString("NothingToPay") => JsSuccess(NothingToPay)
      case JsString("UnderReview")  => JsSuccess(UnderReview)
      case _                        => JsError("Invalid OutstandingPaymentStatusToDisplay")
    }

    def writes(outstandingPaymentStatusToDisplay: OutstandingPaymentStatusToDisplay): JsValue = JsString(
      outstandingPaymentStatusToDisplay.toString
    )
  }
}
