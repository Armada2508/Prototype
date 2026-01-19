package frc.robot;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;

public class Routines {
    public static Command setRPM(Motor motor, DoubleSupplier speed) {
        return motor.setRPM(RotationsPerSecond.of(speed.getAsDouble() / 60));
    }

    public static Command increaseRPM(Motor motor) {
        return motor.setRPM(motor.getRPM().plus(RotationsPerSecond.of(250).div(60)));
    }

    public static Command decreaseRPM(Motor motor) {
        return motor.setRPM(motor.getRPM().minus(RotationsPerSecond.of(250).div(60)));
    }
}
