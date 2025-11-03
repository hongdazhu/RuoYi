package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * id_11   -24  药物相互作用对象 tdm_yao_wu_xiang_hu
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmYaoWuXiangHu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 药品名称 */
    @Excel(name = "药品名称")
    private String yaoPinMingCheng;

    /** 受其他药物的影响 */
    @Excel(name = "受其他药物的影响")
    private String shouYaoWuYingXiang;

    /** 对其他药物的影响 */
    @Excel(name = "对其他药物的影响")
    private String duiYaoWuYingXiang;

    /** 通用名 */
    @Excel(name = "通用名")
    private String tongYongMing;

    /** 英文名称 */
    @Excel(name = "英文名称")
    private String yingWenMingChen;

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
    public void setShouYaoWuYingXiang(String shouYaoWuYingXiang) 
    {
        this.shouYaoWuYingXiang = shouYaoWuYingXiang;
    }

    public String getShouYaoWuYingXiang() 
    {
        return shouYaoWuYingXiang;
    }
    public void setDuiYaoWuYingXiang(String duiYaoWuYingXiang) 
    {
        this.duiYaoWuYingXiang = duiYaoWuYingXiang;
    }

    public String getDuiYaoWuYingXiang() 
    {
        return duiYaoWuYingXiang;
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
            .append("shouYaoWuYingXiang", getShouYaoWuYingXiang())
            .append("duiYaoWuYingXiang", getDuiYaoWuYingXiang())
            .append("tongYongMing", getTongYongMing())
            .append("yingWenMingChen", getYingWenMingChen())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
