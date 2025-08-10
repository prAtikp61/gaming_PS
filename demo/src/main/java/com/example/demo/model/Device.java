package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cafe_id", nullable = false)
    private Cafe cafe;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeviceType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeviceStatus status;

    @OneToOne(mappedBy = "device")
    private Booking activeBooking;


    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cafe getCafe() {
        return cafe;
    }

    public void setCafe(Cafe cafe) {
        this.cafe = cafe;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DeviceType getType() {
        return type;
    }

    public void setType(DeviceType type) {
        this.type = type;
    }

    public DeviceStatus getStatus() {
        return status;
    }

    public void setStatus(DeviceStatus status) {
        this.status = status;
    }

    public Booking getActiveBooking() {
        return activeBooking;
    }

    public void setActiveBooking(Booking activeBooking) {
        this.activeBooking = activeBooking;
    }

    @Transient
    public long getTimeRemainingInMinutes() {
        if (this.activeBooking != null && this.status == DeviceStatus.IN_USE && this.activeBooking.getEndTime() != null) {
            long diff = java.time.Duration.between(java.time.LocalDateTime.now(), this.activeBooking.getEndTime()).toMinutes();
            return Math.max(0, diff);
        }
        return 0;
    }
}
