package org.example.satellitesystem.entity;

import jakarta.persistence.*;
import java.time.LocalDate;   // DATE 类型用 LocalDate

/**
 * 实体类，对应数据库表 entertainment_table
 * 每一个字段都映射到表中的一列
 */
@Entity
@Table(name = "entertainment_table")   // 指定表名，必须与数据库完全一致
public class Satellite {

    // 主键，自增（如果你的表主键不是自增，去掉 strategy）
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id")
    private Integer activityId;

    // 活动名称
    @Column(name = "activity_name", length = 45)
    private String activityName;

    // 活动地区
    @Column(name = "activity_area", length = 45)
    private String activityArea;

    // 活动开始时间（注意列名是 activity_start_time）
    @Column(name = "activity_start_time")
    private LocalDate activityStartTime;

    // 交付方式
    @Column(name = "delivery", length = 45)
    private String delivery;

    // 活动性质
    @Column(name = "activity_nature", length = 45)
    private String activityNature;


    // 特殊资源
    @Column(name = "special_resources", length = 45)
    private String specialResources;

    // 活动形式
    @Column(name = "activity_form", length = 45)
    private String activityForm;

    // 活动结束时间
    @Column(name = "activity_end_time")
    private LocalDate activityEndTime;

    // ========== Getter 和 Setter ==========
    // 注意：每个属性都必须有 getter 和 setter，否则 JPA 无法操作
    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }

    public String getActivityName() { return activityName; }
    public void setActivityName(String activityName) { this.activityName = activityName; }

    public String getActivityArea() { return activityArea; }
    public void setActivityArea(String activityArea) { this.activityArea = activityArea; }

    public LocalDate getActivityStartTime() { return activityStartTime; }
    public void setActivityStartTime(LocalDate activityStartTime) { this.activityStartTime = activityStartTime; }

    public String getDelivery() { return delivery; }
    public void setDelivery(String delivery) { this.delivery = delivery; }

    public String getActivityNature() { return activityNature; }
    public void setActivityNature(String activityNature) { this.activityNature = activityNature; }

    public String getSpecialResources() { return specialResources; }
    public void setSpecialResources(String specialResources) { this.specialResources = specialResources; }

    public String getActivityForm() { return activityForm; }
    public void setActivityForm(String activityForm) { this.activityForm = activityForm; }

    public LocalDate getActivityEndTime() { return activityEndTime; }
    public void setActivityEndTime(LocalDate activityEndTime) { this.activityEndTime = activityEndTime; }
}