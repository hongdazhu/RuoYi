package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 候选药物库对象 tdm_hou_xuan_yao_wu_ku
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmHouXuanYaoWuKu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 通用名 */
    @Excel(name = "通用名")
    private String tongYongMing;

    /** CSA登记号 */
    @Excel(name = "CSA登记号")
    private String dengJiHao;

    /** 分子式 */
    @Excel(name = "分子式")
    private String fenZiShi;

    /** 分子量 */
    @Excel(name = "分子量")
    private String fenZiLiang;

    /** 主要功效 */
    @Excel(name = "主要功效")
    private String zhuYaoGongXiao;

    /** 临床试验阶段 */
    @Excel(name = "临床试验阶段")
    private String linChuangShiYan;

    /** 审核 */
    @Excel(name = "审核")
    private Long shenHe;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTongYongMing(String tongYongMing) 
    {
        this.tongYongMing = tongYongMing;
    }

    public String getTongYongMing() 
    {
        return tongYongMing;
    }
    public void setDengJiHao(String dengJiHao) 
    {
        this.dengJiHao = dengJiHao;
    }

    public String getDengJiHao() 
    {
        return dengJiHao;
    }
    public void setFenZiShi(String fenZiShi) 
    {
        this.fenZiShi = fenZiShi;
    }

    public String getFenZiShi() 
    {
        return fenZiShi;
    }
    public void setFenZiLiang(String fenZiLiang) 
    {
        this.fenZiLiang = fenZiLiang;
    }

    public String getFenZiLiang() 
    {
        return fenZiLiang;
    }
    public void setZhuYaoGongXiao(String zhuYaoGongXiao) 
    {
        this.zhuYaoGongXiao = zhuYaoGongXiao;
    }

    public String getZhuYaoGongXiao() 
    {
        return zhuYaoGongXiao;
    }
    public void setLinChuangShiYan(String linChuangShiYan) 
    {
        this.linChuangShiYan = linChuangShiYan;
    }

    public String getLinChuangShiYan() 
    {
        return linChuangShiYan;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tongYongMing", getTongYongMing())
            .append("dengJiHao", getDengJiHao())
            .append("fenZiShi", getFenZiShi())
            .append("fenZiLiang", getFenZiLiang())
            .append("zhuYaoGongXiao", getZhuYaoGongXiao())
            .append("linChuangShiYan", getLinChuangShiYan())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .append("typeId", getTypeId())
            .toString();
    }
}
