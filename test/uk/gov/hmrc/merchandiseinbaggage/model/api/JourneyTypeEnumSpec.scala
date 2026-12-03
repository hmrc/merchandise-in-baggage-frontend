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

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import play.api.data.Form
import play.api.data.Forms.{single, text}
import play.api.i18n.Messages
import play.api.libs.json.{JsError, JsNumber, JsString, JsSuccess, Json}
import play.api.test.Helpers.stubMessages
import uk.gov.hmrc.merchandiseinbaggage.model.api.JourneyType.*

class JourneyTypeEnumSpec extends AnyWordSpec with Matchers {

  given Messages = stubMessages()

  "JourneyType Enum" should {

    "contain New and Amend values" in {
      JourneyType.values should contain theSameElementsInOrderAs Seq(New, Amend)
    }

    "have the correct message keys" in {
      New.messageKey   shouldBe "journeyType.New"
      Amend.messageKey shouldBe "journeyType.Amend"
    }

    "serialize to JSON" when {
      "value is New" in {
        Json.toJson[JourneyType](New) shouldBe JsString("New")
      }

      "value is Amend" in {
        Json.toJson[JourneyType](Amend) shouldBe JsString("Amend")
      }
    }

    "deserialize from JSON" when {
      "value is 'New'" in {
        JsString("New").validate[JourneyType] shouldBe JsSuccess(New)
      }

      "value is 'Amend'" in {
        JsString("Amend").validate[JourneyType] shouldBe JsSuccess(Amend)
      }

      "value is invalid" in {
        JsString("Cancel").validate[JourneyType] shouldBe JsError("Invalid Journey Type")
      }

      "value is not a string" in {
        JsNumber(1).validate[JourneyType] shouldBe JsError("Invalid Journey Type")
      }
    }

    "round-trip serialization/deserialization" in
      JourneyType.values.foreach { value =>
        Json.toJson(value).validate[JourneyType] shouldBe JsSuccess(value)
      }

    "build radio options without hints" in {
      val items = JourneyType.options(Form(single("value" -> text)))

      items.map(_.value)       shouldBe Seq(Some("New"), Some("Amend"))
      items.flatMap(_.hint) shouldBe empty
    }
  }
}
