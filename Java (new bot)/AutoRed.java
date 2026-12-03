package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "New Bot - Timed Drive", group = "Autonomous")
public class AutoRed extends LinearOpMode {
    private final Hardware robot = new Hardware();
    private static final double DRIVE_POWER = 0.3;
    private static final long DRIVE_TIME_MS = 3000;
    private static final double TURN_POWER = 0.25;
    private static final long TURN_360_TIME_MS = 0;

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);

        telemetry.addData("Status", "Ready - timed drive");
        telemetry.addData("Drive power", "%.1f", DRIVE_POWER);
        telemetry.addData("Drive time", "%d ms", DRIVE_TIME_MS);
        telemetry.addData(
                "Flywheel",
                robot.shootMotor == null ? "Not found - skipped" : "Ready");
        telemetry.update();

        waitForStart();

        try {
            if (opModeIsActive()) {
                robot.intakeMotor.setPower(-0.8);
                DriveActions.driveForTime(this, robot, DRIVE_POWER, DRIVE_POWER, DRIVE_TIME_MS);

                robot.intakeMotor.setPower(0.0);
                if (opModeIsActive() && TURN_360_TIME_MS > 0) {
                    DriveActions.driveForTime(
                            this,
                            robot,
                            TURN_POWER,
                            -TURN_POWER,
                            TURN_360_TIME_MS);
                }
            }
        } finally {
            DriveActions.stopAll(robot);
        }
    }
}