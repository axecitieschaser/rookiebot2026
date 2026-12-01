package frc.team9449.arm

import com.revrobotics.sim.SparkMaxSim
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import edu.wpi.first.math.system.plant.DCMotor
import frc.team9449.ArmConstants

class ArmIOSim : ArmIOHardware() {

    // temp motor ID please fix
    val armMotorSim = SparkMaxSim(SparkMax(ArmConstants.ARM_MOTOR_ID, SparkLowLevel.MotorType.kBrushless), DCMotor.getNEO(1))
    override fun updateInputs(inputs: ArmIO.ArmIOInputs) {
        super.updateInputs(inputs)
    }
}
