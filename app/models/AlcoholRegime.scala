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

import play.api.libs.json.*
import play.api.mvc.PathBindable

enum AlcoholRegime {
  case Beer, Cider, Wine, Spirits, OtherFermentedProduct
  def regimeMessageKey: String = s"regime.${toString.toLowerCase}"
}

object AlcoholRegime {

  given KeyReads[AlcoholRegime] = (key: String) =>
    fromString(key).fold[JsResult[AlcoholRegime]](JsError(s"$key is not a valid AlcoholRegime"))(JsSuccess(_))

  given KeyWrites[AlcoholRegime] = (alcoholRegime: AlcoholRegime) => alcoholRegime.toString

  given format: Format[AlcoholRegime] = new Format[AlcoholRegime] {
    override def reads(json: JsValue): JsResult[AlcoholRegime] = json.validate[String] match {
      case JsSuccess(value, _) =>
        value match {
          case "Beer"                  => JsSuccess(Beer)
          case "Cider"                 => JsSuccess(Cider)
          case "Wine"                  => JsSuccess(Wine)
          case "Spirits"               => JsSuccess(Spirits)
          case "OtherFermentedProduct" => JsSuccess(OtherFermentedProduct)
          case s                       => JsError(s"$s is not a valid AlcoholRegime")
        }
      case e: JsError          => e
    }

    override def writes(alcoholRegime: AlcoholRegime): JsValue = JsString(alcoholRegime.toString)
  }

  given PathBindable[AlcoholRegime] = new PathBindable[AlcoholRegime] {
    override def unbind(key: String, value: AlcoholRegime): String = summon[PathBindable[String]]
      .unbind(key, value.toString)

    override def bind(key: String, value: String): Either[String, AlcoholRegime] =
      summon[PathBindable[String]]
        .bind(key, value)
        .flatMap { str =>
          AlcoholRegime.values
            .find(_.toString.equalsIgnoreCase(str))
            .toRight(s"Invalid alcohol regime: $str")
        }
  }

  def fromString(str: String): Option[AlcoholRegime] =
    str match {
      case "Beer"                  => Some(Beer)
      case "Cider"                 => Some(Cider)
      case "Wine"                  => Some(Wine)
      case "Spirits"               => Some(Spirits)
      case "OtherFermentedProduct" => Some(OtherFermentedProduct)
      case _                       => None
    }
}
