package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public final class DriveActions {
    private DriveActions() {
    }

    public static void setDrivePower(Hardware robot, double leftPower, double rightPower) {
        double clippedLeftPower = clipPower(leftPower);
        double clippedRightPower = clipPower(rightPower);

        robot.leftRearMotor.setPower(clippedLeftPower);
        robot.leftFrontMotor.setPower(clippedLeftPower);
        robot.rightRearMotor.setPower(clippedRightPower);
        robot.rightFrontMotor.setPower(clippedRightPower);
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
        robot.leftRearMotor.setPower(0.0);
        robot.leftFrontMotor.setPower(0.0);
        robot.rightRearMotor.setPower(0.0);
        robot.rightFrontMotor.setPower(0.0);
    }

    public static void stopAll(Hardware robot) {
        stopDrive(robot);
        robot.intakeMotor.setPower(0.0);
        if (robot.shootMotor != null) {
            robot.shootMotor.setPower(0.0);
        }
    }

    private static double clipPower(double power) {
        return Math.max(-1.0, Math.min(1.0, power));
    }
}
