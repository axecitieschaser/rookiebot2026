package frc.team9449

object Constants
enum class Mode {
    REAL, SIM, REPLAY
}
var CURRENT_MODE
var robot_is_running //HOW AM I SUPPOSED TO KNOW IF THE ROBOT IS RUNNING
if (robot_is_running) {
    CURRENT_MODE=Mode.REAL
}

object AutoConstants {

}
object VisionConstants {

}
object FieldConstants {

}