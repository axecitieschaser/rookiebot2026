package frc.team9449.swerve

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.SwerveDriveConstants
import org.littletonrobotics.junction.Logger

class SwerveSubsystem(private val io: SwerveIO) : SubsystemBase() {
    // Move to Constants

    private val inputs: SwerveIOInputsAutoLogged = SwerveIOInputsAutoLogged()
    private val turnController: PIDController = PIDController(SwerveDriveConstants.TURN_KP, SwerveDriveConstants.TURN_KI, SwerveDriveConstants.TURN_KD)
    private val driveController: PIDController = PIDController(SwerveDriveConstants.DRIVE_KP, SwerveDriveConstants.DRIVE_KI, SwerveDriveConstants.DRIVE_KD)

    init {
        turnController.enableContinuousInput(-Math.PI, Math.PI)
        driveController.enableContinuousInput(-Math.PI, Math.PI)
        turnController.setTolerance(SwerveDriveConstants.TURN_PID_TOLERANCE) // in radians
        driveController.setTolerance(SwerveDriveConstants.DRIVE_PID_TOLERANCE)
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
