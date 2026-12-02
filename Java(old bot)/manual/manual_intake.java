package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

public class manual_intake {

    private static final double INTAKE_POWER = -0.8;

    private DcMotor intakeMotor;
    private boolean intakeOn;
    private boolean toggleWasPressed;

    public void initialize(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intakeMotor.setPower(0.0);
    }

    public void update(boolean togglePressed, Telemetry telemetry) {
        if (togglePressed && !toggleWasPressed) {
            intakeOn = !intakeOn;
        }
        toggleWasPressed = togglePressed;

        intakeMotor.setPower(intakeOn ? INTAKE_POWER : 0.0);
        telemetry.addData("Intake", intakeOn ? "ON" : "OFF");
    }

    public void stop() {
        intakeOn = false;
        if (intakeMotor != null) {
            intakeMotor.setPower(0.0);
        }
    }
}