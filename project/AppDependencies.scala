import sbt.*

object AppDependencies {

  private val bootstrapVersion    = "10.10.0"
  private lazy val logbackVersion = "1.6.8"
  private val hmrcMongoVersion    = "2.15.0"

  val compile: Seq[ModuleID] = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc"       %% "play-frontend-hmrc-play-30"            % "13.19.0",
    "uk.gov.hmrc"       %% "play-conditional-form-mapping-play-30" % "3.5.0",
    "uk.gov.hmrc"       %% "bootstrap-frontend-play-30"            % bootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"                    % hmrcMongoVersion,
    "org.typelevel"     %% "cats-core"                             % "2.13.0",
    "com.beachape"      %% "enumeratum"                            % "1.9.9",
    "com.beachape"      %% "enumeratum-play"                       % "1.9.9",
    "com.beachape"      %% "enumeratum-cats"                       % "1.9.9"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"         %% "bootstrap-test-play-30"  % bootstrapVersion,
    "uk.gov.hmrc.mongo"   %% "hmrc-mongo-test-play-30" % hmrcMongoVersion,
    "org.scalatest"       %% "scalatest"               % "3.2.20",
    "org.scalatestplus"   %% "scalacheck-1-17"         % "3.2.18.0",
    "com.beachape"        %% "enumeratum-scalacheck"   % "1.9.9",
    "org.scalacheck"      %% "scalacheck"              % "1.20.0",
    "org.jsoup"            % "jsoup"                   % "1.24.1",
    "com.vladsch.flexmark" % "flexmark-all"            % "0.64.8"
  ).map(_ % Test)

  // Temporary overrides to address CVE-2026-104721.
  // Remove once Play/Bootstrap includes patched Logback dependencies.
  val overrides: Seq[ModuleID] = Seq(
    "ch.qos.logback" % "logback-classic" % logbackVersion,
    "ch.qos.logback" % "logback-core"    % logbackVersion
  )

  val itDependencies: Seq[Nothing] = Seq.empty
  def apply(): Seq[ModuleID]       = compile ++ test
}
