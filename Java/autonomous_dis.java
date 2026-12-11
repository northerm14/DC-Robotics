package org.firstinspires.ftc.teamcode;
/* Thanks Claude
And JD
 */

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "BIOBUZZ Auto", group = "Autonomous")
public class autonomous_dis extends LinearOpMode {

    // Calibrate these values for your robot.
    private static final double TICKS_PER_REV = 537.7;
    private static final double GEAR_RATIO = 1.0;
    private static final double WHEEL_DIAMETER_IN = 3.77;
    private static final double TRACK_WIDTH_IN = 13.0;
    private static final double TICKS_PER_INCH =
            TICKS_PER_REV * GEAR_RATIO / (Math.PI * WHEEL_DIAMETER_IN);

    // Tune and verify the route on the field.
    private static final double DRIVE_TO_SHOOT_IN = 24.0;
    private static final double PARK_TURN_DEG = 90.0;
    private static final double PARK_DRIVE_IN = 30.0;
    private static final double DRIVE_POWER = 0.4;
    private static final double TURN_POWER = 0.35;

    private static final double INTAKE_POWER = -0.8;
    private static final double SHOOT_POWER = 0.87;
    private static final long SPIN_UP_MS = 1500;
    private static final long FEED_MS = 3000;

    private static final double AUTO_LIMIT_SEC = 29.0;

    private DcMotor leftMotor;
    private DcMotor rightMotor;
    private DcMotor intakeMotor;
    private DcMotor flywheelMotor;
    private final ElapsedTime autoTimer = new ElapsedTime();

    @Override
    public void runOpMode() {
        leftMotor = hardwareMap.get(DcMotor.class, "LMotor");
        rightMotor = hardwareMap.get(DcMotor.class, "RMotor");
        intakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        flywheelMotor = hardwareMap.get(DcMotor.class, "FlywheelMotor");

        rightMotor.setDirection(DcMotor.Direction.REVERSE);

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        resetDriveEncoders();

        telemetry.addData("Status", "Ready - start with 4 POLLEN");
        telemetry.update();

        waitForStart();
        autoTimer.reset();

        try {
            if (opModeIsActive() && driveInches(DRIVE_TO_SHOOT_IN, DRIVE_POWER)) {
                flywheelMotor.setPower(SHOOT_POWER);

                boolean shotCycleCompleted = waitMs(SPIN_UP_MS);
                if (shotCycleCompleted) {
                    intakeMotor.setPower(INTAKE_POWER);
                    shotCycleCompleted = waitMs(FEED_MS);
                }

                intakeMotor.setPower(0);
                flywheelMotor.setPower(0);

                if (shotCycleCompleted
                        && turnDegrees(PARK_TURN_DEG, TURN_POWER)) {
                    driveInches(PARK_DRIVE_IN, DRIVE_POWER);
                }
            }
        } finally {
            stopAll();
        }

        telemetry.addData(
                "Status",
                opModeIsActive() ? "Done" : "Stopped"
        );
        telemetry.addData("Elapsed", "%.1f s", autoTimer.seconds());
        telemetry.update();
    }

    private boolean driveInches(double inches, double power) {
        int ticks = (int) Math.round(inches * TICKS_PER_INCH);
        return runToTarget(ticks, ticks, power);
    }

    private boolean turnDegrees(double degrees, double power) {
        double arcInches = Math.PI * TRACK_WIDTH_IN * degrees / 360.0;
        int ticks = (int) Math.round(arcInches * TICKS_PER_INCH);
        return runToTarget(ticks, -ticks, power);
    }

    private boolean runToTarget(int leftTicks, int rightTicks, double power) {
        resetDriveEncoders();

        leftMotor.setTargetPosition(leftTicks);
        rightMotor.setTargetPosition(rightTicks);
        leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftMotor.setPower(Math.abs(power));
        rightMotor.setPower(Math.abs(power));

        while (opModeIsActive()
                && autoTimer.seconds() < AUTO_LIMIT_SEC
                && (leftMotor.isBusy() || rightMotor.isBusy())) {
            telemetry.addData(
                    "Left", "%d / %d",
                    leftMotor.getCurrentPosition(), leftTicks
            );
            telemetry.addData(
                    "Right", "%d / %d",
                    rightMotor.getCurrentPosition(), rightTicks
            );
            telemetry.update();
            idle();
        }

        boolean completed = opModeIsActive()
                && autoTimer.seconds() < AUTO_LIMIT_SEC
                && !leftMotor.isBusy()
                && !rightMotor.isBusy();

        leftMotor.setPower(0);
        rightMotor.setPower(0);
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        return completed;
    }

    private void resetDriveEncoders() {
        leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    private boolean waitMs(long durationMs) {
        ElapsedTime timer = new ElapsedTime();

        while (opModeIsActive()
                && autoTimer.seconds() < AUTO_LIMIT_SEC
                && timer.milliseconds() < durationMs) {
            idle();
        }

        return opModeIsActive()
                && autoTimer.seconds() < AUTO_LIMIT_SEC
                && timer.milliseconds() >= durationMs;
    }

    private void stopAll() {
        leftMotor.setPower(0);
        rightMotor.setPower(0);
        intakeMotor.setPower(0);
        flywheelMotor.setPower(0);
    }
}