// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkFlexConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.Constants;
import team.gif.robot.RobotMap;

public class sparkFlex extends SubsystemBase {
    private SparkFlex sparkFlex;
    private SparkFlexConfig sparkFlexConfig;
    private SparkClosedLoopController sparkPID;
    private RelativeEncoder neoEncoder;

    public sparkFlex() {
        sparkFlex = new SparkFlex(RobotMap.SPARKFLEX_ID, SparkLowLevel.MotorType.kBrushless);
        sparkFlexConfig = new SparkFlexConfig();
        neoEncoder = sparkFlex.getEncoder();
        sparkPID = sparkFlex.getClosedLoopController();
        sparkFlexConfig.idleMode(SparkFlexConfig.IdleMode.kBrake);
        /**
         * Set PID constants for the spark PID control
         */
        sparkFlexConfig.closedLoop.pid(Constants.SPARK_MOTOR_kP, Constants.SPARK_MOTOR_kI, 0.0);
        /**
         * Configure factory defaults
         */
        sparkFlex.configure(sparkFlexConfig, SparkMax.ResetMode.kResetSafeParameters, SparkMax.PersistMode.kPersistParameters);

    }

    /**
     * Sets the voltage of the neo motor using voltage control.
     * @param voltage is a double for volts
     */
    public void setVoltage(double voltage) {
        sparkFlex.setVoltage(voltage);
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
