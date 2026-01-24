package team.gif.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Robot;

public class SparkFlexDroppingVoltage extends Command {

    public SparkFlexDroppingVoltage() {
        super();
        addRequirements(Robot.sparkFlex); // uncomment
    }
    double volts = 3.6;
    double timer = 0;
    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
        timer = 0;
        volts = 3.6;
    }

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        timer++;
        if(timer%75 ==0){
            volts -= 0.6;
        }

        Robot.sparkFlex.setVoltage(volts);
    }

    // Return true when the command should end, false if it should continue. Runs every ~20ms.
    @Override
    public boolean isFinished() {
        return false;
    }

    // Called when the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
        Robot.sparkFlex.setVoltage(0);
    }
}
