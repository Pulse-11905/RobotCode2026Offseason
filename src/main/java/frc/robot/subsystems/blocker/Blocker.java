package frc.robot.subsystems.blocker;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Blocker extends SubsystemBase {
  private final TalonFX m_motorLeader = new TalonFX(BlockerConstants.motorLeaderId);
  private final TalonFX m_motorFollower = new TalonFX(BlockerConstants.motorFollowerId);
  final VoltageOut m_request = new VoltageOut(0);
  StatusSignal<Current> statorCurrentSignal = m_motorLeader.getStatorCurrent();

  public Blocker() {
    m_motorFollower.setControl(
        new Follower(BlockerConstants.motorLeaderId, BlockerConstants.AlignmentValue));
  }

  public void open() {
    setVoltage(BlockerConstants.voltageOpen);
  }

  public void close() {
    setVoltage(BlockerConstants.voltageClose);
  }

  public void stop() {
    m_motorLeader.stopMotor();
  }

  public void setVoltage(Voltage voltage) {
    m_motorLeader.setControl(m_request.withOutput(voltage));
  }

  public Current getStatorCurrent() {
    return statorCurrentSignal.refresh().getValue();
  }

  public boolean hasEnded() {
    return getStatorCurrent().gt(BlockerConstants.MaxCurrent);
  }
}
