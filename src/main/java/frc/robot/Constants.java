package frc.robot;

import com.ctre.phoenix6.configs.Slot0Configs;

public class Constants {
    public static final int controllerPort = 0;

    public class MotorK {
        public static final int motorId = 3;
        // public static final int followerId = 2;

        public static final Slot0Configs pid = new Slot0Configs()
        .withKP(0)
        .withKD(0)
        .withKS(0)
        .withKV(0);
    }
}
