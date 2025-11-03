package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ID-11 -23 临床有效浓度对象 tdm_lin_chuang_you_xiao
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmLinChuangYouXiao extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 药品名称 */
    @Excel(name = "药品名称")
    private String yaoPinMingCheng;

    /** 适应症 */
    @Excel(name = "适应症")
    private String shiYingZheng;

    /** 有效浓度范围 */
    @Excel(name = "有效浓度范围")
    private String youXiaoNongDuFanWei;

    /** 单位 */
    @Excel(name = "单位")
    private String danWei;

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
    public void setYaoPinMingCheng(String yaoPinMingCheng) 
    {
        this.yaoPinMingCheng = yaoPinMingCheng;
    }

    public String getYaoPinMingCheng() 
    {
        return yaoPinMingCheng;
    }
    public void setShiYingZheng(String shiYingZheng) 
    {
        this.shiYingZheng = shiYingZheng;
    }

    public String getShiYingZheng() 
    {
        return shiYingZheng;
    }
    public void setYouXiaoNongDuFanWei(String youXiaoNongDuFanWei) 
    {
        this.youXiaoNongDuFanWei = youXiaoNongDuFanWei;
    }

    public String getYouXiaoNongDuFanWei() 
    {
        return youXiaoNongDuFanWei;
    }
    public void setDanWei(String danWei) 
    {
        this.danWei = danWei;
    }

    public String getDanWei() 
    {
        return danWei;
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
            .append("yaoPinMingCheng", getYaoPinMingCheng())
            .append("shiYingZheng", getShiYingZheng())
            .append("youXiaoNongDuFanWei", getYouXiaoNongDuFanWei())
            .append("danWei", getDanWei())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
