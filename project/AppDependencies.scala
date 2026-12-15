import sbt.*

object AppDependencies {

  private val bootstrapVersion = "10.10.0"
  private lazy val logbackVersion       = "1.6.8"

  private val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"                %% "bootstrap-frontend-play-30" % bootstrapVersion,
    "uk.gov.hmrc"                %% "play-frontend-hmrc-play-30" % "13.19.0",
    "uk.gov.hmrc.mongo"          %% "hmrc-mongo-play-30"         % "2.15.0",
    "org.webjars.npm"             % "accessible-autocomplete"    % "3.0.1",
    "com.softwaremill.quicklens" %% "quicklens"                  % "1.9.15",
    "org.typelevel"              %% "cats-core"                  % "2.13.0",
    ("io.github.samueleresca"    %% "pekko-quartz-scheduler"     % "1.2.2-pekko-1.0.x")
      .exclude("com.mchange", "c3p0")
      .exclude("com.mchange", "mchange-commons-java")
  )

  private val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% "bootstrap-test-play-30" % bootstrapVersion,
    "org.scalatestplus" %% "scalacheck-1-18"        % "3.2.19.0"
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  def apply(): Seq[ModuleID] = compile ++ test

}
