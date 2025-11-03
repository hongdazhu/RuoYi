package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 *  ID-05 -23 化合物库对象 tdm_hua_he_wu_ku
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmHuaHeWuKu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 通用名 */
    @Excel(name = "通用名")
    private String tongYongMing;

    /** CAS登记号 */
    @Excel(name = "CAS登记号")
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
            .append("tongYongMing", getTongYongMing())
            .append("dengJiHao", getDengJiHao())
            .append("fenZiShi", getFenZiShi())
            .append("fenZiLiang", getFenZiLiang())
            .append("zhuYaoGongXiao", getZhuYaoGongXiao())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .toString();
    }
}
