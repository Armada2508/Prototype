// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class Robot extends TimedRobot {
    @Logged(name="Motor")
    Motor motor = new Motor();
    CommandXboxController controller = new CommandXboxController(Constants.controllerPort);

    boolean isVoltage = false;

    public Robot() {
        configureBindings();
        motor.stop();
    }
    
    public void configureBindings() {
        controller.povUp().onTrue(Routines.increaseRPM(motor));
        controller.povDown().onTrue(Routines.decreaseRPM(motor));
    }

    

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();
    }

}
