package frc.team9449

import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.PrintCommand
import edu.wpi.first.wpilibj2.command.button.CommandXboxController
import frc.team9449.swerve.DriveSubsystem
import frc.team9449.swerve.SwerveIOHardware
import frc.team9449.swerve.SwerveIOSim

object RobotContainer {
    val driveController: CommandXboxController = CommandXboxController(0)
    val operatorController: CommandXboxController = CommandXboxController(1)
    val autonomousCommand: Command =
        PrintCommand("If you see this You didn't run and Auto OR Autos are not fully implemented to control the Robot")
    val drive: DriveSubsystem =
        when (Constants.CURRENT_MODE) {
            Constants.Mode.REAL -> {
                DriveSubsystem(
                    SwerveIOHardware(1, 2),
                    SwerveIOHardware(3, 4),
                    SwerveIOHardware(5, 6),
                    SwerveIOHardware(7, 8)
                )
            }

            Constants.Mode.SIM -> {
                DriveSubsystem(
                    SwerveIOSim(),
                    SwerveIOSim(),
                    SwerveIOSim(),
                    SwerveIOSim(),
                )
            }

            Constants.Mode.REPLAY -> {
                DriveSubsystem(
                    SwerveIOSim(),
                    SwerveIOSim(),
                    SwerveIOSim(),
                    SwerveIOSim(),
                )
            }
        }
}
