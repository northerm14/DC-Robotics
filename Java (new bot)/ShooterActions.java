package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public final class ShooterActions {
    private ShooterActions() {
    }

    public static boolean shoot(
            LinearOpMode opMode,
            Hardware robot,
            double shooterPower,
            long spinUpMs,
            double feedPower,
            double servoClosedPosition,
            double servoOpenPosition,
            long feedDurationMs) {
        if (!isFinite(shooterPower)
                || shooterPower <= 0.0
                || shooterPower > 1.0
                || !isFinite(feedPower)
                || feedPower < -1.0
                || feedPower > 1.0
                || spinUpMs < 0
                || feedDurationMs < 0
                || !isServoPosition(servoClosedPosition)
                || !isServoPosition(servoOpenPosition)) {
            throw new IllegalArgumentException("Invalid shooter sequence parameters");
        }

        if (robot.shootMotor == null || robot.flyServo == null) {
            opMode.telemetry.addLine("Shooting skipped: flywheel or feed servo not configured");
            opMode.telemetry.update();
            return false;
        }

        robot.flyServo.setPosition(servoClosedPosition);
        try {
            if (!opMode.opModeIsActive()) {
                return false;
            }

            robot.shootMotor.setPower(shooterPower);
            opMode.sleep(spinUpMs);
            if (!opMode.opModeIsActive()) {
                return false;
            }

            robot.flyServo.setPosition(servoOpenPosition);
            robot.intakeMotor.setPower(feedPower);
            opMode.sleep(feedDurationMs);
            return opMode.opModeIsActive();
        } finally {
            robot.intakeMotor.setPower(0.0);
            robot.flyServo.setPosition(servoClosedPosition);
            robot.shootMotor.setPower(0.0);
        }
    }

    private static boolean isServoPosition(double position) {
        return isFinite(position) && position >= 0.0 && position <= 1.0;
    }

    private static boolean isFinite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
