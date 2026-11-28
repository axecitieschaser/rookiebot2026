package frc.team9449.arm

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.wpilibj2.command.Command
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.Constants

class ArmSubsystem(private val io: ArmIO) : SubsystemBase() {
    private val inputs: ArmIOInputsAutoLogged = ArmIOInputsAutoLogged()
    val armPIDController = PIDController(Constants.ArmConstants.ARM_KP, Constants.ArmConstants.ARM_KI, Constants.ArmConstants.ARM_KD)

    override fun periodic() { // Update These Later
        io.updateInputs(inputs)
        io.setArmVolt(armPIDController.calculate(inputs.armAngle.radians))
    }

    fun setArmAngle(armAngle: Double): Command = //radians
        runOnce {
            armPIDController.setpoint = armAngle
        }

}
