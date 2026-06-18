package org.example.satellitesystem.repository;

import org.example.satellitesystem.entity.Satellite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository 负责与数据库交互
 * 继承 JpaRepository 后，自带 save、findById、deleteById、findAll 等基础方法
 * 我们只需声明额外的查询方法
 */
@Repository
public interface SatelliteRepository extends JpaRepository<Satellite, Integer> {

    /**
     * 分页查询 + 按 activity_name 模糊搜索（推荐方式：方法命名规则）
     * 方法名 findBy + 字段名 + Containing 会自动生成 LIKE '%xxx%' 的查询
     * Pageable 对象包含了页码和每页条数
     */
    Page<Satellite> findByActivityNameContaining(String activityName, Pageable pageable);

    // 如果你不喜欢这种命名方式，也可以用 @Query 显式写 JPQL，例如：
    // @Query("SELECT s FROM Satellite s WHERE s.activityName LIKE %:name%")
    // Page<Satellite> searchByName(@Param("name") String name, Pageable pageable);
}