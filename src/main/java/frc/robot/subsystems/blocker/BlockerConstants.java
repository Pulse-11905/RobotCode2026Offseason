package frc.robot.subsystems.blocker;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Rotation;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.signals.MotorAlignmentValue;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;

public class BlockerConstants {
  public static final Current MAX_CURRENT = Amps.of(1);

  public static final int MOTOR_LEADER_ID = 51;
  public static final int MOTOR_FOLLOWER_ID = 47;
  public static final Voltage VOLTAGE_OPEN = Volts.of(2);
  public static final Voltage VOLTAGECLOSE = VOLTAGE_OPEN.times(-1);
  public static final MotorAlignmentValue ALIGNMENT_VALUE = MotorAlignmentValue.Opposed;
  public static final Angle OPEN_POSITION = Rotation.of(25.8);
  public static final Angle CLOSE_POSITION = Rotation.of(2);
  public static final Angle POSITION_TOLERANCE = Rotation.of(3);
}
