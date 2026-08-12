package frc.robot.subsystems;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.VictorSP;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class Drivetrain extends SubsystemBase{
    
    DifferentialDrive robotDrivetrain;

    private VictorSP leftMotor1;
    private VictorSP leftMotor2;
    private VictorSP rightMotor1;
    private VictorSP rightMotor2;
    
    public Drivetrain(){
        leftMotor1 = new VictorSP(0);
        leftMotor2 = new VictorSP(1);
        rightMotor1 = new VictorSP(2);
        rightMotor2 = new VictorSP(3);

        leftMotor1.addFollower(leftMotor2);
        rightMotor1.setInverted(true);
        rightMotor1.addFollower(rightMotor2);
        robotDrivetrain = new DifferentialDrive(leftMotor1, rightMotor1);
    }

    public Command driveCommand(CommandXboxController controller){
        return run( () -> {
            drive(controller);
        });
    }

    public void drive(CommandXboxController controller){
        robotDrivetrain.arcadeDrive(controller.getLeftY(), controller.getLeftX());
    }
}
