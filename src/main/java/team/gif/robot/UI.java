package team.gif.robot;

import edu.wpi.first.wpilibj.shuffleboard.BuiltInWidgets;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.commands.autos.Drive1M;
import team.gif.robot.commands.autos.DriveForward;
import team.gif.robot.commands.autos.DriveForwardRunMotorAuto;
import team.gif.robot.subsystems.LimitSwitch;

public class UI {
    /**
     *  Widgets (e.g. gyro, text, True/False flags),
     *  buttons (e.g. SmartDashboard.putData("Reset", new ResetHeading()); ),
     *  and Chooser options (e.g. auto mode, auto delay)
     *
     *  Placed in SmartDashboard network table
     *  After dashboard loads for the first time, manually move items from network table onto respective dashboard tab
     *  and save file as "YYYY elastic-layout.json"
     */

    public final SendableChooser<Command> autoChooser = new SendableChooser<>();

    public UI() {
        /**
         * Creates a shuffleboard tab object for a tab named "Build-a-Bot 2025"
         */
        ShuffleboardTab tab = Shuffleboard.getTab("Build-a-Bot 2025");

        /**
         * Displays the return value of the method getState() in the limitSwitch file
         * Displays as a BooleanBox in Shuffleboard.
         */
        tab
                .addBoolean("Limit Switch", () -> Robot.limitSwitch.getState())
                .withWidget(BuiltInWidgets.kBooleanBox);
        /**
         * Displays the pigeon heading in the Shuffleboard using the existing addToShuffleboard method
         */
        Robot.pigeon.addToShuffleboard("Build-a-Bot 2025", "Heading");
        /**
         * Display NEO RPM for debugging (should be 60)
         */
        tab.addDouble("NEO RPM", Robot.sparkMAX::getRPM);
        /**
         * Add options for auto chooser
         */
        autoChooser.setDefaultOption("None", null);
        autoChooser.addOption("Move Forward", new DriveForward());
        autoChooser.addOption("Move Forward/Run Motor", new DriveForwardRunMotorAuto());
        autoChooser.addOption("Move 1 Meter", new Drive1M());
        SmartDashboard.putData("Auto Chooser", autoChooser);
    }

    /**
     * Widgets which are updated periodically should be placed here
     *
     * Convenient way to format a number is to use putString w/ format:
     *     SmartDashboard.putString("Elevator", String.format("%11.2f", Elevator.getPosition());
     */
    public void update() {
        //Example
        //SmartDashboard.putNumber("Climber Position", Robot.elevator.getPosition())
    }
}
