package com.bobbyakyong.Auth.repository;/*
 * Copyright (c) 2025 Bobby Akyong
 * Author: Bobby Akyong
 *
 * This file is part of Auth.
 * Licensed under the MIT License.
 */

import com.bobbyakyong.Auth.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Long> {

}
