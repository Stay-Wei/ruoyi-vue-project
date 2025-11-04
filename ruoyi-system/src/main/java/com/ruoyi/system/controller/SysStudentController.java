package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SysStudent;
import com.ruoyi.system.service.ISysStudentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.ServletUtils;
import com.github.pagehelper.PageHelper;
import com.ruoyi.common.utils.sql.SqlUtil;

/**
 * 学生信息Controller
 */
@RestController
@RequestMapping("/system/student")
public class SysStudentController extends BaseController
{
    @Autowired
    private ISysStudentService sysStudentService;

    /**
     * 查询学生信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:student:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysStudent sysStudent)
    {
        // 获取排序参数
        String orderByColumn = ServletUtils.getParameter(TableSupport.ORDER_BY_COLUMN);
        String isAsc = ServletUtils.getParameter(TableSupport.IS_ASC);
        
        // 如果没有指定排序，设置默认排序：按创建时间倒序（最新的在前）
        if (StringUtils.isEmpty(orderByColumn))
        {
            orderByColumn = "createTime";
            isAsc = "desc";
        }
        
        // 构建排序字符串
        String orderBy = StringUtils.toUnderScoreCase(orderByColumn) + " " + isAsc;
        orderBy = SqlUtil.escapeOrderBySql(orderBy);
        
        // 获取分页参数
        Integer pageNum = ServletUtils.getParameterToInt(TableSupport.PAGE_NUM, 1);
        Integer pageSize = ServletUtils.getParameterToInt(TableSupport.PAGE_SIZE, 10);
        Boolean reasonable = ServletUtils.getParameterToBool(TableSupport.REASONABLE, true);
        
        // 设置分页和排序
        PageHelper.startPage(pageNum, pageSize, orderBy).setReasonable(reasonable);
        
        List<SysStudent> list = sysStudentService.selectSysStudentList(sysStudent);
        return getDataTable(list);
    }

    /**
     * 导出学生信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:student:export')")
    @Log(title = "学生信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysStudent sysStudent, @RequestParam(value = "studentIds", required = false) Long[] studentIds)
    {
        List<SysStudent> list;
        if (studentIds != null && studentIds.length > 0) {
            // 如果指定了学生ID数组，只导出选中的学生
            list = new java.util.ArrayList<>();
            for (Long studentId : studentIds) {
                SysStudent student = sysStudentService.selectSysStudentById(studentId);
                if (student != null) {
                    list.add(student);
                }
            }
        } else {
            // 否则导出所有符合条件的学生
            list = sysStudentService.selectSysStudentList(sysStudent);
        }
        ExcelUtil<SysStudent> util = new ExcelUtil<SysStudent>(SysStudent.class);
        util.exportExcel(response, list, "学生信息数据");
    }

    /**
     * 获取学生信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:student:query')")
    @GetMapping(value = "/{studentId}")
    public AjaxResult getInfo(@PathVariable("studentId") Long studentId)
    {
        return success(sysStudentService.selectSysStudentById(studentId));
    }

    /**
     * 新增学生信息
     */
    @PreAuthorize("@ss.hasPermi('system:student:add')")
    @Log(title = "学生信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysStudent sysStudent)
    {
        return toAjax(sysStudentService.insertSysStudent(sysStudent));
    }

    /**
     * 修改学生信息
     */
    @PreAuthorize("@ss.hasPermi('system:student:edit')")
    @Log(title = "学生信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysStudent sysStudent)
    {
        return toAjax(sysStudentService.updateSysStudent(sysStudent));
    }

    /**
     * 删除学生信息
     */
    @PreAuthorize("@ss.hasPermi('system:student:remove')")
    @Log(title = "学生信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{studentIds}")
    public AjaxResult remove(@PathVariable Long[] studentIds)
    {
        return toAjax(sysStudentService.deleteSysStudentByIds(studentIds));
    }
}