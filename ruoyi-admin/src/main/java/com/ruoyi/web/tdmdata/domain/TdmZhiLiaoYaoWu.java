package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * id-11  -23  治疗药物检测对象 tdm_zhi_liao_yao_wu
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmZhiLiaoYaoWu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 药品名称 */
    @Excel(name = "药品名称")
    private String yaoPinMingCheng;

    /** 有效性靶值Cmin(ng/mL) */
    @Excel(name = "有效性靶值Cmin(ng/mL)")
    private String youXiaoXingBaZhi;

    /** 毒性靶值Cmax(ng/mL) */
    @Excel(name = "毒性靶值Cmax(ng/mL)")
    private String duXingBaZhi;

    /** 通用名 */
    @Excel(name = "通用名")
    private String tongYongMing;

    /** 英文名称 */
    @Excel(name = "英文名称")
    private String yingWenMingChen;

    /** 测定时间 */
    @Excel(name = "测定时间")
    private String ceDingShiJian;

    /** 测定浓度 */
    @Excel(name = "测定浓度")
    private String ceDingNongDu;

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
    public void setYouXiaoXingBaZhi(String youXiaoXingBaZhi) 
    {
        this.youXiaoXingBaZhi = youXiaoXingBaZhi;
    }

    public String getYouXiaoXingBaZhi() 
    {
        return youXiaoXingBaZhi;
    }
    public void setDuXingBaZhi(String duXingBaZhi) 
    {
        this.duXingBaZhi = duXingBaZhi;
    }

    public String getDuXingBaZhi() 
    {
        return duXingBaZhi;
    }
    public void setTongYongMing(String tongYongMing) 
    {
        this.tongYongMing = tongYongMing;
    }

    public String getTongYongMing() 
    {
        return tongYongMing;
    }
    public void setYingWenMingChen(String yingWenMingChen) 
    {
        this.yingWenMingChen = yingWenMingChen;
    }

    public String getYingWenMingChen() 
    {
        return yingWenMingChen;
    }
    public void setCeDingShiJian(String ceDingShiJian) 
    {
        this.ceDingShiJian = ceDingShiJian;
    }

    public String getCeDingShiJian() 
    {
        return ceDingShiJian;
    }
    public void setCeDingNongDu(String ceDingNongDu) 
    {
        this.ceDingNongDu = ceDingNongDu;
    }

    public String getCeDingNongDu() 
    {
        return ceDingNongDu;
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
            .append("youXiaoXingBaZhi", getYouXiaoXingBaZhi())
            .append("duXingBaZhi", getDuXingBaZhi())
            .append("tongYongMing", getTongYongMing())
            .append("yingWenMingChen", getYingWenMingChen())
            .append("ceDingShiJian", getCeDingShiJian())
            .append("ceDingNongDu", getCeDingNongDu())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
