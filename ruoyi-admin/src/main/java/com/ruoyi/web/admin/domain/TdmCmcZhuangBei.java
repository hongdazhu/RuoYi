package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CMC装备对象 tdm_cmc_zhuang_bei
 * 
 * @author ly
 * @date 2022-03-10
 */
public class TdmCmcZhuangBei extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 1:CMC 复杂体系目标分析仪 2: 中药注射液类过敏物分析仪3:配体/受体作用分析仪 4:CMC 2D/TDM仪 */
    @Excel(name = "1:CMC 复杂体系目标分析仪 2: 中药注射液类过敏物分析仪3:配体/受体作用分析仪 4:CMC 2D/TDM仪")
    private Long yiQiLeiXing;

    /** 仪器图片 */
    @Excel(name = "仪器图片")
    private String yiQiTuPian;

    /** 仪器用途及简要介绍 */
    @Excel(name = "仪器用途及简要介绍")
    private String yiQiYongTu;

    /** 创建人id */
    @Excel(name = "创建人id")
    private String createById;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人id */
    @Excel(name = "修改人id")
    private String updateById;

    /** 修改人 */
    @Excel(name = "修改人")
    private String updateByName;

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
    public void setYiQiLeiXing(Long yiQiLeiXing) 
    {
        this.yiQiLeiXing = yiQiLeiXing;
    }

    public Long getYiQiLeiXing() 
    {
        return yiQiLeiXing;
    }
    public void setYiQiTuPian(String yiQiTuPian) 
    {
        this.yiQiTuPian = yiQiTuPian;
    }

    public String getYiQiTuPian() 
    {
        return yiQiTuPian;
    }
    public void setYiQiYongTu(String yiQiYongTu) 
    {
        this.yiQiYongTu = yiQiYongTu;
    }

    public String getYiQiYongTu() 
    {
        return yiQiYongTu;
    }
    public void setCreateById(String createById) 
    {
        this.createById = createById;
    }

    public String getCreateById() 
    {
        return createById;
    }
    public void setCreateByName(String createByName) 
    {
        this.createByName = createByName;
    }

    public String getCreateByName() 
    {
        return createByName;
    }
    public void setUpdateById(String updateById) 
    {
        this.updateById = updateById;
    }

    public String getUpdateById() 
    {
        return updateById;
    }
    public void setUpdateByName(String updateByName) 
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName() 
    {
        return updateByName;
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
            .append("yiQiLeiXing", getYiQiLeiXing())
            .append("yiQiTuPian", getYiQiTuPian())
            .append("yiQiYongTu", getYiQiYongTu())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
