package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 中药方剂对象 tdm_zhong_yao_fang_ji
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmZhongYaoFangJi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 名称 */
    @Excel(name = "名称")
    private String mingCheng;

    /** 处方 */
    @Excel(name = "处方")
    private String chuFang;

    /** 制法 */
    @Excel(name = "制法")
    private String zhiFa;

    /** 功能主治 */
    @Excel(name = "功能主治")
    private String gongNengZhuZhi;

    /** 用法用量 */
    @Excel(name = "用法用量")
    private String yongFaYongLiang;

    /** 摘录 */
    @Excel(name = "摘录")
    private String zhaiLu;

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
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setMingCheng(String mingCheng) 
    {
        this.mingCheng = mingCheng;
    }

    public String getMingCheng() 
    {
        return mingCheng;
    }
    public void setChuFang(String chuFang) 
    {
        this.chuFang = chuFang;
    }

    public String getChuFang() 
    {
        return chuFang;
    }
    public void setZhiFa(String zhiFa) 
    {
        this.zhiFa = zhiFa;
    }

    public String getZhiFa() 
    {
        return zhiFa;
    }
    public void setGongNengZhuZhi(String gongNengZhuZhi) 
    {
        this.gongNengZhuZhi = gongNengZhuZhi;
    }

    public String getGongNengZhuZhi() 
    {
        return gongNengZhuZhi;
    }
    public void setYongFaYongLiang(String yongFaYongLiang) 
    {
        this.yongFaYongLiang = yongFaYongLiang;
    }

    public String getYongFaYongLiang() 
    {
        return yongFaYongLiang;
    }
    public void setZhaiLu(String zhaiLu) 
    {
        this.zhaiLu = zhaiLu;
    }

    public String getZhaiLu() 
    {
        return zhaiLu;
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
            .append("typeId", getTypeId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("mingCheng", getMingCheng())
            .append("chuFang", getChuFang())
            .append("zhiFa", getZhiFa())
            .append("gongNengZhuZhi", getGongNengZhuZhi())
            .append("yongFaYongLiang", getYongFaYongLiang())
            .append("zhaiLu", getZhaiLu())
            .append("shenHe", getShenHe())
            .toString();
    }
}
