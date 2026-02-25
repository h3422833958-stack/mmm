
package com.hupi.hrms.service.impl;

import com.hupi.hrms.entity.Position;
import com.hupi.hrms.mapper.PositionMapper;
import com.hupi.hrms.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {
    @Autowired
    private PositionMapper positionMapper;

    @Override
    public List<Position> findAll() {
        return positionMapper.findAll();
    }

    @Override
    public Position findById(Integer posId) {
        return positionMapper.findById(posId);
    }

    @Override
    public List<Position> findByDeptId(Integer deptId) {
        return positionMapper.findByDeptId(deptId);
    }

    @Override
    public int insert(Position position) {
        return positionMapper.insert(position);
    }

    @Override
    public int update(Position position) {
        return positionMapper.update(position);
    }

    @Override
    public int delete(Integer posId) {
        return positionMapper.delete(posId);
    }
}