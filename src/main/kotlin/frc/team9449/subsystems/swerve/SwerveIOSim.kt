package frc.team9449.swerve

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.geometry.Rotation2d
import edu.wpi.first.math.system.plant.DCMotor

class SwerveIOSim : SwerveIO {
    // this is an example of the DC moter Sim
    // Move to Constants
    val TurnMotorID = 1
    val DriveMotorID = 2
    val turnMotor = SparkMaxSim(SparkMax(TurnMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    val driveMotor = SparkMaxSim(SparkMax(DriveMotorID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))

    //
    override fun setDriveVolt(volts: Double) {
        driveMotor.appliedOutput = volts / driveMotor.busVoltage
    }

    override fun setTurnVolt(volts: Double) {
        turnMotor.appliedOutput = volts / driveMotor.busVoltage
    }

    override fun updateInputs(inputs: SwerveIO.SwerveIOInputs) {
        inputs.velocityTurn = turnMotor.velocity
        inputs.turnVolt = turnMotor.appliedOutput * turnMotor.busVoltage
        inputs.angleTurn = Rotation2d(turnMotor.position)
        inputs.velocityDrive = driveMotor.velocity
        inputs.driveVolt = driveMotor.busVoltage * driveMotor.appliedOutput
    }
}
