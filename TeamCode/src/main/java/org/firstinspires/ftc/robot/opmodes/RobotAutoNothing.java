
package org.firstinspires.ftc.robot.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous
public class RobotAutoNothing extends RobotOpMode {

    private boolean ran = false;
    public void loop() {
//        this does nothing
        if(!ran){

            ran = true;



        }
        robot.drivetrain.updateOdo(telemetry);
    }

}
