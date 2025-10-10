// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems;

import edu.wpi.first.wpilibj.DoubleSolenoid;
import edu.wpi.first.wpilibj.PneumaticsModuleType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Pneumatics extends SubsystemBase {
    private DoubleSolenoid doubleSolenoid;

    public Pneumatics() {
        /**
         * Using CTREPCM because we have a PCM.
         */
        doubleSolenoid = new DoubleSolenoid(PneumaticsModuleType.CTREPCM, 2, 3);
        doubleSolenoid.set(DoubleSolenoid.Value.kForward);
    }

    /**
     * Toggles the double solenoid forward
     */
    public void toggleDoubleSolenoidForward(){
        doubleSolenoid.toggle();
    }

    /**
     * Toggles the double solenoid backward
     */
    public void toggleDoubleSolenoidReverse(){
        doubleSolenoid.set(DoubleSolenoid.Value.kReverse);
    }

}
