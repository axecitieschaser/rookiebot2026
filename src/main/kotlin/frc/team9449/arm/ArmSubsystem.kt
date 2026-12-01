package frc.team9449.arm

import edu.wpi.first.math.controller.PIDController
import edu.wpi.first.wpilibj2.command.SubsystemBase
import frc.team9449.ArmConstants
import org.littletonrobotics.junction.Logger
class ArmSubsystem(private val io: ArmIO) : SubsystemBase() {
    val armcontroller: PIDController = PIDController(ArmConstants.ARM_KP, ArmConstants.ARM_KI, ArmConstants.ARM_KD)
    private val inputs: ArmIOInputsAutoLogged = ArmIOInputsAutoLogged()
    override fun periodic() { // Update These Later
        io.updateInputs(inputs)
        Logger.processInputs("Arm Inputs", inputs)

    }
    fun setArmAngle(angle:Double) {

        val volts = armcontroller.calculate(io.armAngle.radians,angle)
        armIO.setArmVolt(volts)
    }

}
