package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;

public class DrivingScaler extends Command{
    private final double m_scaler;
    private boolean m_activated = false;
    public DrivingScaler(double scaler) {
        m_scaler = scaler;
    }
     @Override
     public void initialize() {
         m_activated = true;

     }

     @Override
     public void end(boolean interrupted) {
         m_activated = false;
     }

     public double getScale(){
        return m_activated ? m_scaler : 1.0;
     }
}
