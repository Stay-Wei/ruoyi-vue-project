package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysStudent;

/**
 * 学生信息Mapper接口
 */
public interface SysStudentMapper 
{
    /**
     * 查询学生信息
     */
    public SysStudent selectSysStudentById(Long studentId);

    /**
     * 查询学生信息列表
     */
    public List<SysStudent> selectSysStudentList(SysStudent sysStudent);

    /**
     * 新增学生信息
     */
    public int insertSysStudent(SysStudent sysStudent);

    /**
     * 修改学生信息
     */
    public int updateSysStudent(SysStudent sysStudent);

    /**
     * 删除学生信息
     */
    public int deleteSysStudentById(Long studentId);

    /**
     * 批量删除学生信息
     */
    public int deleteSysStudentByIds(Long[] studentIds);

    /**
     * 查询当前所有学生ID（用于查找空缺）
     */
    public List<Long> selectAllStudentIds();

    /**
     * 查询最大学生ID
     */
    public Long selectMaxStudentId();
}