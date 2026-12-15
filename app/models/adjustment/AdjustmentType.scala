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

import play.api.i18n.Messages
import play.api.libs.json.{Format, JsError, JsResult, JsString, JsSuccess, JsValue}
import uk.gov.hmrc.govukfrontend.views.Aliases.Text
import uk.gov.hmrc.govukfrontend.views.viewmodels.hint.Hint
import uk.gov.hmrc.govukfrontend.views.viewmodels.radios.RadioItem

import scala.collection.immutable.Seq

enum AdjustmentType {
  case Spoilt, Underdeclaration, Overdeclaration, RepackagedDraughtProducts, Drawback

  override def toString: String =
    this match
      case Underdeclaration          => "under-declaration"
      case Overdeclaration           => "over-declaration"
      case Spoilt                    => "spoilt"
      case RepackagedDraughtProducts => "repackaged-draught-products"
      case Drawback                  => "drawback"
}

object AdjustmentType {
  given format: Format[AdjustmentType] = new Format[AdjustmentType] {
    def reads(json: JsValue): JsResult[AdjustmentType] = json match {
      case JsString("under-declaration")           => JsSuccess(Underdeclaration)
      case JsString("over-declaration")            => JsSuccess(Overdeclaration)
      case JsString("spoilt")                      => JsSuccess(Spoilt)
      case JsString("repackaged-draught-products") => JsSuccess(RepackagedDraughtProducts)
      case JsString("drawback")                    => JsSuccess(Drawback)
      case _                                       => JsError("error.invalid")
    }

    override def writes(adjustmentType: AdjustmentType): JsValue = JsString(adjustmentType.toString)
  }

  def adjustmentTypeOptions(implicit messages: Messages): Seq[RadioItem] = values.toIndexedSeq.map { value =>
    RadioItem(
      content = Text(messages(s"adjustmentType.${value.toString}")),
      value = Some(value.toString),
      id = Some(value.toString),
      hint = Some(Hint(content = Text(messages(s"adjustmentType.${value.toString}.hint"))))
    )
  }

  def getTopRadioId(implicit messages: Messages): String =
    adjustmentTypeOptions.headOption.flatMap(_.id).getOrElse("")
}
