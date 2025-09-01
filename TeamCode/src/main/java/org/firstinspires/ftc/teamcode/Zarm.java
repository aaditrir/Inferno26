package org.firstinspires.ftc.teamcode;


import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.controller.PIDFController;
import com.arcrobotics.ftclib.hardware.motors.Motor;

public class Zarm {
    public static final double MAX_POS = 4.0;
    public static final double MIN_POS = 0.0;

    public static final double PID_P = 0.001;
    public static final double PID_I = 0.0001;
    public static final double PID_D = 0.004;

    private final Motor slideMotor;
    private final PIDController slideMotorPID = new PIDController(PID_P, PID_I, PID_D);

    public Zarm(Motor motor) {
        slideMotor = motor;
        slideMotor.setRunMode(Motor.RunMode.RawPower);
        slideMotor.resetEncoder();
    }

    private double limit(double value, double min, double max) {
        return Math.min(Math.max(value, min), max);
    }

    public void setPosition(double pos) {
        slideMotorPID.setSetPoint(limit(pos, MIN_POS, MAX_POS));
    }

    public void tickPID() {
        double currentPos = slideMotor.getCurrentPosition();
        double output = limit(slideMotorPID.calculate(currentPos), -1.0, 1.0);
        slideMotor.set(output);
    }
}
