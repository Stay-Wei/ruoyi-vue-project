package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysStudent;

/**
 * 学生信息Service接口
 */
public interface ISysStudentService 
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
     * 批量删除学生信息
     */
    public int deleteSysStudentByIds(Long[] studentIds);

    /**
     * 删除学生信息信息
     */
    public int deleteSysStudentById(Long studentId);
}