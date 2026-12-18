package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name = "Wraith Basic Auto")
public class Auto extends LinearOpMode {

    // Drive motors
    public DcMotorEx frontLeft;
    public DcMotorEx frontRight;
    public DcMotorEx backLeft;
    public DcMotorEx backRight;

    // Mechanism motors
    public DcMotorEx intake;
    public DcMotorEx flywheel1;
    public DcMotorEx flywheel2;

    // Servos
    public Servo shooterdirection1;
    public Servo shooterdirection2;
    public Servo flower;

    @Override
    public void runOpMode() {
        // Initialize drive motors
        frontLeft  = hardwareMap.get(DcMotorEx.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
        backLeft   = hardwareMap.get(DcMotorEx.class, "backLeft");
        backRight  = hardwareMap.get(DcMotorEx.class, "backRight");

        // Initialize mechanism motors
        intake    = hardwareMap.get(DcMotorEx.class, "intake");
        flywheel1 = hardwareMap.get(DcMotorEx.class, "flywheel1");
        flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");

        // Initialize servos
        shooterdirection1 = hardwareMap.get(Servo.class, "shooterdirection1");
        shooterdirection2 = hardwareMap.get(Servo.class, "shooterdirection2");
        flower            = hardwareMap.get(Servo.class, "flower");

        // Left-side drive motors are mirrored
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        // Brake when power is 0
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Starting servo positions
        shooterdirection1.setPosition(0.5);
        shooterdirection2.setPosition(0.5);
        flower.setPosition(0.0);

        // Idle flywheels and keep intake off
        flywheel1.setPower(0.3);
        flywheel2.setPower(0.3);
        intake.setPower(0.0);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            // 1. Shoot for 1 second

            flywheel1.setPower(0.5);
            flywheel2.setPower(0.5);
            intake.setPower(0.5);
            sleep(100);
            flywheel1.setPower(1.0);
            flywheel2.setPower(1.0);

            // 2. Stop feeding and return flywheels to idle
            intake.setPower(0.0);
            flywheel1.setPower(0.3);
            flywheel2.setPower(0.3);

            // 3. Strafe left at 40% power for 1 second using Mecanum drive logic
            setMecanumDrive(0.0, -0.4, 0.0);
            sleep(1000);

            // 4. Stop all drive motors
            setMecanumDrive(0.0, 0.0, 0.0);
        }
    }

    private void setMecanumDrive(double drive, double strafe, double turn) {
        double fl = drive + strafe + turn;
        double fr = drive - strafe - turn;
        double bl = drive - strafe + turn;
        double br = drive + strafe - turn;

        double max = Math.max(1.0, Math.max(
                Math.max(Math.abs(fl), Math.abs(fr)),
                Math.max(Math.abs(bl), Math.abs(br))));

        frontLeft.setPower(fl / max);
        frontRight.setPower(fr / max);
        backLeft.setPower(bl / max);
        backRight.setPower(br / max);
    }
}