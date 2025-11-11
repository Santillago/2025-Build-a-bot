package team.gif.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Constants;
import team.gif.robot.Robot;

public class DriveForward extends Command {

    private int tick = 0;

    public DriveForward() {
        super();
        addRequirements(Robot.differentialDrive);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {}

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        /**
         * Runs the drive at Constants.DRIVE_FORWARD_AUTO_SPEED and adds a tick every
         * scheduler cycle
         */
        Robot.differentialDrive.arcadeDrive(Constants.Autos.DRIVE_FORWARD_AUTO_SPEED_PERC,0);
        tick++;
    }

    // Return true when the command should end, false if it should continue. Runs every ~20ms.
    @Override
    public boolean isFinished() {
        /**
         * 50 is the number of ticks per second, multiplied by
         * the number of seconds stored in Constants.DRIVE_FORWARD_AUTO_SECONDS
         */
        return tick >= Constants.Autos.DRIVE_FORWARD_AUTO_SECONDS;
    }

    // Called when the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
        Robot.differentialDrive.arcadeDrive(0, 0);
    }
}
