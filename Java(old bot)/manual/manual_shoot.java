package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

public class manual_shoot {

    private static final double IDLE_POWER = 0.25;
    private static final double BOOST_POWER = 0.88;
    private static final double RAMP_RATE = 0.8;

    private DcMotor flywheelMotor;
    private double power = 0.0;
    private long lastUpdateNanos;
    private boolean rampTimerStarted;

    public void initialize(HardwareMap hardwareMap) {
        flywheelMotor = hardwareMap.get(DcMotor.class, "FlywheelMotor");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheelMotor.setPower(0.0);
        rampTimerStarted = false;
    }

    public void update(boolean boostPressed, boolean stopPressed, Telemetry telemetry) {
        long now = System.nanoTime();
        double elapsed = rampTimerStarted
                ? (now - lastUpdateNanos) / 1_000_000_000.0
                : 0.0;
        lastUpdateNanos = now;
        rampTimerStarted = true;

        if (stopPressed) {
            power = 0.0;
        } else {
            double targetPower = boostPressed ? BOOST_POWER : IDLE_POWER;
            double powerChange = RAMP_RATE * elapsed;

            if (power < targetPower) {
                power = Math.min(power + powerChange, targetPower);
            } else {
                power = Math.max(power - powerChange, targetPower);
            }
        }

        flywheelMotor.setPower(power);
        telemetry.addData("Flywheel Power", "%.2f", power);
    }

    public void stop() {
        power = 0.0;
        if (flywheelMotor != null) {
            flywheelMotor.setPower(0.0);
        }
    }
}