package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 实验向导对象 tdm_shi_yan_xiang_dao
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmShiYanXiangDao extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人 */
    @Excel(name = "修改人")
    private String updateByName;

    /** 类型 1 前沿分析、2 相对标准法、3 热力学研究、4 计量置换法、5 竞争置换法 */
    @Excel(name = "类型 1 前沿分析、2 相对标准法、3 热力学研究、4 计量置换法、5 竞争置换法")
    private Long xiangLei;

    /** 模板名称 */
    @Excel(name = "模板名称")
    private String xiangName;

    /** 模板内容 */
    @Excel(name = "模板内容")
    private String uedit;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 审核 */
    @Excel(name = "审核")
    private Long shenHe;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setCreateByName(String createByName)
    {
        this.createByName = createByName;
    }

    public String getCreateByName()
    {
        return createByName;
    }
    public void setUpdateByName(String updateByName)
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName()
    {
        return updateByName;
    }
    public void setXiangLei(Long xiangLei)
    {
        this.xiangLei = xiangLei;
    }

    public Long getXiangLei()
    {
        return xiangLei;
    }
    public void setXiangName(String xiangName)
    {
        this.xiangName = xiangName;
    }

    public String getXiangName()
    {
        return xiangName;
    }
    public void setUedit(String uedit)
    {
        this.uedit = uedit;
    }

    public String getUedit()
    {
        return uedit;
    }
    public void setTypeId(String typeId)
    {
        this.typeId = typeId;
    }

    public String getTypeId()
    {
        return typeId;
    }
    public void setShenHe(Long shenHe)
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe()
    {
        return shenHe;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("createByName", getCreateByName())
                .append("createTime", getCreateTime())
                .append("updateByName", getUpdateByName())
                .append("updateTime", getUpdateTime())
                .append("xiangLei", getXiangLei())
                .append("xiangName", getXiangName())
                .append("uedit", getUedit())
                .append("typeId", getTypeId())
                .append("shenHe", getShenHe())
                .toString();
    }
}