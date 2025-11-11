package team.gif.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Constants;
import team.gif.robot.Robot;

public class MoveMotor extends Command {

    private int tick = 0;

    public MoveMotor() {
        super();
        addRequirements(Robot.talonSRX);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {}

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        Robot.talonSRX.setPercentSpeed(Constants.Autos.AUTO_TALON_MOTOR_SPEED_PERC);
        tick++;
    }

    // Return true when the command should end, false if it should continue. Runs every ~20ms.
    @Override
    public boolean isFinished() {
        return tick >= Constants.Autos.AUTO_TALON_MOTOR_SECONDS;
    }

    // Called when the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
        Robot.talonSRX.setPercentSpeed(0);
    }
}
