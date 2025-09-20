// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems;

import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.RobotMap;

public class SparkMAX extends SubsystemBase {
    private SparkMax neoMotor;
    private SparkMaxConfig neoMotorConfig;

    public SparkMAX() {
        neoMotor = new SparkMax(RobotMap.SPARKMAX_ID, SparkLowLevel.MotorType.kBrushless);
        neoMotorConfig = new SparkMaxConfig();
        neoMotorConfig.idleMode(SparkBaseConfig.IdleMode.kBrake);
        neoMotor.configure(neoMotorConfig, SparkBase.ResetMode.kResetSafeParameters, SparkBase.PersistMode.kPersistParameters);
    }

    /**
     * Sets the voltage of the neo motor using voltage control.
     * @param voltage is a double for volts
     */
    public void setVoltage(double voltage) {
        neoMotor.setVoltage(voltage);
    }

}
