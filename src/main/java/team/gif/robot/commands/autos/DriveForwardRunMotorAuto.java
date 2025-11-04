package team.gif.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

public class DriveForwardRunMotorAuto extends SequentialCommandGroup {

   public DriveForwardRunMotorAuto(){
       addCommands(new DriveForward(), new MoveMotor());
   }

}
