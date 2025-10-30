package com.ruoyi.system.domain;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;
/**
● 学生信息对象 sys_student
 */
public class SysStudent extends BaseEntity
{
 private static final long serialVersionUID = 1L; /** 学生ID */
 private Long studentId; /** 学号 */
 @Excel(name = "学号")
 private String studentNo; /** 姓名 */
 @Excel(name = "姓名")
 private String name; /** 性别（0男 1女） */
 @Excel(name = "性别", readConverterExp = "0=男,1=女")
 private String gender; /** 入学日期 */
 @Excel(name = "入学日期", width = 30, dateFormat = "yyyy-MM-dd")
 private Date enrollmentDate; /** 专业 */
 @Excel(name = "专业")
 private String major; /** 头像路径 */
 private String avatar; public Long getStudentId() {
 return studentId;
 } public void setStudentId(Long studentId) {
 this.studentId = studentId;
 } public String getStudentNo() {
 return studentNo;
 } public void setStudentNo(String studentNo) {
 this.studentNo = studentNo;
 } public String getName() {
 return name;
 } public void setName(String name) {
 this.name = name;
 } public String getGender() {
 return gender;
 } public void setGender(String gender) {
 this.gender = gender;
 } public Date getEnrollmentDate() {
 return enrollmentDate;
 } public void setEnrollmentDate(Date enrollmentDate) {
 this.enrollmentDate = enrollmentDate;
 } public String getMajor() {
 return major;
 } public void setMajor(String major) {
 this.major = major;
 } public String getAvatar() {
 return avatar;
 } public void setAvatar(String avatar) {
 this.avatar = avatar;
 } @Override
 public String toString() {
 return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
     .append("studentId", getStudentId())
     .append("studentNo", getStudentNo())
     .append("name", getName())
     .append("gender", getGender())
     .append("enrollmentDate", getEnrollmentDate())
     .append("major", getMajor())
     .append("avatar", getAvatar())
     .append("createBy", getCreateBy())
     .append("createTime", getCreateTime())
     .append("updateBy", getUpdateBy())
     .append("updateTime", getUpdateTime())
     .append("remark", getRemark())
     .toString();
 }
}