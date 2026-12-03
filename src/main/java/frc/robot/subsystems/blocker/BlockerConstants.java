package frc.robot.subsystems.blocker;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.signals.MotorAlignmentValue;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;

public class BlockerConstants {
  public static final Current MaxCurrent = Amps.of(1);

  public static final int motorLeaderId = 1;
  public static final int motorFollowerId = 2;
  public static final Voltage voltageOpen = Volts.of(2);
  public static final Voltage voltageClose = voltageOpen.times(-1);
  public static final MotorAlignmentValue AlignmentValue = MotorAlignmentValue.Opposed;
}
