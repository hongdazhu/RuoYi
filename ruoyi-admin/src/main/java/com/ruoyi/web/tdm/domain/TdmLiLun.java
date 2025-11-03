package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 塔板理论对象 tdm_li_lun
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmLiLun extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 塔板理论 */
    @Excel(name = "塔板理论")
    private String liLun;

    /** 理论公式 */
    @Excel(name = "理论公式")
    private String liLunGongShi;

    /** 含义 */
    @Excel(name = "含义")
    private String hanYi;

    /** 简介 */
    @Excel(name = "简介")
    private String jianJie;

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
    public void setLiLun(String liLun) 
    {
        this.liLun = liLun;
    }

    public String getLiLun() 
    {
        return liLun;
    }
    public void setLiLunGongShi(String liLunGongShi) 
    {
        this.liLunGongShi = liLunGongShi;
    }

    public String getLiLunGongShi() 
    {
        return liLunGongShi;
    }
    public void setHanYi(String hanYi) 
    {
        this.hanYi = hanYi;
    }

    public String getHanYi() 
    {
        return hanYi;
    }
    public void setJianJie(String jianJie) 
    {
        this.jianJie = jianJie;
    }

    public String getJianJie() 
    {
        return jianJie;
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
            .append("liLun", getLiLun())
            .append("liLunGongShi", getLiLunGongShi())
            .append("hanYi", getHanYi())
            .append("jianJie", getJianJie())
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
