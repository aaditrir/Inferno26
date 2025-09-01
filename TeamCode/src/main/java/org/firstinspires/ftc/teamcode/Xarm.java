package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.hardware.motors.Motor;

public class Xarm {
    public static final double MAX_POS = 4.0;
    public static final double MIN_POS = 0.0;

    public static final double MAX_PWR = 1.0;
    public static final double MIN_PWR = -1.0;
    private final Motor slideMotor;

    public Xarm(Motor motor) {
        slideMotor = motor;
        slideMotor.setRunMode(Motor.RunMode.RawPower);
        slideMotor.resetEncoder();
    }

    public double limit(double value, double min, double max) {
        return Math.min(Math.max(value, min), max);
    }

    public void setPower(double pwr) {
        double currentPos = slideMotor.getCurrentPosition();

        if ((pwr > 0 && currentPos < MAX_POS) ||
                (pwr < 0 && currentPos > MIN_POS)) {
            slideMotor.set(limit(pwr, MIN_PWR, MAX_PWR));
        } else {
            slideMotor.set(0);
        }
    }
}


