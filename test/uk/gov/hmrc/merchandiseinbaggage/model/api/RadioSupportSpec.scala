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
import play.api.test.Helpers.stubMessages
import uk.gov.hmrc.govukfrontend.views.Aliases.Text
import uk.gov.hmrc.govukfrontend.views.viewmodels.hint.Hint
import uk.gov.hmrc.govukfrontend.views.viewmodels.radios.RadioItem

object RadioSupportSpec {

  enum Colour extends EnumEntryRadioItemSupport {
    case Red, Blue

    override protected def maybeHintMessageKey: Option[String] = this match {
      case Red  => Some("colour.Red.hint")
      case Blue => None
    }
  }

  object Colour extends RadioSupport[Colour] {
    override val baseMessageKey: String = "colour"
  }
}

class RadioSupportSpec extends AnyWordSpec with Matchers {

  import RadioSupportSpec.Colour
  import RadioSupportSpec.Colour.*

  given Messages = stubMessages()

  private val form = Form(single("value" -> text))

  "radioItem" should {
    "build a radio item from the value name, base message key and hint" in {
      Red.radioItem(form, "colour") shouldBe RadioItem(
        id = Some("Red"),
        value = Some("Red"),
        content = Text("colour.Red"),
        checked = false,
        hint = Some(Hint(content = Text("colour.Red.hint")))
      )
    }

    "not add a hint when the value has none" in {
      Blue.radioItem(form, "colour").hint shouldBe None
    }

    "be checked when the form value matches" in {
      Blue.radioItem(form.bind(Map("value" -> "Blue")), "colour").checked shouldBe true
      Red.radioItem(form.bind(Map("value" -> "Blue")), "colour").checked  shouldBe false
    }
  }

  "options" should {
    "build a radio item for every value in order" in {
      Colour.options(form.bind(Map("value" -> "Red"))) shouldBe Seq(
        Red.radioItem(form.bind(Map("value" -> "Red")), "colour"),
        Blue.radioItem(form.bind(Map("value" -> "Red")), "colour")
      )
    }
  }
}
