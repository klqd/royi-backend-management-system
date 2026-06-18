package org.example.satellitesystem.controller;

import org.example.satellitesystem.common.Result;
import org.example.satellitesystem.entity.Satellite;
import org.example.satellitesystem.service.SatelliteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * 卫星活动管理 Controller
 *
 * 统一接口前缀：
 * /api/satellite
 *
 * 功能：
 * 1、新增
 * 2、删除
 * 3、修改
 * 4、分页查询
 * 5、详情查询
 */
@RestController
@RequestMapping("/api/satellite")
public class SatelliteController {

    @Autowired
    private SatelliteService satelliteService;

    /**
     * 新增活动
     *
     * 请求方式：
     * POST
     *
     * 请求地址：
     * /api/satellite/add
     *
     * 请求参数：
     * {
     *     "activityName":"联合演习",
     *     "activityArea":"太平洋"
     * }
     */
    @PostMapping("/add")
    public Result<Satellite> add(
            @RequestBody Satellite satellite) {

        Satellite result =
                satelliteService.save(satellite);

        return Result.success(result);
    }

    /**
     * 删除活动
     *
     * 请求方式：
     * DELETE
     *
     * 请求地址：
     * /api/satellite/delete/1
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(
            @PathVariable Integer id) {

        satelliteService.deleteById(id);

        return Result.success();
    }

    /**
     * 修改活动
     *
     * 请求方式：
     * PUT
     *
     * 请求地址：
     * /api/satellite/update
     *
     * 请求体必须携带主键ID
     */
    @PutMapping("/update")
    public Result<Satellite> update(
            @RequestBody Satellite satellite) {

        Satellite result =
                satelliteService.update(satellite);

        return Result.success(result);
    }

    /**
     * 分页查询
     *
     * 请求方式：
     * GET
     *
     * 请求示例：
     *
     * /api/satellite/list?pageNum=1&pageSize=10
     *
     * /api/satellite/list?pageNum=1&pageSize=10
     * &activityName=演习
     *
     * 参数说明：
     * pageNum      当前页
     * pageSize     每页条数
     * activityName 活动名称（模糊查询）
     */
    @GetMapping("/list")
    public Result<Page<Satellite>> list(

            @RequestParam(defaultValue = "1")
            Integer pageNum,

            @RequestParam(defaultValue = "10")
            Integer pageSize,

            @RequestParam(required = false)
            String activityName) {

        // Spring Data JPA页码从0开始
        Pageable pageable =
                PageRequest.of(
                        pageNum - 1,
                        pageSize
                );

        Page<Satellite> page =
                satelliteService.findPage(
                        activityName,
                        pageable
                );

        return Result.success(page);
    }

    /**
     * 查询详情
     *
     * 请求方式：
     * GET
     *
     * 请求地址：
     * /api/satellite/detail/1
     */
    @GetMapping("/detail/{id}")
    public Result<Satellite> detail(
            @PathVariable Integer id) {

        Optional<Satellite> optional =
                satelliteService.findById(id);

        return optional
                .map(Result::success)
                .orElse(Result.error("数据不存在"));
    }
}