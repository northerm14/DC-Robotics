package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Disabled
@Autonomous(name = "New Bot - Blue (Route TBD)", group = "Autonomous")
public class AutoBlue extends LinearOpMode {
    private final Hardware robot = new Hardware();

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        telemetry.addLine("Blue route not programmed yet");
        telemetry.addLine("Add measured route steps before enabling this OpMode");
        telemetry.update();

        waitForStart();

        DriveActions.stopAll(robot);
    }
}
