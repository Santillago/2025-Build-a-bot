package team.gif.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Constants;
import team.gif.robot.Robot;

public class Drive1M extends Command {

    private double setpoint = 0.0;

    public Drive1M() {
        super();
        addRequirements(Robot.differentialDrive);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
        setpoint = Robot.differentialDrive.driveMeters2Ticks(Constants.Autos.AUTO_TARGET_METERS);
    }

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        Robot.differentialDrive.arcadeDrive(Constants.Autos.AUTO_DRIVE_METER_PERC, 0);
    }

    // Return true when the command should end, false if it should continue. Runs every ~20ms.
    @Override
    public boolean isFinished() {
        return Robot.differentialDrive.atTarget(setpoint);
    }

    // Called when the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
        Robot.differentialDrive.arcadeDrive(0, 0);
    }
}
