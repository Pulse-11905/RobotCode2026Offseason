package frc.robot.subsystems.blocker;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

@Logged
public class Blocker extends SubsystemBase {
  private final TalonFX m_motorLeader = new TalonFX(BlockerConstants.MOTOR_LEADER_ID);
  private final TalonFX m_motorFollower = new TalonFX(BlockerConstants.MOTOR_FOLLOWER_ID);
  final VoltageOut m_request = new VoltageOut(0);
  StatusSignal<Current> statorCurrentSignal = m_motorLeader.getStatorCurrent();
  StatusSignal<Angle> angelSignal = m_motorLeader.getPosition();

  public Blocker() {
    m_motorFollower.setControl(
        new Follower(BlockerConstants.MOTOR_LEADER_ID, BlockerConstants.ALIGNMENT_VALUE));
  }

  public void open() {
    setVoltage(BlockerConstants.VOLTAGE_OPEN);
  }

  public void close() {
    setVoltage(BlockerConstants.VOLTAGECLOSE);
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

  public Angle getAngle() {
    return angelSignal.refresh().getValue();
  }

  public boolean hasEnded() {
    return getStatorCurrent().gt(BlockerConstants.MAX_CURRENT);
  }

  public boolean isOpen() {
    return getAngle().isNear(BlockerConstants.OPEN_POSITION, BlockerConstants.POSITION_TOLERANCE);
  }

  public boolean isClosed() {
    return getAngle().isNear(BlockerConstants.CLOSE_POSITION, BlockerConstants.POSITION_TOLERANCE);
  }
}
