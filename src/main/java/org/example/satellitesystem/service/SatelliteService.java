package org.example.satellitesystem.service;

import org.example.satellitesystem.entity.Satellite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Service 接口定义业务逻辑的方法
 * 它不关心具体实现，只定义“做什么”
 */
public interface SatelliteService {

    // ---------- 增删改查基础方法 ----------
    /**
     * 保存（新增）一条记录
     */
    Satellite save(Satellite satellite);

    /**
     * 根据 id 删除
     */
    void deleteById(Integer id);

    /**
     * 更新（本质上也是 save，但需要确保 id 存在）
     */
    Satellite update(Satellite satellite);

    /**
     * 根据 id 查询单条
     */
    Optional<Satellite> findById(Integer id);

    // ---------- 新增的分页+搜索方法 ----------
    /**
     * 分页查询，并支持按 activity_name 模糊搜索
     * @param name      查询条件（活动名称），传 null 或空字符串则查全部
     * @param pageable  分页参数（页码从0开始，每页条数）
     * @return          分页结果 Page<Satellite>
     */
    Page<Satellite> findPage(String name, Pageable pageable);
}