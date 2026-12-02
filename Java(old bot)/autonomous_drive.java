package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

/* We should change this code to rely on distance instead of timed movement.

e.g. we could do something like:

driveDistanceInches(double inches, double power) {
int target = (int)(inches * TICKS_PER_INCH);
leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

 */

@Autonomous(name = "Drive Forward", group = "Autonomous")
@Disabled
public class autonomous_drive extends LinearOpMode {

    // Declare drive motors
    private DcMotor leftMotor;
    private DcMotor rightMotor;
    private final autonomous_intake intake = new autonomous_intake();

    @Override
    public void runOpMode() {

        // Initialize motors using Control Hub configuration names
        leftMotor = hardwareMap.get(DcMotor.class, "LMotor");
        rightMotor = hardwareMap.get(DcMotor.class, "RMotor");
        intake.initialize(hardwareMap);

        // Set motor directions
        rightMotor.setDirection(DcMotor.Direction.REVERSE);

        // Brake when motors stop
        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Display status
        telemetry.addData("Status", "Ready to drive");
        telemetry.addData("Left Motor", "LMotor");
        telemetry.addData("Right Motor", "RMotor");
        telemetry.update();

        // Wait for PLAY
        waitForStart();

        if (opModeIsActive()) {

            // Drive forward at 30% power
            intake.startIntaking();
            leftMotor.setPower(0.3);
            rightMotor.setPower(0.3);

            telemetry.addData("Status", "Driving forward");
            telemetry.update();

            // Initial timed movement test
            sleep(1500);

            // Stop both motors
            leftMotor.setPower(0);
            rightMotor.setPower(0);
            intake.stop();

            telemetry.addData("Status", "Movement complete");
            telemetry.update();
        }
        intake.stop();
        leftMotor.setPower(0.0);
        rightMotor.setPower(0.0);
    }
}
