package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public final class DriveActions {
    public static final double DRIVE_COUNTS_PER_INCH =
            537.6 / (Math.PI * 3.75);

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

    public static boolean driveDistance(
            LinearOpMode opMode,
            Hardware robot,
            double leftDistanceInches,
            double rightDistanceInches,
            double power,
            double timeoutSeconds) {
        if (!isFinite(leftDistanceInches)
                || !isFinite(rightDistanceInches)
                || !isFinite(power)
                || !isFinite(timeoutSeconds)
                || power <= 0.0
                || power > 1.0
                || timeoutSeconds <= 0.0) {
            throw new IllegalArgumentException("Invalid encoder drive parameters");
        }

        setTargetPositions(robot, leftDistanceInches, rightDistanceInches);
        setDriveMode(robot, com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_TO_POSITION);

        double clippedPower = clipPower(power);
        robot.leftRearMotor.setPower(clippedPower);
        robot.leftFrontMotor.setPower(clippedPower);
        robot.rightRearMotor.setPower(clippedPower);
        robot.rightFrontMotor.setPower(clippedPower);

        long timeoutNanos = (long) (timeoutSeconds * 1_000_000_000L);
        long startTime = System.nanoTime();
        try {
            while (opMode.opModeIsActive()
                    && anyDriveMotorBusy(robot)
                    && System.nanoTime() - startTime < timeoutNanos) {
                opMode.idle();
            }
            return opMode.opModeIsActive() && !anyDriveMotorBusy(robot);
        } finally {
            stopDrive(robot);
            setDriveMode(robot, com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    private static void setTargetPositions(
            Hardware robot,
            double leftDistanceInches,
            double rightDistanceInches) {
        robot.leftRearMotor.setTargetPosition(targetPosition(robot.leftRearMotor, leftDistanceInches));
        robot.leftFrontMotor.setTargetPosition(targetPosition(robot.leftFrontMotor, leftDistanceInches));
        robot.rightRearMotor.setTargetPosition(targetPosition(robot.rightRearMotor, rightDistanceInches));
        robot.rightFrontMotor.setTargetPosition(targetPosition(robot.rightFrontMotor, rightDistanceInches));
    }

    private static int targetPosition(
            com.qualcomm.robotcore.hardware.DcMotor motor,
            double distanceInches) {
        double target = motor.getCurrentPosition()
                + distanceInches * DRIVE_COUNTS_PER_INCH;
        if (target < Integer.MIN_VALUE || target > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Encoder target is outside the supported range");
        }
        return (int) Math.round(target);
    }

    private static boolean anyDriveMotorBusy(Hardware robot) {
        return robot.leftRearMotor.isBusy()
                || robot.leftFrontMotor.isBusy()
                || robot.rightRearMotor.isBusy()
                || robot.rightFrontMotor.isBusy();
    }

    private static void setDriveMode(
            Hardware robot,
            com.qualcomm.robotcore.hardware.DcMotor.RunMode mode) {
        robot.leftRearMotor.setMode(mode);
        robot.leftFrontMotor.setMode(mode);
        robot.rightRearMotor.setMode(mode);
        robot.rightFrontMotor.setMode(mode);
    }

    private static boolean isFinite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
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
