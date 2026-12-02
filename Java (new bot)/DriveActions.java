package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public final class DriveActions {
    private DriveActions() {
    }

    public static void setDrivePower(Hardware robot, double leftPower, double rightPower) {
        robot.leftMotor.setPower(clipPower(leftPower));
        robot.rightMotor.setPower(clipPower(rightPower));
    }

    public static void driveForTime(
            LinearOpMode opMode,
            Hardware robot,
            double leftPower,
            double rightPower,
            long durationMs) {
        if (durationMs < 0) {
            throw new IllegalArgumentException("Drive duration cannot be negative");
        }

        setDrivePower(robot, leftPower, rightPower);
        try {
            opMode.sleep(durationMs);
        } finally {
            stopDrive(robot);
        }
    }

    public static void stopDrive(Hardware robot) {
        robot.leftMotor.setPower(0.0);
        robot.rightMotor.setPower(0.0);
    }

    public static void stopAll(Hardware robot) {
        stopDrive(robot);
        robot.intakeMotor.setPower(0.0);
        robot.shootMotor.setPower(0.0);
    }

    private static double clipPower(double power) {
        return Math.max(-1.0, Math.min(1.0, power));
    }
}
