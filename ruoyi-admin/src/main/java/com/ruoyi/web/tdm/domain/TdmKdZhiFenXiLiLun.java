package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * KD值分析理论对象 tdm_kd_zhi_fen_xi_li_lun
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmKdZhiFenXiLiLun extends BaseEntity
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

    /** 类型 1 RBA、2 SPR、3 FRET、4 MST、5 AC */
    @Excel(name = "类型 1 RBA、2 SPR、3 FRET、4 MST、5 AC")
    private Long kdType;

    /** 模板名称 */
    @Excel(name = "模板名称")
    private String kdName;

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
    public void setKdType(Long kdType)
    {
        this.kdType = kdType;
    }

    public Long getKdType()
    {
        return kdType;
    }
    public void setKdName(String kdName)
    {
        this.kdName = kdName;
    }

    public String getKdName()
    {
        return kdName;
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
                .append("kdType", getKdType())
                .append("kdName", getKdName())
                .append("uedit", getUedit())
                .append("typeId", getTypeId())
                .append("shenHe", getShenHe())
                .toString();
    }
}