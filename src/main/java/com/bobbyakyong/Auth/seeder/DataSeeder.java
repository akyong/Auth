package com.bobbyakyong.Auth.seeder;/*
 * Copyright (c) 2025 Bobby Akyong
 * Author: Bobby Akyong
 *
 * This file is part of Auth.
 * Licensed under the MIT License.
 */
import com.bobbyakyong.Auth.entity.Menu;
import com.bobbyakyong.Auth.repository.MenuRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Component public class DataSeeder implements CommandLineRunner {
    private final MenuRepository menuRepository;

    public DataSeeder(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    @Override
    public void run(String... args) {
        if (menuRepository.count() == 0) {
            // Level 1
            Menu home = new Menu();
            home.setName("Home");
            home.setPath("/");
            menuRepository.save(home);

            Menu setting = new Menu();
            setting.setName("Setting");
            menuRepository.save(setting);

            // Level 2 under Setting
            Menu changePass = new Menu();
            changePass.setName("Change Password");
            changePass.setPath("/change-password");
            changePass.setParent(setting);
            menuRepository.save(changePass);

            Menu user = new Menu();
            user.setName("User");
            user.setPath("/user");
            menuRepository.save(user);
        }
    }
}