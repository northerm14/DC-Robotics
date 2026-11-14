package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

public class autonomous_intake extends LinearOpMode {

    private static final double INTAKE_POWER = -0.8;
    private static final double REVERSE_POWER = 0.8;

    private DcMotor IntakeMotor;

    public void initialize(HardwareMap hardwareMap) {
        IntakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        IntakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        IntakeMotor.setPower(0.0);
    }

    public void startIntaking() {
        IntakeMotor.setPower(INTAKE_POWER);
    }

    public void intakeReverse() {
        IntakeMotor.setPower(REVERSE_POWER);
    }

    public void stop() {
        if (IntakeMotor != null) {
            IntakeMotor.setPower(0.0);
        }
    }
    private void reverse() {
        if (IntakeMotor.setPower !=0.0) {

        }
    }
}
