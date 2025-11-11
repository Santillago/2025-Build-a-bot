// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
    /**
     * For the real robot, constants should include what subsystem they're for.
     * Include units as well (Percent, Voltage, RPM, etc)
     */
    public static final double TALON_MOTOR_SPEED_PERC = 0.2;
    public static final double SPARK_MOTOR_VOLTAGE = 2.5;
    public static final double SPARK_MOTOR_RPM = 60;
    public static final double SPARK_MOTOR_kP = 0.00085;
    public static final double SPARK_MOTOR_kI = 0.00000005;

    public static final class Autos{
        public static final double DRIVE_FORWARD_AUTO_SECONDS = (3) * 50;
        public static final double DRIVE_FORWARD_AUTO_SPEED_PERC = 0.1;
        public static final double AUTO_TALON_MOTOR_SECONDS = (1) * 50;
        public static final double AUTO_TALON_MOTOR_SPEED_PERC = 0.1;
        public static final double AUTO_TARGET_METERS = 1.0;
        public static final double AUTO_DRIVE_METER_PERC = 0.1;
    }

    public static final class Drive{
        /**
         * 5-inch diameter
         */
        public static final double SRX_ENCODER_METERS_PER_TICK = (Math.PI*0.127) / 4096;
        public static final double SRX_ENCODER_METERS_IN_TICKS = 1/((Math.PI*0.127) % 4096);
    }
}
