package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "New Bot - Encoder Test (Red)", group = "Autonomous")
public class AutoRed extends LinearOpMode {
    private final Hardware robot = new Hardware();
    private static final double TEST_DISTANCE_INCHES = 12.0;
    private static final double DRIVE_POWER = 0.3;
    private static final double DRIVE_TIMEOUT_SECONDS = 5.0;

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);

        telemetry.addData("Status", "Ready - 12 inch encoder test");
        telemetry.addData("Power", "%.1f", DRIVE_POWER);
        telemetry.addData(
                "Estimated counts per inch",
                "%.1f",
                DriveActions.DRIVE_COUNTS_PER_INCH);
        telemetry.update();

        waitForStart();

        try {
            if (opModeIsActive()) {
                boolean reachedTarget = DriveActions.driveDistance(
                        this,
                        robot,
                        TEST_DISTANCE_INCHES,
                        TEST_DISTANCE_INCHES,
                        DRIVE_POWER,
                        DRIVE_TIMEOUT_SECONDS);
                telemetry.addData(
                        "Result",
                        reachedTarget ? "Target reached" : "Stopped or timed out");
                telemetry.update();
            }
        } finally {
            DriveActions.stopAll(robot);
        }
    }
}