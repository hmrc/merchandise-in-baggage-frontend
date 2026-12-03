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

import play.api.data.Form
import play.api.i18n.Messages
import uk.gov.hmrc.govukfrontend.views.Aliases.Text
import uk.gov.hmrc.govukfrontend.views.viewmodels.hint.Hint
import uk.gov.hmrc.govukfrontend.views.viewmodels.radios.RadioItem

trait EnumEntryRadioItemSupport {

  protected def maybeHintMessageKey: Option[String] = None

  def radioItem(form: Form[?], baseMessageKey: String)(implicit messages: Messages): RadioItem = {
    val entryName = this.toString
    RadioItem(
      id = Some(entryName),
      value = Some(entryName),
      content = Text(messages(s"$baseMessageKey.$entryName")),
      checked = form("value").value.contains(entryName),
      hint = maybeHintMessageKey.flatMap { messageKey =>
        Some(Hint(content = Text(messages(messageKey))))
      }
    )
  }
}

trait RadioSupport[A <: EnumEntryRadioItemSupport] {
  val baseMessageKey: String

  def values: Array[A]

  def options(form: Form[?])(implicit messages: Messages): Seq[RadioItem] = values.toSeq.map { value =>
    value.radioItem(form, baseMessageKey)(messages)
  }
}
