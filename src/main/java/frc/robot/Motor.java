package frc.robot;


import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MotorK;

@Logged
public class Motor extends SubsystemBase {
    TalonFX talon = new TalonFX(MotorK.motorId);
    // TalonFX follow = new TalonFX(MotorK.followerId);

    public Motor() {
        configTalons();
    }

    public void configTalons() {
        talon.getConfigurator().apply(new TalonFXConfiguration()); //Factory Reset
        talon.setNeutralMode(NeutralModeValue.Coast);
        // follow.getConfigurator().apply(new TalonFXConfiguration()); //Factory Reset

        // follow.setControl(new StrictFollower(talon.getDeviceID()));
    }

    public Command setRPM(AngularVelocity rpm) {
        return runOnce(() -> talon.setControl(new VelocityVoltage(rpm)));
    }

    public AngularVelocity getRPM() {
        return talon.getVelocity().getValue().div(60);
    }

    public void stop() {
        talon.setControl(new NeutralOut());
    }

    /**
     * Sets the volts of the motors
     * @param volts speed of the motor in volts
     */
    public Command setVoltage(Voltage volts) { // Probably not needed
        VoltageOut request = new VoltageOut(volts);
        return runOnce(() -> talon.setControl(request)).withName("Set Voltage");
    }
}
