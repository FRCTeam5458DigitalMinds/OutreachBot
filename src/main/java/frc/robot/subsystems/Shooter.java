package frc.robot.subsystems;

import java.util.Random;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Shooter extends SubsystemBase{

    TalonFX leftShooterMotor;
    TalonFX rightShooterMotor;

    public Shooter(){
        leftShooterMotor = new TalonFX(Constants.ShooterConstants.leftShooterMotorID);
        rightShooterMotor = new TalonFX(Constants.ShooterConstants.rightShooterMotorID);

        TalonFXConfiguration leftMotorConfig = new TalonFXConfiguration();
        TalonFXConfiguration rightMotorConfig = new TalonFXConfiguration();

        leftMotorConfig.CurrentLimits.withStatorCurrentLimit(40);
        leftMotorConfig.CurrentLimits.withStatorCurrentLimitEnable(true);

        rightMotorConfig.CurrentLimits.withStatorCurrentLimit(40);
        rightMotorConfig.CurrentLimits.withStatorCurrentLimitEnable(true);
        
        //TO DO: make one of the motors a follower and make it spin in reverse

        rightShooterMotor.setControl(new Follower(leftShooterMotor.getDeviceID(), MotorAlignmentValue.Opposed));

    }

    public Command regularShootCommand(double Speed){
        return run(() -> {
            regularShoot(Speed);
            SmartDashboard.putNumber("Shooter Speed", 0);
        });
    }
    public Command randomShootCommand(){
        return runOnce(() -> {
            randomShoot();
            
        });
    }

    public Command stopShootCommand(){
        return runOnce(() -> {
            stopShoot();
        });
    }

    public void regularShoot(double Speed){
       Speed /= 100.;
       SmartDashboard.putNumber("Shooter Speed", Speed); 
       leftShooterMotor.set(Speed);
    }
    
    public void randomShoot(){
       Random random = new Random();
       double Speed = random.nextDouble(.7, 0.91);
       SmartDashboard.putNumber("Shooter Speed", Speed); 
       leftShooterMotor.set(Speed);
    }

    public void stopShoot(){
        leftShooterMotor.set(0);
    }


}
