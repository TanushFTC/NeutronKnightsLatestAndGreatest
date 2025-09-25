package org.firstinspires.ftc.robot.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robot.mechanisms.Robot;


public abstract class RobotOpMode extends OpMode {

    public Robot robot;

    @Override
    public void init() {
        robot = new Robot();
        robot.init(hardwareMap);
    }
}
