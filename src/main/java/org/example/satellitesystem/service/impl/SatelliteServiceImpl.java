package org.example.satellitesystem.service.impl;

import org.example.satellitesystem.entity.Satellite;
import org.example.satellitesystem.repository.SatelliteRepository;
import org.example.satellitesystem.service.SatelliteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Optional;

/**
 * Service 实现类：实现接口中定义的所有方法
 * @Service 注解让 Spring 自动管理这个 bean
 */
@Service
public class SatelliteServiceImpl implements SatelliteService {

    @Autowired
    private SatelliteRepository satelliteRepository;

    // ---------- 基础 CRUD 实现 ----------
    @Override
    public Satellite save(Satellite satellite) {
        // 直接调用 JPA 提供的 save 方法
        return satelliteRepository.save(satellite);
    }

    @Override
    public void deleteById(Integer id) {
        satelliteRepository.deleteById(id);
    }

    @Override
    public Satellite update(Satellite satellite) {
        // 简单做法：先判断是否存在，存在则更新，否则抛异常
        if (satelliteRepository.existsById(satellite.getActivityId())) {
            return satelliteRepository.save(satellite);
        }
        throw new RuntimeException("要更新的记录不存在，id=" + satellite.getActivityId());
    }

    @Override
    public Optional<Satellite> findById(Integer id) {
        return satelliteRepository.findById(id);
    }

    // ---------- 分页+搜索的实现 ----------
    @Override
    public Page<Satellite> findPage(String name, Pageable pageable) {
        // 如果 name 有内容，则调用模糊查询；否则查询全部
        if (StringUtils.hasText(name)) {
            return satelliteRepository.findByActivityNameContaining(name, pageable);
        } else {
            return satelliteRepository.findAll(pageable);
        }
    }
}