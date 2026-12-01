package frc.team9449.swerve

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import org.littletonrobotics.junction.Logger

class SwerveSubsystem(private val io: SwerveIO) : SubsystemBase() {
    // Move to Constants
    val TURN_PID_KP = 0.1
    val TURN_PID_KI = 0.1
    val TURN_PID_KD = 0.1
    val DRIVE_PID_KP = 0.1
    val DRIVE_PID_KI = 0.1
    val DRIVE_PID_KD = 0.1
    val DRIVE_PID_TOLERANCE = 0.1
    val TURN_PID_TOLERANCE = 0.1
    private val inputs: SwerveIOInputsAutoLogged = SwerveIOInputsAutoLogged()
    private val turnController: PIDController = PIDController(TURN_PID_KP, TURN_PID_KI, TURN_PID_KD)
    private val driveController: PIDController = PIDController(DRIVE_PID_KP, DRIVE_PID_KI, DRIVE_PID_KD)

    init {
        turnController.enableContinuousInput(-Math.PI, Math.PI)
        driveController.enableContinuousInput(-Math.PI, Math.PI)
        turnController.setTolerance(TURN_PID_TOLERANCE) // in radians
        driveController.setTolerance(DRIVE_PID_TOLERANCE)
    }

    override fun periodic() {
        // log inputs
        io.updateInputs(inputs)
        Logger.processInputs("Swerve", inputs)

        io.setTurnVolt(turnController.calculate(inputs.angleTurn.radians))
        io.setDriveVolt(driveController.calculate(inputs.angleTurn.radians))
    }

    // debugger; is that velocity or volts?
    fun setDriveVelocity(velocity: Double): Command =
        runOnce {
            driveController.setSetpoint(velocity)
        }

    fun stopDriveMotor(): Command =
        runOnce {
            io.setDriveVolt(0.0)
        }
    fun stopTurnMotor(): Command =
        runOnce {
            io.setDriveVolt(0.0)
        }

    fun setAngle(angle: Rotation2d): Command =
        runOnce {
            turnController.setSetpoint(angle.radians)
        }
}
