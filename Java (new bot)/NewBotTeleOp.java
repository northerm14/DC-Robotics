package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "New Bot Controller", group = "TeleOp")
public class NewBotTeleOp extends LinearOpMode {
    private static final double INTAKE_POWER = -0.8;
    private static final double SHOOTER_POWER = 0.87;
    private static final double SERVO_DOWN = 0.0;
    private static final double SERVO_UP = 0.2;

    private final Hardware robot = new Hardware();
    private boolean servoUp;
    private boolean triggerPressedLast;

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        if (robot.flyServo != null) {
            robot.flyServo.setPosition(SERVO_DOWN);
        }

        telemetry.addLine("Ready");
        telemetry.addData(
                "Flywheel",
                robot.shootMotor == null ? "Not found - shooter disabled" : "Ready");
        telemetry.addData(
                "Servo",
                robot.flyServo == null ? "Not found - servo control disabled" : "Ready");
        telemetry.update();
        waitForStart();

        try {
            while (opModeIsActive()) {
                double drive = -gamepad1.left_stick_y;
                double turn = gamepad1.left_stick_x * 0.7;
                double speedFactor = gamepad1.right_stick_button ? 0.4 : 1.0;

                double leftPower = (drive + turn) * speedFactor;
                double rightPower = (drive - turn) * speedFactor;
                double maxPower = Math.max(Math.abs(leftPower), Math.abs(rightPower));
                if (maxPower > 1.0) {
                    leftPower /= maxPower;
                    rightPower /= maxPower;
                }
                DriveActions.setDrivePower(robot, leftPower, rightPower);

                robot.intakeMotor.setPower(gamepad2.right_bumper ? INTAKE_POWER : 0.0);
                if (robot.shootMotor != null) {
                    robot.shootMotor.setPower(gamepad2.b ? 0.0 : gamepad2.a ? SHOOTER_POWER : 0.0);
                }

                boolean triggerPressed = gamepad2.right_trigger > 0.2;
                if (triggerPressed && !triggerPressedLast && robot.flyServo != null) {
                    servoUp = !servoUp;
                    robot.flyServo.setPosition(servoUp ? SERVO_UP : SERVO_DOWN);
                }
                triggerPressedLast = triggerPressed;

                telemetry.addData("Drive", "L %.2f  R %.2f", leftPower, rightPower);
                telemetry.addData("Intake", gamepad2.right_bumper ? "ON" : "OFF");
                telemetry.addData(
                        "Shooter",
                        robot.shootMotor == null
                                ? "Not configured"
                                : gamepad2.b ? "OFF" : gamepad2.a ? "ON" : "OFF");
                telemetry.addData(
                        "Servo",
                        robot.flyServo == null
                                ? "Not configured"
                                : servoUp ? "UP" : "DOWN");
                telemetry.update();
            }
        } finally {
            DriveActions.stopAll(robot);
        }
    }
}
