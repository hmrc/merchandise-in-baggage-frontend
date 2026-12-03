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

package uk.gov.hmrc.merchandiseinbaggage.model.core

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import play.api.data.Form
import play.api.data.Forms.{single, text}
import play.api.i18n.Messages
import play.api.test.Helpers.stubMessages
import uk.gov.hmrc.merchandiseinbaggage.model.core.ImportExportChoice.*

class ImportExportChoiceSpec extends AnyWordSpec with Matchers {

  given Messages = stubMessages()

  "ImportExportChoice Enum" should {

    "contain MakeImport, MakeExport and AddToExisting values" in {
      ImportExportChoice.values should contain theSameElementsInOrderAs Seq(MakeImport, MakeExport, AddToExisting)
    }

    "have the correct message keys" in {
      MakeImport.messageKey    shouldBe "importExportChoice.MakeImport"
      MakeExport.messageKey    shouldBe "importExportChoice.MakeExport"
      AddToExisting.messageKey shouldBe "importExportChoice.AddToExisting"
    }

    "return correct string representation" in {
      MakeImport.toString    shouldBe "MakeImport"
      MakeExport.toString    shouldBe "MakeExport"
      AddToExisting.toString shouldBe "AddToExisting"
    }

    "build radio options without hints" in {
      val items = ImportExportChoice.options(Form(single("value" -> text)))

      items.map(_.value)       shouldBe Seq(Some("MakeImport"), Some("MakeExport"), Some("AddToExisting"))
      items.flatMap(_.hint) shouldBe empty
    }
  }
}
