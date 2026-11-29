package frc.team9449

object Constants {
    var CURRENT_MODE
    if (RobotBase.isReal()) {
        CURRENT_MODE=Mode.REAL
    }

    object AutoConstants {

    }
    object VisionConstants {

    }
    object FieldConstants {

    }
}
enum class Mode {
    REAL, SIM, REPLAY
}
