package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 本草纲目对象 tdm_ben_cao_gang_mu
 * 
 * @author ly
 * @date 2022-03-10
 */
public class TdmBenCaoGangMu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Integer id;

    /** 10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物 */
    @Excel(name = "10:通用 1001：复杂体系  1002：肿瘤药物   100101：过敏物")
    private String typeId;

    /** 释名 */
    @Excel(name = "释名")
    private String shiMing;

    /** 气味 */
    @Excel(name = "气味")
    private String qiWei;

    /** 主治 */
    @Excel(name = "主治")
    private String zhuZhi;

    /** 审核 */
    @Excel(name = "审核")
    private Integer shenHe;

    public void setId(Integer id) 
    {
        this.id = id;
    }

    public Integer getId() 
    {
        return id;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setShiMing(String shiMing) 
    {
        this.shiMing = shiMing;
    }

    public String getShiMing() 
    {
        return shiMing;
    }
    public void setQiWei(String qiWei) 
    {
        this.qiWei = qiWei;
    }

    public String getQiWei() 
    {
        return qiWei;
    }
    public void setZhuZhi(String zhuZhi) 
    {
        this.zhuZhi = zhuZhi;
    }

    public String getZhuZhi() 
    {
        return zhuZhi;
    }
    public void setShenHe(Integer shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Integer getShenHe() 
    {
        return shenHe;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("typeId", getTypeId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("shiMing", getShiMing())
            .append("qiWei", getQiWei())
            .append("zhuZhi", getZhuZhi())
            .append("shenHe", getShenHe())
            .toString();
    }
}
