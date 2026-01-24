package team.gif.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Constants;
import team.gif.robot.Robot;

public class SparkMAXSetVoltage extends Command {

    public SparkMAXSetVoltage() {
        super();
        addRequirements(Robot.sparkFlex);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {}

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        /**
         * Sets the voltage of the neo motor
         * to the constant NEO_MOTOR_VOLTAGE,
         * stored in the constants file
         */
        //Robot.sparkFlex.setVoltage(Constants.SPARK_MOTOR_VOLTAGE);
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
