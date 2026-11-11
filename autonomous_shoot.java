package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
// the motor needs to be set to 87% power, keep in mind

@Autonomous(name = "Shoot", group = "Autonomous")
public class autonomous_shoot extends LinearOpMode {

        //declare shoot motors, these will be changed when i find out what the shoot motors actually are
        private DcMotor shootMotor


        @Override
        public void runOpMode() {

            // Initialize motors using Control Hub configuration names, these need to be changed for the shoot
            shootMotor = hardwareMap.get(DcMotor.class, "Smotor");

            // Brake when motors stop
            shootMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            // Display status
            telemetry.addData("Status", "Ready to Shoot");
            telemetry.addData("Shoot", "Smotor");
            telemetry.update();

            // Wait for PLAY
            waitForStart();

            if (opModeIsActive()) {

                // Shoot ball at 87% power
                shootMotor.setPower(0.87);

                telemetry.addData("Status", "Driving forward");
                telemetry.update();

                // Initial timed movement test
                sleep(1500);

                // Stop shoot motor
                shooMotor.setPower(0);


                telemetry.addData("Status", "Movement complete");
                telemetry.update();
            }

        }
    }