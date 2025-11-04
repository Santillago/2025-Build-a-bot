// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import team.gif.robot.commands.ArcadeDrive;
import team.gif.robot.commands.TalonSRXJoystickControl;
import team.gif.robot.subsystems.DiffDrive;
import team.gif.robot.subsystems.LimitSwitch;
import team.gif.robot.subsystems.Pneumatics;
import team.gif.robot.subsystems.SparkMAX;
import team.gif.robot.subsystems.TalonSRX;
import team.gif.robot.subsystems.drivers.Pigeon;

/**
 * The VM is configured to automatically run this class, and to call the functions corresponding to
 * each mode, as described in the TimedRobot documentation. If you change the name of this class or
 * the package after creating this project, you must also update the build.gradle file in the
 * project.
 */
public class Robot extends TimedRobot {
  private static Command autonomousCommand;
  private RobotContainer robotContainer;
  private double last;

  public static LimitSwitch limitSwitch;

  public static TalonSRX talonSRX;

  public static SparkMAX sparkMAX;

  public static Pneumatics pneumatics;

  public static DiffDrive differentialDrive;

  public static OI oi;

  public static Pigeon pigeon;

  public static UI ui;

  public static final boolean enableSwerveDebug = false;

  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
  @Override
  public void robotInit() {
    // Instantiate our RobotContainer.  This will perform all our button bindings, and put our
    // autonomous chooser on the dashboard.
    robotContainer = new RobotContainer();

    limitSwitch = new LimitSwitch();

    talonSRX = new TalonSRX();

    talonSRX.setDefaultCommand(new TalonSRXJoystickControl());

    sparkMAX = new SparkMAX();

    pigeon = new Pigeon(RobotMap.PIGEON_ID);

    pneumatics = new Pneumatics();

    differentialDrive = new DiffDrive();
    differentialDrive.setDefaultCommand(new ArcadeDrive());

    //These should be at or near the bottom
    oi = new OI();
    ui = new UI();

  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>This runs after the mode specific periodic functions, but before LiveWindow and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    // Runs the Scheduler.  This is responsible for polling buttons, adding newly-scheduled
    // commands, running already-scheduled commands, removing finished or interrupted commands,
    // and running subsystem periodic() methods.  This must be called from the robot's periodic
    // block in order for anything in the Command-based framework to work.
    CommandScheduler.getInstance().run();

    double time = Timer.getFPGATimestamp();

      /**
       * If statement to print every second
       * instead of every cycle.
       */
    if(time-last>=1){
        /**
         * Prints the limit switch state every second.
         */
        System.out.println("The state of the limit switch is: " + limitSwitch.getState());
        /**
         * Prints the pigeon heading to the console every second.
         */
        System.out.println("Pigeon Heading: " + pigeon.getCompassHeading());
        last = time;
    }

    ui.update();

  }

  /** This function is called once each time the robot enters Disabled mode. */
  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  /** This autonomous runs the autonomous command selected by your {@link RobotContainer} class. */
  @Override
  public void autonomousInit() {
      /**
       * Retrieves the auto command to be run
       */
      autonomousCommand = ui.autoChooser.getSelected();

      /**
       * Checks if there is an autonomousCommand given before scheduling
       */
      if(autonomousCommand != null){
          System.out.println("Auto Initialized: " + autonomousCommand.getName());
          autonomousCommand.schedule();
      }
      else{
          System.out.println("No Auto Selected");
      }
  }

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {
    // This makes sure that the autonomous stops running when
    // teleop starts running. If you want the autonomous to
    // continue until interrupted by another command, remove
    // this line or comment it out.
    if (autonomousCommand != null) {
      autonomousCommand.cancel();
    }
  }

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {}

  @Override
  public void testInit() {
    // Cancels all running commands at the start of test mode.
    CommandScheduler.getInstance().cancelAll();
  }

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {}

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {}

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {}
}
