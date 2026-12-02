package frc.team9449

import edu.wpi.first.wpilibj.RobotBase

object Constants {
    enum class Mode {
        REAL,
        SIM,
        REPLAY
    }
    val CURRENT_MODE: Mode = if (RobotBase.isReal()) Mode.REAL else Mode.SIM
}
object SwerveDriveConstants {

    const val TURN_KP = 0.5
    const val TURN_KI = 0.0
    const val TURN_KD = 0.06
    const val DRIVE_KP = 0.025
    const val DRIVE_KI = 0.0
    const val DRIVE_KD = 0.0006
    const val DRIVE_PID_TOLERANCE = 0.1
    const val TURN_PID_TOLERANCE = 0.1
}
object RobotConstants {
    const val ROBOT_WIDTH = 2.0
    const val ROBOT_LENGTH = 2.0
    const val WHEEL_DIAMETER_METERS = 2.0
}
