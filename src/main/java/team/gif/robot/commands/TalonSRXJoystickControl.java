package team.gif.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Constants;
import team.gif.robot.OI;
import team.gif.robot.Robot;
/**
public class TalonSRXJoystickControl extends Command {

    public TalonSRXJoystickControl() {
        super();
        addRequirements(Robot.talonSRX);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {}

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        /**
         * Percent is a variable for the y-axis value of
         * the left joystick.
         * Inverted because back is positive
         */
//        double percent = -Robot.oi.driver.getLeftY();
        /**
         * Sets the percent speed of the cim motor using
         * the value of the percent variable
         */
        /**
        Robot.talonSRX.setPercentSpeed(percent);
    }

    // Return true when the command should end, false if it should continue. Runs every ~20ms.
    @Override
    public boolean isFinished() {
        return false;
    }

    // Called when the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
        Robot.talonSRX.setPercentSpeed(0);
    }
}
**/