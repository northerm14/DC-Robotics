/* package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

    public class manual_shoot extends teleOP

 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "MaverickArcadeDrive", group = "TeleOp")
public class manual_drive extends LinearOpMode {

    private DcMotor LMotor;
    private DcMotor RMotor;
    private DcMotor IntakeMotor;
    private DcMotor FlywheelMotor;

    private Servo FlyServo;

    private static final double FLYWHEEL_IDLE_POWER = 0.25;
    private static final double FLYWHEEL_BOOST_POWER = 0.88;
    private static final double FLYWHEEL_RAMP_RATE = 0.8;
    private double flywheelPower = FLYWHEEL_IDLE_POWER;

    // Intake toggle variables
    private boolean intakeOn = false;
    private boolean rightBumperLast = false;

    // Servo toggle variables
    private boolean servoUp = false;
    private boolean triggerPressedLast = false;

    // Servo Positions
    private static final double SERVO_DOWN = 0.00;
    private static final double SERVO_UP = 0.20;

    @Override
    public void runOpMode() {

        // HARDWARE MAPPING
        LMotor = hardwareMap.get(DcMotor.class, "LMotor");
        RMotor = hardwareMap.get(DcMotor.class, "RMotor");
        IntakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        FlywheelMotor = hardwareMap.get(DcMotor.class, "FlywheelMotor");

        FlyServo = hardwareMap.get(Servo.class, "FlyServo");

        // DRIVE SETUP
        LMotor.setDirection(DcMotor.Direction.FORWARD);
        RMotor.setDirection(DcMotor.Direction.REVERSE);

        // FLYWHEEL SETUP
        FlywheelMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FlywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        // SERVO SETUP
        FlyServo.setPosition(SERVO_DOWN);

        telemetry.addLine("Ready!");
        telemetry.update();

        waitForStart();

        long lastFlywheelUpdate = System.nanoTime();

        while (opModeIsActive()) {

            // ONE-STICK ARCADE DRIVE

            double drive = gamepad1.left_stick_y;
            double turn = gamepad1.left_stick_x * 0.7;

            double leftPower = drive + turn;
            double rightPower = drive - turn;

            double max = Math.max(
                    Math.abs(leftPower),
                    Math.abs(rightPower));

            if (max > 1.0) {
                leftPower /= max;
                rightPower /= max;
            }

            double speedFactor =
                    gamepad1.right_stick_button ? 0.4 : 1.0;

            LMotor.setPower(leftPower * speedFactor);
            RMotor.setPower(rightPower * speedFactor);

            // INTAKE TOGGLE

            if (gamepad2.right_bumper && !rightBumperLast) {
                intakeOn = !intakeOn;
            }

            rightBumperLast = gamepad2.right_bumper;

            IntakeMotor.setPower(intakeOn ? -0.8 : 0.0);

            // Hold A to ramp up; release it to return to idle power.
            long now = System.nanoTime();
            double elapsed = (now - lastFlywheelUpdate) / 1_000_000_000.0;
            lastFlywheelUpdate = now;

            if (gamepad2.b) {
                flywheelPower = 0.0;
            } else {
                double targetFlywheelPower = gamepad2.a
                        ? FLYWHEEL_BOOST_POWER
                        : FLYWHEEL_IDLE_POWER;
                double powerChange = FLYWHEEL_RAMP_RATE * elapsed;
                if (flywheelPower < targetFlywheelPower) {
                    flywheelPower = Math.min(flywheelPower + powerChange, targetFlywheelPower);
                } else {
                    flywheelPower = Math.max(flywheelPower - powerChange, targetFlywheelPower);
                }
            }
            FlywheelMotor.setPower(flywheelPower);

            // SERVO TOGGLE

            boolean triggerPressed = gamepad2.right_trigger > 0.2;

            if (triggerPressed && !triggerPressedLast) {

                servoUp = !servoUp;

                if (servoUp) {
                    FlyServo.setPosition(SERVO_UP);
                } else {
                    FlyServo.setPosition(SERVO_DOWN);
                }
            }

            triggerPressedLast = triggerPressed;

            // TELEMETRY

            telemetry.addData("Left Motor", "%.2f", leftPower);
            telemetry.addData("Right Motor", "%.2f", rightPower);
            telemetry.addData("Intake", intakeOn ? "ON" : "OFF");
            telemetry.addData("Flywheel Power", "%.2f", flywheelPower);
            telemetry.addData("Servo State", servoUp ? "UP" : "DOWN");
            telemetry.addData("Servo Position", "%.2f", FlyServo.getPosition());

            telemetry.update();
        }
    }
}