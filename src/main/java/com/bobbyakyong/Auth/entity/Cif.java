package com.bobbyakyong.Auth.entity;/*
 * Copyright (c) 2025 Bobby Akyong
 * Author: Bobby Akyong
 *
 * This file is part of Auth.
 * Licensed under the MIT License.
 */

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Cif extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cifCode;

    @Column(nullable = false)
    private String cifName;

    @Column(nullable = false)
    private String cifPhone;

    @Column(nullable = false, unique = true)
    private String cifEmail;

    private String cifDescription;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status cifStatus;

    // Relationship ke User
    @OneToMany(mappedBy = "cif", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CifUser> cifUsers = new ArrayList<>();

    @OneToMany(mappedBy = "cif", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Role> roles = new ArrayList<>();


    // getters & setters...

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCifCode() {
        return cifCode;
    }

    public void setCifCode(String cifCode) {
        this.cifCode = cifCode;
    }

    public String getCifName() {
        return cifName;
    }

    public void setCifName(String cifName) {
        this.cifName = cifName;
    }

    public String getCifPhone() {
        return cifPhone;
    }

    public void setCifPhone(String cifPhone) {
        this.cifPhone = cifPhone;
    }

    public String getCifEmail() {
        return cifEmail;
    }

    public void setCifEmail(String cifEmail) {
        this.cifEmail = cifEmail;
    }

    public String getCifDescription() {
        return cifDescription;
    }

    public void setCifDescription(String cifDescription) {
        this.cifDescription = cifDescription;
    }

    public Status getCifStatus() {
        return cifStatus;
    }

    public void setCifStatus(Status cifStatus) {
        this.cifStatus = cifStatus;
    }

    public List<CifUser> getCifUsers() {
        return cifUsers;
    }

    public void setCifUsers(List<CifUser> cifUsers) {
        this.cifUsers = cifUsers;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
}
