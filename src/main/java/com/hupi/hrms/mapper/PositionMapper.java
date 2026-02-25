// PositionMapper.java
package com.hupi.hrms.mapper;

import com.hupi.hrms.entity.Position;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PositionMapper {
    // 查询所有岗位
    List<Position> findAll();
    
    // 根据ID查询岗位
    Position findById(Integer posId);
    
    // 添加岗位
    int insert(Position position);
    
    // 更新岗位
    int update(Position position);
    
    // 删除岗位
    int delete(Integer posId);
    
    // 根据部门ID查询岗位
    List<Position> findByDeptId(Integer deptId);
}