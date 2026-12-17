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

import cats.data._
import cats.implicits._
import play.api.libs.json._

import java.time.YearMonth
import scala.util.{Failure, Success, Try}

enum RateType {
  case Core, DraughtRelief, SmallProducerRelief, DraughtAndSmallProducerRelief

  def isSPR: Boolean =
    this match
      case Core                          => false
      case DraughtRelief                 => false
      case SmallProducerRelief           => true
      case DraughtAndSmallProducerRelief => true

  def isDraught: Boolean =
    this match
      case Core                          => false
      case DraughtRelief                 => true
      case SmallProducerRelief           => false
      case DraughtAndSmallProducerRelief => true
}

object RateType {
  given format: Format[RateType] = new Format[RateType] {
    def reads(json: JsValue): JsResult[RateType] = json match {
      case JsString("Core")                          => JsSuccess(Core)
      case JsString("DraughtRelief")                 => JsSuccess(DraughtRelief)
      case JsString("SmallProducerRelief")           => JsSuccess(SmallProducerRelief)
      case JsString("DraughtAndSmallProducerRelief") => JsSuccess(DraughtAndSmallProducerRelief)
      case _                                         => JsError("error.expected.validenumvalue")
    }

    def writes(rateType: RateType): JsValue = JsString(rateType.toString)
  }

  def apply(hasDraughtRelief: Boolean, hasSmallProducerRelief: Boolean): RateType =
    (hasDraughtRelief, hasSmallProducerRelief) match {
      case (true, true)  => RateType.DraughtAndSmallProducerRelief
      case (true, false) => RateType.DraughtRelief
      case (false, true) => RateType.SmallProducerRelief
      case _             => RateType.Core
    }
}

case class AlcoholByVolume private (value: BigDecimal) {
  require(value >= 0 && value <= 100, "Percentage must be between 0 and 100")
}

object AlcoholByVolume {
  def apply(value: BigDecimal): AlcoholByVolume = {
    require(value.scale <= 1, "Alcohol By Volume must have maximum 1 decimal place")
    new AlcoholByVolume(value)
  }

  implicit val format: Format[AlcoholByVolume] = new Format[AlcoholByVolume] {
    override def reads(json: JsValue): JsResult[AlcoholByVolume] = json.validate[BigDecimal] match {
      case JsSuccess(value, _) =>
        Try(AlcoholByVolume(value)) match {
          case Success(v)         => JsSuccess(v)
          case Failure(exception) => JsError(s"$value is not a valid Alcohol By Volume value. Failed with: $exception")
        }
      case e: JsError          => e
    }

    override def writes(o: AlcoholByVolume): JsValue = JsNumber(o.value)
  }
}

enum AlcoholType:
  case Beer, Cider, SparklingCider, Wine, Spirits, OtherFermentedProduct

object AlcoholType {
  given format: Format[AlcoholType] = new Format[AlcoholType] {
    def reads(json: JsValue): JsResult[AlcoholType] = json match {
      case JsString("Beer")                  => JsSuccess(Beer)
      case JsString("Cider")                 => JsSuccess(Cider)
      case JsString("SparklingCider")        => JsSuccess(SparklingCider)
      case JsString("Wine")                  => JsSuccess(Wine)
      case JsString("Spirits")               => JsSuccess(Spirits)
      case JsString("OtherFermentedProduct") => JsSuccess(OtherFermentedProduct)
      case _                                 => JsError("error.expected.validenumvalue")
    }

    def writes(alcoholType: AlcoholType): JsValue = JsString(alcoholType.toString)
  }

  def fromAlcoholRegime(regime: AlcoholRegime): AlcoholType =
    regime match {
      case AlcoholRegime.Beer                  => Beer
      case AlcoholRegime.Cider                 => Cider
      case AlcoholRegime.Wine                  => Wine
      case AlcoholRegime.Spirits               => Spirits
      case AlcoholRegime.OtherFermentedProduct => OtherFermentedProduct
    }
}

case class ABVRange(alcoholType: AlcoholType, minABV: AlcoholByVolume, maxABV: AlcoholByVolume)

object ABVRange {
  implicit val format: Format[ABVRange] = Json.format[ABVRange]
}

case class RangeDetailsByRegime(alcoholRegime: AlcoholRegime, abvRanges: NonEmptySeq[ABVRange])

object RangeDetailsByRegime {
  implicit val nonEmptySeqFormat: Format[NonEmptySeq[ABVRange]] = new Format[NonEmptySeq[ABVRange]] {
    override def reads(json: JsValue): JsResult[NonEmptySeq[ABVRange]] =
      json.validate[Seq[ABVRange]].flatMap {
        case head +: tail => JsSuccess(NonEmptySeq.fromSeqUnsafe(Seq(head) ++ tail))
        case _            => JsError("Empty sequence")
      }

    override def writes(o: NonEmptySeq[ABVRange]): JsValue = Writes.seq(ABVRange.format).writes(o.toList)
  }

  implicit val format: Format[RangeDetailsByRegime] = Json.format[RangeDetailsByRegime]
}

case class RateBand(
  taxTypeCode: String,
  description: String,
  rateType: RateType,
  rate: Option[BigDecimal],
  rangeDetails: Set[RangeDetailsByRegime]
)

object RateBand {
  implicit val formats: Format[RateBand] = Json.format[RateBand]
}

case class RatePeriod(
  name: String,
  isLatest: Boolean,
  validityStartDate: YearMonth,
  validityEndDate: Option[YearMonth],
  rateBands: Seq[RateBand]
)

object RatePeriod {

  implicit val yearMonthFormat: Format[YearMonth] = new Format[YearMonth] {
    override def reads(json: JsValue): JsResult[YearMonth] =
      json.validate[String].map(YearMonth.parse)

    override def writes(yearMonth: YearMonth): JsValue =
      JsString(yearMonth.toString)
  }

  implicit val optionYearMonthFormat: Format[Option[YearMonth]] = new Format[Option[YearMonth]] {
    override def reads(json: JsValue): JsResult[Option[YearMonth]] =
      json.validateOpt[YearMonth](yearMonthFormat)

    override def writes(o: Option[YearMonth]): JsValue =
      o.map(yearMonthFormat.writes).getOrElse(JsNull)
  }
  implicit val formats: OFormat[RatePeriod]                     = Json.format[RatePeriod]
}
