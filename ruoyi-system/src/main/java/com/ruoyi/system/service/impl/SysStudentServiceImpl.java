package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysStudentMapper;
import com.ruoyi.system.domain.SysStudent;
import com.ruoyi.system.service.ISysStudentService;

/**
 * 学生信息Service业务层处理
 */
@Service
public class SysStudentServiceImpl implements ISysStudentService 
{
    @Autowired
    private SysStudentMapper sysStudentMapper;

    /**
     * 查询学生信息
     */
    @Override
    public SysStudent selectSysStudentById(Long studentId)
    {
        return sysStudentMapper.selectSysStudentById(studentId);
    }

    /**
     * 查询学生信息列表
     */
    @Override
    public List<SysStudent> selectSysStudentList(SysStudent sysStudent)
    {
        return sysStudentMapper.selectSysStudentList(sysStudent);
    }

    /**
     * 新增学生信息
     * 自动查找并设置最小可用的学生ID
     */
    @Override
    public int insertSysStudent(SysStudent sysStudent)
    {
        // 查找最小可用的学生ID
        Long nextId = findNextAvailableStudentId();
        if (nextId != null) {
            sysStudent.setStudentId(nextId);
        }
        // 如果sysStudent的studentId为null，则使用数据库自增
        return sysStudentMapper.insertSysStudent(sysStudent);
    }

    /**
     * 查找下一个可用的学生ID
     * 优先使用最小的空缺ID，如果没有空缺则使用最大ID+1
     */
    private Long findNextAvailableStudentId()
    {
        List<Long> usedIds = sysStudentMapper.selectAllStudentIds();
        Long maxId = sysStudentMapper.selectMaxStudentId();
        
        if (usedIds == null || usedIds.isEmpty()) {
            // 如果没有任何记录，从1开始
            return 1L;
        }
        
        // 查找最小的空缺ID
        for (long i = 1; i <= maxId; i++) {
            if (!usedIds.contains(i)) {
                return i;
            }
        }
        
        // 如果没有空缺，返回最大ID+1
        return maxId + 1;
    }

    /**
     * 修改学生信息
     */
    @Override
    public int updateSysStudent(SysStudent sysStudent)
    {
        return sysStudentMapper.updateSysStudent(sysStudent);
    }

    /**
     * 批量删除学生信息
     */
    @Override
    public int deleteSysStudentByIds(Long[] studentIds)
    {
        return sysStudentMapper.deleteSysStudentByIds(studentIds);
    }

    /**
     * 删除学生信息信息
     */
    @Override
    public int deleteSysStudentById(Long studentId)
    {
        return sysStudentMapper.deleteSysStudentById(studentId);
    }
}