package team.gif.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import team.gif.robot.Constants;
import team.gif.robot.Robot;

public class TalonSRXReverse extends Command {

    public TalonSRXReverse() {
        super();
       // addRequirements(Robot.talonSRX);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {}

    // Called every time the scheduler runs (~20ms) while the command is scheduled
    @Override
    public void execute() {
        /**
         * If the limit switch getState method returns true, the power applied to the CIM motor
         * is cut in half.
         * If not, the CIM motor runs as usual.
         */
//        if(Robot.limitSwitch.getState()){
//            Robot.talonSRX.setPercentSpeed(-Constants.TALON_MOTOR_SPEED_PERC /2);
//        }
//        else
//            Robot.talonSRX.setPercentSpeed(-Constants.TALON_MOTOR_SPEED_PERC);
    }

    // Return true when the command should end, false if it should continue. Runs every ~20ms.
    @Override
    public boolean isFinished() {
        return false;
    }

    // Called when the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
        //Robot.talonSRX.setPercentSpeed(0);
    }
}
