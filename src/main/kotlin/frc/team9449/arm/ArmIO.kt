package frc.team9449.arm

import edu.wpi.first.math.geometry.Rotation2d
import org.littletonrobotics.junction.AutoLog

interface ArmIO {
    @AutoLog
    open class ArmIOInputs {

        @JvmField var armVelo: Double = 0.0

        @JvmField var armVolt: Double = 0.0

        @JvmField var armAngle: Rotation2d = Rotation2d()
    }
    fun updateInputs(inputs: ArmIOInputs)
    fun setArmVolt(armVolt: Double)
}
