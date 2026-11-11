package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;


@Autonomous(name = "Shoot", group = "Autonomous")
public class autonomous_shoot extends LinearOpMode {

        //declare shoot motors, these will be changed when i find out what the shoot motors actually are
        private DcMotor ShootMotor


        @Override
        public void runOpMode() {

            // Initialize motors using Control Hub configuration names, these need to be changed for the shoot
            ShootMotor = hardwareMap.get(DcMotor.class, "Shoot");




            // Brake when motors stop
            ShootMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            // Display status
            telemetry.addData("Status", "Ready to drive");
            telemetry.addData("Left Motor", "Lmotor");
            telemetry.addData("Right Motor", "Rmotor");
            telemetry.update();

        }
    }