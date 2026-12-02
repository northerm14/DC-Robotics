package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Hardware {
    public DcMotor leftMotor;
    public DcMotor rightMotor;
    public DcMotor intakeMotor;
    public DcMotor shootMotor;
    public Servo flyServo;

    public void init(HardwareMap hardwareMap) {
        leftMotor = hardwareMap.get(DcMotor.class, "LMotor");
        rightMotor = hardwareMap.get(DcMotor.class, "RMotor");
        intakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        shootMotor = hardwareMap.get(DcMotor.class, "FlywheelMotor");
        flyServo = hardwareMap.get(Servo.class, "FlyServo");

        leftMotor.setDirection(DcMotor.Direction.FORWARD);
        rightMotor.setDirection(DcMotor.Direction.REVERSE);

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftMotor.setPower(0.0);
        rightMotor.setPower(0.0);
        intakeMotor.setPower(0.0);
        shootMotor.setPower(0.0);
    }
}