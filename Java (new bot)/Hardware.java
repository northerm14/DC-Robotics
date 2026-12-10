package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Hardware {
    public DcMotor leftRearMotor;
    public DcMotor leftFrontMotor;
    public DcMotor rightRearMotor;
    public DcMotor rightFrontMotor;
    public DcMotor intakeMotor;
    public DcMotor shootMotor;
    public Servo flyServo;

    public void init(HardwareMap hardwareMap) {
        leftRearMotor = hardwareMap.get(DcMotor.class, "LR");
        leftFrontMotor = hardwareMap.get(DcMotor.class, "LF");
        rightRearMotor = hardwareMap.get(DcMotor.class, "RR");
        rightFrontMotor = hardwareMap.get(DcMotor.class, "RF");
        intakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        shootMotor = hardwareMap.tryGet(DcMotor.class, "FlywheelMotor");
        flyServo = hardwareMap.tryGet(Servo.class, "FlyServo");

        leftRearMotor.setDirection(DcMotor.Direction.FORWARD);
        leftFrontMotor.setDirection(DcMotor.Direction.FORWARD);
        rightRearMotor.setDirection(DcMotor.Direction.REVERSE);
        rightFrontMotor.setDirection(DcMotor.Direction.REVERSE);

        leftRearMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftFrontMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRearMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        leftRearMotor.setPower(0.0);
        leftFrontMotor.setPower(0.0);
        rightRearMotor.setPower(0.0);
        rightFrontMotor.setPower(0.0);
        intakeMotor.setPower(0.0);
        if (shootMotor != null) {
            shootMotor.setPower(0.0);
        }
    }
}