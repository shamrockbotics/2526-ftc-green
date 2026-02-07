package org.firstinspires.ftc.teamcode.comp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.vision.VisionPortal;

@TeleOp(name = "Manual Drive", group = "Competition")
public class RobotTeleOp extends OpMode {

    private HardwareInitializer robot = new HardwareInitializer();

    private VisionPortal portal;

    @Override
    public void init() {
        robot.init(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();
    }

    @Override
    public void loop() {

        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        double botHeading = -robot.getHeading();

        double rotX = x * Math.cos(botHeading) - y * Math.sin(botHeading);
        double rotY = x * Math.sin(botHeading) + y * Math.cos(botHeading);

        rotX *= 1.1; // optional strafing correction

        double fl = rotY + rotX + rx;
        double fr = rotY - rotX - rx;
        double bl = rotY - rotX + rx;
        double br = rotY + rotX - rx;

        // Normalize
        double max = Math.max(1.0, Math.max(Math.abs(fl),
                Math.max(Math.abs(fr), Math.max(Math.abs(bl), Math.abs(br)))));

        fl /= max;
        fr /= max;
        bl /= max;
        br /= max;

        // Send Power (75% cap)
        robot.FL.setPower(fl);
        robot.FR.setPower(fr);
        robot.BL.setPower(bl);
        robot.BR.setPower(br);

        //  Intake
        double shoot;
        double power;
        if (gamepad1.left_bumper) {
            shoot = 1.0;
        } else {
            shoot = 0.0;
        }
        if (gamepad1.right_bumper) {
            power = 0.5;
        } else {
            power = 0.0;
        }
        robot.InF.setPower(2*power);
        robot.In.setPower(.5*shoot);
        robot.CL.setPower(.5*power);

        //telemetry.addData("Launcher Angle Power", robot.A);
        telemetry.addData("Launcher Active", gamepad1.right_bumper);
        telemetry.addData("Intake Active", gamepad1.left_bumper);
        telemetry.update();
    }
}
