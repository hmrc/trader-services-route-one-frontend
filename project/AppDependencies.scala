import sbt.*

object AppDependencies {
  val bootstrapVersion = "10.10.0"
  private val playVersion      = "30"

  val mailDependencies: Seq[ModuleID] = Seq(
    "jakarta.mail"      % "jakarta.mail-api" % "2.1.5",
    "org.eclipse.angus" % "angus-mail"       % "2.0.5")

  lazy val compileDeps: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"                   %% s"bootstrap-frontend-play-$playVersion"    % bootstrapVersion,
    "uk.gov.hmrc"                   %% s"play-frontend-hmrc-play-$playVersion"    % "13.16.0",
    "uk.gov.hmrc.mongo"             %% s"hmrc-mongo-play-$playVersion"            % "2.15.0",
    "uk.gov.hmrc"                   %% s"crypto-json-play-$playVersion"           % "8.4.0",
    "com.fasterxml.jackson.module"  %% "jackson-module-scala"                     % "2.23.1",
    "commons-codec"                 % "commons-codec"                             % "1.23.0"
  ) ++ mailDependencies

  val testDeps: Seq[ModuleID] = (Seq(
    "uk.gov.hmrc"            %% s"bootstrap-test-play-$playVersion"        % bootstrapVersion,
    "org.scalatestplus"      %% "scalacheck-1-17"                          % "3.2.18.0",
    "org.scalameta"          %% "munit"                                    % "1.3.6",
    "org.scalacheck"         %% "scalacheck"                               % "1.20.0"
  ) ++ mailDependencies).map(_ % Test)

  def apply(): Seq[ModuleID] = compileDeps ++ testDeps
}
