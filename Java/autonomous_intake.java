package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class autonomous_intake {

    private static final double INTAKE_POWER = -0.8;

    private DcMotor intakeMotor;

    public void initialize(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setPower(0.0);
    }

    public void startIntaking() {
        intakeMotor.setPower(INTAKE_POWER);
    }

    public void stop() {
        if (intakeMotor != null) {
            intakeMotor.setPower(0.0);
        }
    }
}
