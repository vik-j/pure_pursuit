package org.firstinspires.ftc.teamcode.purepursuit;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.purepursuit.actions.PurePursuitAction;
import org.firstinspires.ftc.teamcode.purepursuit.math.Path;
import org.firstinspires.ftc.teamcode.purepursuit.math.Pose;
import org.firstinspires.ftc.teamcode.purepursuit.math.PurePursuit;

public class Robot {
    public MecanumDrivePurePursuit drive;
    public PurePursuit purePursuit;

    public Robot(HardwareMap hardwareMap) {
        drive = new MecanumDrivePurePursuit(hardwareMap, new Pose2d(0, 0, 0));
        purePursuit = new PurePursuit(drive);
    }

    public void setPose(Pose pose) {
        drive.localizer.setPose(pose.toPose2d());
        purePursuit.mecDrive = drive;
    }

    public Action followPath(Path path) {
        return new PurePursuitAction(purePursuit, path);
    }

    public Action followPathConstantHeading(Path path, double heading) {
        PurePursuitAction action = new PurePursuitAction(purePursuit, path);
        action.setConstantHeading(heading);
        return action;
    }

    public Action followPathReversed(Path path) {
        PurePursuitAction action = new PurePursuitAction(purePursuit, path);
        action.setReversed(true);
        return action;
    }
}
