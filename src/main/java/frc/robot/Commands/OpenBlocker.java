package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.blocker.Blocker;

public class OpenBlocker extends Command {
  private final Blocker m_blocker;

  public OpenBlocker(Blocker blocker) {
    m_blocker = blocker;

    this.addRequirements(blocker);
  }

  @Override
  public void initialize() {
    m_blocker.open();
  }

  @Override
  public boolean isFinished() {
    return m_blocker.isOpen();
  }

  @Override
  public void end(boolean interrupted) {
    m_blocker.stop();
  }
}
