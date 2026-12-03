package frc.robot.Commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.blocker.Blocker;

public class CloseBlocker extends Command {
  private final Blocker m_Blocker;

  public CloseBlocker(Blocker blocker) {
    m_Blocker = blocker;

    this.addRequirements(blocker);
  }

  @Override
  public void initialize() {
    m_Blocker.close();
  }

  @Override
  public boolean isFinished() {
    return m_Blocker.hasEnded();
  }

  @Override
  public void end(boolean interrupted) {
    m_Blocker.stop();
  }
}
