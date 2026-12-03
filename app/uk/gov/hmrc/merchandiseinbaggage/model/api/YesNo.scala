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

package uk.gov.hmrc.merchandiseinbaggage.model.api

import play.api.libs.json.*

enum YesNo {
  case Yes, No

  def messageKey: String = s"${YesNo.baseMessageKey}.${toString.toLowerCase}"
}

object YesNo {
  val baseMessageKey: String = "site"

  implicit val format: Format[YesNo] = new Format[YesNo] {
    def reads(json: JsValue): JsResult[YesNo] = json match {
      case JsString("Yes") => JsSuccess(Yes)
      case JsString("No")  => JsSuccess(No)
      case _               => JsError("Invalid Yes No")
    }

    def writes(yesNo: YesNo): JsValue = JsString(yesNo.toString)
  }

  def from(bool: Boolean): YesNo = if (bool) Yes else No

  def to(yesNo: YesNo): Boolean = yesNo match {
    case Yes => true
    case No  => false
  }
}
