package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.blocker.Blocker;

public class CloseBlocker extends Command {
  private final Blocker m_blocker;

  public CloseBlocker(Blocker blocker) {
    m_blocker = blocker;

    this.addRequirements(blocker);
  }

  @Override
  public void initialize() {
    m_blocker.close();
  }

  @Override
  public boolean isFinished() {
    return m_blocker.isClosed();
  }

  @Override
  public void end(boolean interrupted) {
    m_blocker.stop();
  }
}
