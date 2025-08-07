package com.pm.skyhelper.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;


@Document
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SystemMotorDetails {

        @DocumentReference(lazy = true)
        @Id
        private Long id;

        @JsonProperty("time")
        private String time;

        @JsonProperty("updated_by_app")
        private Integer updatedByApp;

        @JsonProperty("connection_status")
        private String connectionStatus;

        @JsonProperty("clientip_port")
        private String clientIpPort;

        @JsonProperty("imei")
        private String imei;

        @JsonProperty("motor")
        private String motor;

        @JsonProperty("phase")
        private Integer phase;

        @JsonProperty("l1_volt")
        private Integer l1Volt;

        @JsonProperty("l2_volt")
        private Integer l2Volt;

        @JsonProperty("l3_volt")
        private Integer l3Volt;

        @JsonProperty("motor_status")
        private String motorStatus;

        @JsonProperty("l1_amps")
        private Integer l1Amps;

        @JsonProperty("l2_amps")
        private Integer l2Amps;

        @JsonProperty("l3_amps")
        private Integer l3Amps;

        @JsonProperty("runtime")
        private String runtime;

        @JsonProperty("dueto_low_volt")
        private String duetoLowVolt;

        @JsonProperty("dueto_high_volt")
        private String duetoHighVolt;

        @JsonProperty("dueto_different_volt")
        private String duetoDifferentVolt;

        @JsonProperty("dueto_amps_problem")
        private String duetoAmpsProblem;

        @JsonProperty("dueto_dry_load")
        private String duetoDryLoad;

        @JsonProperty("dueto_overload")
        private String duetoOverload;

        @JsonProperty("error_amps_l1")
        private Integer errorAmpsL1;

        @JsonProperty("error_amps_l2")
        private Integer errorAmpsL2;

        @JsonProperty("error_amps_l3")
        private Integer errorAmpsL3;

        @JsonProperty("mode")
        private String mode;

        @JsonProperty("auto_status_mobilemode")
        private String autoStatusMobileMode;

        @JsonProperty("1p_status_mobilemode")
        private String onePStatusMobileMode;

        @JsonProperty("auto_status_manualmode")
        private String autoStatusManualMode;

        @JsonProperty("1p_status_manualmode")
        private String onePStatusManualMode;

        @JsonProperty("cyclic_timer_status")
        private String cyclicTimerStatus;

        @JsonProperty("present_cyclic_timer")
        private String presentCyclicTimer;

        @JsonProperty("set_cyclic_timer_on")
        private String setCyclicTimerOn;

        @JsonProperty("set_cyclic_timer_off")
        private String setCyclicTimerOff;

        @JsonProperty("run_timer_status")
        private String runTimerStatus;

        @JsonProperty("present_run_timer")
        private String presentRunTimer;

        @JsonProperty("set_run_timer")
        private String setRunTimer;

        @JsonProperty("l1_error_volt")
        private Integer l1ErrorVolt;

        @JsonProperty("l2_error_volt")
        private Integer l2ErrorVolt;

        @JsonProperty("l3_error_volt")
        private Integer l3ErrorVolt;

        @JsonProperty("stop_timer")
        private String stopTimer;

        @JsonProperty("dryrun_restart_timer_status")
        private String dryrunRestartTimerStatus;

        @JsonProperty("present_dryrun_timer")
        private String presentDryrunTimer;

        @JsonProperty("set_dryrun_timer")
        private String setDryrunTimer;

        @JsonProperty("double_motor_status")
        private String doubleMotorStatus;

        @JsonProperty("runtime_swap_status")
        private String runtimeSwapStatus;

        @JsonProperty("dryrun_timer_swap_status")
        private String dryrunTimerSwapStatus;

        @JsonProperty("number_of_motors")
        private Integer numberOfMotors;

        @JsonProperty("signal_strength")
        private Integer signalStrength;

        @JsonProperty("valve_status")
        private String valveStatus;

        @JsonProperty("kit_version")
        private String kitVersion;

        @JsonProperty("mobile_operator_name")
        private String mobileOperatorName;

        @JsonProperty("modem_model")
        private String modemModel;

        @JsonProperty("mobile_network_type")
        private String mobileNetworkType;

        @JsonProperty("fertilizer_status")
        private String fertilizerStatus;

        @JsonProperty("waterlevel_sensor_count")
        private Integer waterlevelSensorCount;

        @JsonProperty("waterlevel1_percent")
        private Integer waterlevel1Percent;

        @JsonProperty("waterlevel1_high_level")
        private Integer waterlevel1HighLevel;

        @JsonProperty("waterlevel1_low_level")
        private Integer waterlevel1LowLevel;

        @JsonProperty("waterlevel1_sensor_status")
        private String waterlevel1SensorStatus;

        @JsonProperty("waterlevel2_percent")
        private Integer waterlevel2Percent;

        @JsonProperty("waterlevel2_high_level")
        private Integer waterlevel2HighLevel;

        @JsonProperty("waterlevel2_low_level")
        private Integer waterlevel2LowLevel;

        @JsonProperty("waterlevel2_sensor_status")
        private String waterlevel2SensorStatus;

        @JsonProperty("updated_columns")
        private String updatedColumns;

        @JsonProperty("timen")
        private String timen;


        // Add constructors, getters and setters here


        @Override
        public String toString() {
                return "SystemMotorDetails{" +
                        "id=" + id +
                        ", time='" + time + '\'' +
                        ", updatedByApp=" + updatedByApp +
                        ", connectionStatus='" + connectionStatus + '\'' +
                        ", clientIpPort='" + clientIpPort + '\'' +
                        ", imei='" + imei + '\'' +
                        ", motor='" + motor + '\'' +
                        ", phase=" + phase +
                        ", l1Volt=" + l1Volt +
                        ", l2Volt=" + l2Volt +
                        ", l3Volt=" + l3Volt +
                        ", motorStatus='" + motorStatus + '\'' +
                        ", l1Amps=" + l1Amps +
                        ", l2Amps=" + l2Amps +
                        ", l3Amps=" + l3Amps +
                        ", runtime='" + runtime + '\'' +
                        ", duetoLowVolt='" + duetoLowVolt + '\'' +
                        ", duetoHighVolt='" + duetoHighVolt + '\'' +
                        ", duetoDifferentVolt='" + duetoDifferentVolt + '\'' +
                        ", duetoAmpsProblem='" + duetoAmpsProblem + '\'' +
                        ", duetoDryLoad='" + duetoDryLoad + '\'' +
                        ", duetoOverload='" + duetoOverload + '\'' +
                        ", errorAmpsL1=" + errorAmpsL1 +
                        ", errorAmpsL2=" + errorAmpsL2 +
                        ", errorAmpsL3=" + errorAmpsL3 +
                        ", mode='" + mode + '\'' +
                        ", autoStatusMobileMode='" + autoStatusMobileMode + '\'' +
                        ", onePStatusMobileMode='" + onePStatusMobileMode + '\'' +
                        ", autoStatusManualMode='" + autoStatusManualMode + '\'' +
                        ", onePStatusManualMode='" + onePStatusManualMode + '\'' +
                        ", cyclicTimerStatus='" + cyclicTimerStatus + '\'' +
                        ", presentCyclicTimer='" + presentCyclicTimer + '\'' +
                        ", setCyclicTimerOn='" + setCyclicTimerOn + '\'' +
                        ", setCyclicTimerOff='" + setCyclicTimerOff + '\'' +
                        ", runTimerStatus='" + runTimerStatus + '\'' +
                        ", presentRunTimer='" + presentRunTimer + '\'' +
                        ", setRunTimer='" + setRunTimer + '\'' +
                        ", l1ErrorVolt=" + l1ErrorVolt +
                        ", l2ErrorVolt=" + l2ErrorVolt +
                        ", l3ErrorVolt=" + l3ErrorVolt +
                        ", stopTimer='" + stopTimer + '\'' +
                        ", dryrunRestartTimerStatus='" + dryrunRestartTimerStatus + '\'' +
                        ", presentDryrunTimer='" + presentDryrunTimer + '\'' +
                        ", setDryrunTimer='" + setDryrunTimer + '\'' +
                        ", doubleMotorStatus='" + doubleMotorStatus + '\'' +
                        ", runtimeSwapStatus='" + runtimeSwapStatus + '\'' +
                        ", dryrunTimerSwapStatus='" + dryrunTimerSwapStatus + '\'' +
                        ", numberOfMotors=" + numberOfMotors +
                        ", signalStrength=" + signalStrength +
                        ", valveStatus='" + valveStatus + '\'' +
                        ", kitVersion='" + kitVersion + '\'' +
                        ", mobileOperatorName='" + mobileOperatorName + '\'' +
                        ", modemModel='" + modemModel + '\'' +
                        ", mobileNetworkType='" + mobileNetworkType + '\'' +
                        ", fertilizerStatus='" + fertilizerStatus + '\'' +
                        ", waterlevelSensorCount=" + waterlevelSensorCount +
                        ", waterlevel1Percent=" + waterlevel1Percent +
                        ", waterlevel1HighLevel=" + waterlevel1HighLevel +
                        ", waterlevel1LowLevel=" + waterlevel1LowLevel +
                        ", waterlevel1SensorStatus='" + waterlevel1SensorStatus + '\'' +
                        ", waterlevel2Percent=" + waterlevel2Percent +
                        ", waterlevel2HighLevel=" + waterlevel2HighLevel +
                        ", waterlevel2LowLevel=" + waterlevel2LowLevel +
                        ", waterlevel2SensorStatus='" + waterlevel2SensorStatus + '\'' +
                        ", updatedColumns='" + updatedColumns + '\'' +
                        ", timen='" + timen + '\'' +
                        '}';
        }
}
