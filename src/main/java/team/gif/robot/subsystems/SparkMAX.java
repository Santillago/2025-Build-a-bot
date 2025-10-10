// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.Constants;
import team.gif.robot.RobotMap;

public class SparkMAX extends SubsystemBase {
    private SparkMax neoMotor;
    private SparkMaxConfig neoMotorConfig;
    public SparkClosedLoopController sparkPID;
    public RelativeEncoder neoEncoder;

    public SparkMAX() {
        neoMotor = new SparkMax(RobotMap.SPARKMAX_ID, SparkLowLevel.MotorType.kBrushless);
        neoMotorConfig = new SparkMaxConfig();
        neoEncoder = neoMotor.getEncoder();
        sparkPID = neoMotor.getClosedLoopController();
        neoMotorConfig.idleMode(SparkMaxConfig.IdleMode.kBrake);
        /**
         * Set PID constants for the spark PID control
         */
        neoMotorConfig.closedLoop.pid(Constants.NEO_MOTOR_kP, Constants.NEO_MOTOR_kI, 0.0);
        /**
         * Configure factory defaults
         */
        neoMotor.configure(neoMotorConfig, SparkMax.ResetMode.kResetSafeParameters, SparkMax.PersistMode.kPersistParameters);

    }

    /**
     * Sets the voltage of the neo motor using voltage control.
     * @param voltage is a double for volts
     */
    public void setVoltage(double voltage) {
        neoMotor.setVoltage(voltage);
    }

    /**
     * Sets the RPM of the neo motor using velocity control
     * @param RPM is a double for the RPM
     */
    public void setRPM(double RPM) {
        sparkPID.setReference(RPM, SparkMax.ControlType.kVelocity, ClosedLoopSlot.kSlot0, 0.000);
    }

    /**
     * @return a double of the RPM as read by the built-in neo motor encoder
     */
    public double getRPM(){
        return neoEncoder.getVelocity();
    }
}
