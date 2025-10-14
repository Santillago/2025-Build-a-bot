// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.Robot;
import team.gif.robot.RobotMap;

public class LimitSwitch extends SubsystemBase {

    private static DigitalInput limitSwitch;

    public LimitSwitch() {
        limitSwitch = new DigitalInput(RobotMap.LIMIT_SWITCH_ID);
    }

    /**
     * @return the state of the limit switch as a boolean
     */
    public boolean getState(){
        return limitSwitch.get();
    }

}
