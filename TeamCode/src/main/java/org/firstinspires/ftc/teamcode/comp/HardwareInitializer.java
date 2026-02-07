package org.firstinspires.ftc.teamcode.comp;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
public class HardwareInitializer {

    //  Drive Motors
    public DcMotor FL; // Front Left
    public DcMotor FR; // Front Right
    public DcMotor BL; // Back Left
    public DcMotor BR; // Back Right

    //  Intake
    public DcMotor InF; //Intake Flywheel
    public DcMotor In; //Intake
    public CRServo CL; //Left Compliant Wheel

    //  IMU
    public IMU imu;
    //public GoBildaPinpointDriver.GoBildaOdometryPods odometryPods;

    public double getHeading() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }


    //  Vision
    //public WebcamName camera;

    //  Initialization
    public void init(HardwareMap hardwareMap) {
        //  Drive
        FL = hardwareMap.get(DcMotor.class, "FL");
        FR = hardwareMap.get(DcMotor.class, "FR");
        BL = hardwareMap.get(DcMotor.class, "BL");
        BR = hardwareMap.get(DcMotor.class, "BR");

        //  Intake
        InF = hardwareMap.get(DcMotor.class, "InF");
        InF.setDirection(DcMotor.Direction.REVERSE);
        In = hardwareMap.get(DcMotor.class, "In");
        CL = hardwareMap.get(CRServo.class, "CL");

        //  Inertial Measurement Unit (IMU)
        imu = hardwareMap.get(IMU.class,"imu");

        imu.initialize(new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                        RevHubOrientationOnRobot.UsbFacingDirection.UP
                )));

        //  Camera
        //camera = hardwareMap.get(WebcamName.class, "LogiCam");

        //  Brake behavior
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        InF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        BL.setDirection(DcMotor.Direction.REVERSE);
        FL.setDirection(DcMotor.Direction.REVERSE);
    }

    public void stopDrive() {
        FL.setPower(0);
        FR.setPower(0);
        BL.setPower(0);
        BR.setPower(0);
    }
}