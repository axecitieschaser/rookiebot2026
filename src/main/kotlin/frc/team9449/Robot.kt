package frc.team9449

import edu.wpi.first.math.MathUtil
import org.littletonrobotics.junction.LoggedRobot

class Robot : LoggedRobot() {
    private val robotContainer = RobotContainer
    override fun robotInit() {
        robotContainer.drive.defaultCommand = robotContainer.drive.setSpeeds(
            { MathUtil.applyDeadband(-robotContainer.driveController.leftY, 0.2) },
            { MathUtil.applyDeadband(robotContainer.driveController.leftX, 0.2) },
            { MathUtil.applyDeadband(robotContainer.driveController.rightX, 0.2) }
        )
    }
}
