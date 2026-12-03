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

import org.scalacheck.Arbitrary.arbitrary
import org.scalacheck.Gen
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import play.api.data.Form
import play.api.data.Forms.{single, text}
import play.api.i18n.Messages
import play.api.libs.json.{JsError, JsNumber, JsString, JsSuccess, Json}
import play.api.test.Helpers.stubMessages
import uk.gov.hmrc.govukfrontend.views.Aliases.Text
import uk.gov.hmrc.govukfrontend.views.viewmodels.hint.Hint
import uk.gov.hmrc.merchandiseinbaggage.model.api.GoodsDestination.*
import uk.gov.hmrc.merchandiseinbaggage.utils.DataModelEnriched.*

class GoodsDestinationSpec extends AnyWordSpec with Matchers with ScalaCheckPropertyChecks {

  given Messages = stubMessages()

  "GoodsDestination Enum" should {

    "contain NorthernIreland and GreatBritain values" in {
      GoodsDestination.values should contain theSameElementsInOrderAs Seq(NorthernIreland, GreatBritain)
    }

    "have the correct thresholds" when {
      "value is NorthernIreland" in {
        NorthernIreland.threshold shouldBe AmountInPence(87300)
      }

      "value is GreatBritain" in {
        GreatBritain.threshold shouldBe AmountInPence(250000)
      }
    }

    "remove decimals for UI rendering" in {
      GreatBritain.threshold.formattedInPounds shouldBe "£2,500"
    }

    "serialize to JSON" when {
      "value is NorthernIreland" in {
        Json.toJson[GoodsDestination](NorthernIreland) shouldBe JsString("NorthernIreland")
      }

      "value is GreatBritain" in {
        Json.toJson[GoodsDestination](GreatBritain) shouldBe JsString("GreatBritain")
      }
    }

    "deserialize from JSON" when {
      "value is 'NorthernIreland'" in {
        JsString("NorthernIreland").validate[GoodsDestination] shouldBe JsSuccess(NorthernIreland)
      }

      "value is 'GreatBritain'" in {
        JsString("GreatBritain").validate[GoodsDestination] shouldBe JsSuccess(GreatBritain)
      }

      "value is invalid" in {
        JsString("France").validate[GoodsDestination] shouldBe JsError("Invalid Goods Destination")
      }

      "value is any other string" in {
        val gen = arbitrary[String] suchThat (!GoodsDestination.values.map(_.toString).contains(_))

        forAll(gen) { invalidValue =>
          JsString(invalidValue).validate[GoodsDestination] shouldBe JsError("Invalid Goods Destination")
        }
      }

      "value is not a string" in {
        JsNumber(1).validate[GoodsDestination] shouldBe JsError("Invalid Goods Destination")
      }
    }

    "round-trip serialization/deserialization" in
      forAll(Gen.oneOf(GoodsDestination.values.toSeq)) { value =>
        Json.toJson(value).validate[GoodsDestination] shouldBe JsSuccess(value)
      }

    "build radio options with a hint only for GreatBritain" in {
      val form = Form(single("value" -> text))

      GoodsDestination.options(form).map(item => item.value -> item.hint) shouldBe Seq(
        Some("NorthernIreland") -> None,
        Some("GreatBritain")    -> Some(Hint(content = Text("goodsDestination.GreatBritain.hint")))
      )
    }
  }
}
