package org.firstinspires.ftc.teamcode;

/**
 * JD is the greatest isreali soldier of all time. I love JD he is such a cutee patooti
 **/
public class autonomous_dis extends LinearOpMode {package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

    /**
     * BIOBUZZ AUTO (30 s): leave wall -> shoot 4 pre-loaded POLLEN -> park in LOADING ZONE.
     * Start the robot touching the wall with exactly 4 POLLEN (rule G304).
     * Stay on your own side of the field during AUTO (rule G402). JD is
     */
    @Autonomous(name = "BIOBUZZ Auto", group = "Autonomous")
    public class autonomous_dis extends LinearOpMode {

        // ---- Drivetrain calibration (CHANGE to match your robot) ----
        private static final double TICKS_PER_REV = 537.7;
        private static final double GEAR_RATIO = 1.0;
        private static final double WHEEL_DIAMETER_IN = 3.77;
        private static final double TRACK_WIDTH_IN = 13.0;
        private static final double TICKS_PER_INCH =
                (TICKS_PER_REV * GEAR_RATIO) / (Math.PI * WHEEL_DIAMETER_IN);

        // ---- Route (tune on the real field) ----
        private static final double DRIVE_TO_SHOOT_IN = 24.0;
        private static final double PARK_TURN_DEG = 90.0;   // + = right, - = left
        private static final double PARK_DRIVE_IN = 30.0;
        private static final double DRIVE_POWER = 0.4;
        private static final double TURN_POWER = 0.35;

        // ---- Intake / shooter ----
        private static final double INTAKE_POWER = -0.8;
        private static final double SHOOT_POWER = 0.87;
        private static final long SPIN_UP_MS = 1500;
        private static final long FEED_MS = 3000;

        // Stop with a margin before the 30 s AUTO ends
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
            resetEncoders();

            telemetry.addData("Status", "Ready - touching wall with 4 POLLEN");
            telemetry.update();

            waitForStart();
            autoTimer.reset();

            if (opModeIsActive()) {
                // 1. Leave the wall, drive to shooting spot
                driveInches(DRIVE_TO_SHOOT_IN, DRIVE_POWER);

                // 2. Shoot the 4 pre-loads
                flywheelMotor.setPower(SHOOT_POWER);
                if (waitMs(SPIN_UP_MS)) {
                    intakeMotor.setPower(INTAKE_POWER);   // intake feeds the flywheel
                    waitMs(FEED_MS);
                }
                intakeMotor.setPower(0);
                flywheelMotor.setPower(0);

                // 3. Park in the LOADING ZONE
                turnDegrees(PARK_TURN_DEG, TURN_POWER);
                driveInches(PARK_DRIVE_IN, DRIVE_POWER);
            }

            // 4. Everything off - no movement after AUTO
            stopAll();
            telemetry.addData("Status", "Done at %.1f s", autoTimer.seconds());
            telemetry.update();
        }

        // ---------------- Drive helpers ----------------

        private void resetEncoders() {
            leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        }

        private void driveInches(double inches, double power) {
            int ticks = (int) Math.round(inches * TICKS_PER_INCH);
            runToTarget(ticks, ticks, power);
        }

        private void turnDegrees(double degrees, double power) {
            double arcInches = Math.PI * TRACK_WIDTH_IN * (degrees / 360.0);
            int ticks = (int) Math.round(arcInches * TICKS_PER_INCH);
            runToTarget(ticks, -ticks, power);
        }

        private void runToTarget(int leftTicks, int rightTicks, double power) {
            resetEncoders();
            leftMotor.setTargetPosition(leftTicks);
            rightMotor.setTargetPosition(rightTicks);
            leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftMotor.setPower(Math.abs(power));
            rightMotor.setPower(Math.abs(power));

            while (opModeIsActive() && autoTimer.seconds() < AUTO_LIMIT_SEC
                    && (leftMotor.isBusy() || rightMotor.isBusy())) {
                telemetry.addData("Left", "%d / %d", leftMotor.getCurrentPosition(), leftTicks);
                telemetry.addData("Right", "%d / %d", rightMotor.getCurrentPosition(), rightTicks);
                telemetry.update();
            }

            leftMotor.setPower(0);
            rightMotor.setPower(0);
            leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }

        // ---------------- Utilities ----------------

        /** Waits up to ms; returns false if the OpMode ended or time ran out. */
        private boolean waitMs(long ms) {
            ElapsedTime t = new ElapsedTime();
            while (opModeIsActive() && autoTimer.seconds() < AUTO_LIMIT_SEC
                    && t.milliseconds() < ms) {
                idle();
            }
            return opModeIsActive() && autoTimer.seconds() < AUTO_LIMIT_SEC;
        }

        private void stopAll() {
            leftMotor.setPower(0);
            rightMotor.setPower(0);
            intakeMotor.setPower(0);
            flywheelMotor.setPower(0);
        }
    }
}
