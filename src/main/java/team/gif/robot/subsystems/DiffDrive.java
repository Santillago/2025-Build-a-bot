// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this projec

package team.gif.robot.subsystems;

import com.ctre.phoenix.motorcontrol.FeedbackDevice;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.Constants;
import team.gif.robot.RobotMap;

public class DiffDrive extends SubsystemBase {

    private WPI_TalonSRX flMotor;
    private WPI_TalonSRX frMotor;
    private WPI_TalonSRX rlMotor;
    private WPI_TalonSRX rrMotor;
    private DifferentialDrive differentialDrive;

    public DiffDrive() {

        /**
         * Create motor objects in constructor
         */
        flMotor = new WPI_TalonSRX(RobotMap.FL_TALON);
        frMotor = new WPI_TalonSRX(RobotMap.FR_TALON);
        rlMotor = new WPI_TalonSRX(RobotMap.RL_TALON);
        rrMotor = new WPI_TalonSRX(RobotMap.RR_TALON);

        /**
         * Set-up encoder
         * I'm assuming we're using the SRX Mag Encoder
         */
        flMotor.configSelectedFeedbackSensor(FeedbackDevice.CTRE_MagEncoder_Relative);
        frMotor.configSelectedFeedbackSensor(FeedbackDevice.CTRE_MagEncoder_Relative);

        /**
         * Leave configs as factory defaults
         */
        flMotor.configFactoryDefault();
        frMotor.configFactoryDefault();
        rlMotor.configFactoryDefault();
        rrMotor.configFactoryDefault();

        /**
         * Set the motor's idle mode to brake
         * because I don't think it's a good idea
         * to have them in Coast
         */
        flMotor.setNeutralMode(NeutralMode.Brake);
        frMotor.setNeutralMode(NeutralMode.Brake);
        rlMotor.setNeutralMode(NeutralMode.Brake);
        rrMotor.setNeutralMode(NeutralMode.Brake);

        /**
         * Rear motors will have the same output as the
         * motor in front of it.
         */
        rlMotor.follow(flMotor);
        rrMotor.follow(frMotor);

    }

    public void tankDrive(double leftSpeed, double rightSpeed) {
        differentialDrive.tankDrive(leftSpeed, rightSpeed);
    }

    /**
     * Square inputs is set to false for PID control
     * Make sure to square them again (with the same sign)
     */
    public void arcadeDrive(double speed, double rotationRate){
        differentialDrive.arcadeDrive(speed, rotationRate, false);
    }

    public double driveMeters2Ticks(double targetMeters){
        return Constants.Drive.SRX_ENCODER_METERS_IN_TICKS * targetMeters;
    }

    public boolean atTarget(double target){
        return flMotor.getSelectedSensorPosition() >= target && frMotor.getSelectedSensorPosition() >= target;
    }
}
