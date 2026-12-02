package frc.team9449

class Robot : LoggedRobot() {
    private val batteryInfo = LoggedNetworkString("Battery Name", "ENTER BATTERY NAME")

    override fun robotPeriodic() {
        CommandScheduler.getInstance().run()
        logBattery()
    }
    fun logBattery() {
        Logger.recordOutput("Battery/Battery Voltage", RobotController.getBatteryVoltage())
        Logger.recordOutput("Battery/Name", batteryInfo.get())
    }
