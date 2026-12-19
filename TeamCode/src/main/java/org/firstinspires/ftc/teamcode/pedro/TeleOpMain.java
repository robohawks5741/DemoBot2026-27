package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name="TeleOp", group="Linear OpMode")
public class TeleOpMain extends LinearOpMode {
    Follower follower;
    Pose startPose = new Pose(0,0,0);
    @Override
    public void runOpMode() throws InterruptedException {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);

        waitForStart();
        while (opModeIsActive()) {
            follower.update();
            DrivePowers powers = new DrivePowers(
                    gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x
            );
            follower.manual(powers);

            telemetry.addData("Forward", gamepad1.left_stick_y);
            telemetry.addData("Strafe", gamepad1.left_stick_x);
            telemetry.addData("Turn", gamepad1.right_stick_x);
            telemetry.update();
        }
        }
}
