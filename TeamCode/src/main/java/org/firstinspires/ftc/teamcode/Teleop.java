package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Wraith Master TeleOp")
public class Teleop extends LinearOpMode {

    // Drive Motors
    public DcMotorEx frontLeft;
    public DcMotorEx frontRight;
    public DcMotorEx backLeft;
    public DcMotorEx backRight;

    // Mechanism Motors
    public DcMotorEx intake;
    public DcMotorEx flywheel1;
    public DcMotorEx flywheel2;

    //Servo
    public Servo shooterdirection1;
    public Servo shooterdirection2;
    public Servo flower;


    @Override
    public void runOpMode() {
        // Initialize Drive Motors
        frontLeft  = hardwareMap.get(DcMotorEx.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
        backLeft   = hardwareMap.get(DcMotorEx.class, "backLeft");
        backRight  = hardwareMap.get(DcMotorEx.class, "backRight");

        // Initialize Mechanism Motors
        intake    = hardwareMap.get(DcMotorEx.class, "intake");
        flywheel1 = hardwareMap.get(DcMotorEx.class, "flywheel1");
        flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");

        // Initialize Servos
        shooterdirection1 = hardwareMap.get(Servo.class, "shooterdirection1");
        shooterdirection2 = hardwareMap.get(Servo.class, "shooterdirection2");
        flower            = hardwareMap.get(Servo.class, "flower");

        // Left-side drive motors are mirrored
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        // Optional: brake when stick is neutral
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive())
        {





            // --- 1. MECANUM DRIVE LOGIC ---
            double drive  = -gamepad1.left_stick_y;
            double strafe =  gamepad1.left_stick_x;
            double turn   =  gamepad1.right_stick_x;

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

            // --- 2. INTAKE & FLYWHEEL LOGIC ---

            // Always have flywheels on
            flywheel1.setPower(0.3);
            flywheel2.setPower(0.3);
            intake.setPower(0.0);





            if (gamepad1.x)
            {
                //shoot
                flywheel1.setPower(1.0);
                flywheel2.setPower(1.0);
                intake.setPower(0.3);
            }
            else if (gamepad1.a)
            {
                //intake
                intake.setPower(1.0);
                flywheel1.setPower(0.3);
                flywheel2.setPower(0.3);
            }
            else if(gamepad1.b)
            {
                intake.setPower(-0.5);
            }


            // Servo angle change

            if(gamepad1.dpad_up)
            {
                shooterdirection2.setPosition(0.5);
                shooterdirection1.setPosition(0.5);
            }
            else if(gamepad1.dpad_right)
            {
                //shooter aims to the right
                shooterdirection2.setPosition(0.65);
                shooterdirection1.setPosition(0.65);
            }
            else if(gamepad1.dpad_left)
            {
                //shooter aims to the left
                shooterdirection2.setPosition(0.35);
                shooterdirection1.setPosition(0.35);
            }

            if(gamepad1.dpad_down)
            {
                //flower down
                flower.setPosition(0.5);
            }
            else
            {
                //flower up
                flower.setPosition(0.0);
            }















            // --- 3. TELEMETRY ---
            telemetry.addData("Drive Power", "fl: %.2f, fr: %.2f, bl: %.2f, br: %.2f",
                    frontLeft.getPower(), frontRight.getPower(), backLeft.getPower(), backRight.getPower());
            telemetry.addData("Intake Power", "%.2f", intake.getPower());
            telemetry.addData("Shooter Power", "f1: %.2f, f2: %.2f",
                    flywheel1.getPower(), flywheel2.getPower());
            telemetry.update();
        }
    }
}