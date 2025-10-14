// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.RobotMap;

public class TalonSRX extends SubsystemBase {

    private WPI_TalonSRX talonSRX;

    public TalonSRX() {
        talonSRX = new WPI_TalonSRX(RobotMap.TALON_ID);
        talonSRX.configFactoryDefault();
        talonSRX.setNeutralMode(NeutralMode.Brake);
    }

    /**
     * setPercentSpeed sets the speed of the cimMotor using percent control mode.
     * @param percent is a double from -1 to 1
     */
    public void setPercentSpeed(double percent){
        talonSRX.set(ControlMode.PercentOutput, percent);
    }

}
