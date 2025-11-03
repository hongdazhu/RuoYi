package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ID-10 -21 中药注射剂对象 tdm_zhong_yao_zhu_she_ji
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmZhongYaoZhuSheJi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 注射液名称及类型 */
    @Excel(name = "注射液名称及类型")
    private String zhuSheYeMingCheng;

    /** 主要组方 */
    @Excel(name = "主要组方")
    private String zhuYaoZuFang;

    /** 功效 */
    @Excel(name = "功效")
    private String gongXiao;

    /** 主要化学成分 */
    @Excel(name = "主要化学成分")
    private String huaXueChengFen;

    /** 致敏成分 */
    @Excel(name = "致敏成分")
    private String zhiMinChengFen;

    /** 致敏细胞 */
    @Excel(name = "致敏细胞")
    private String zhiMinXiBao;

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
    public void setZhuSheYeMingCheng(String zhuSheYeMingCheng) 
    {
        this.zhuSheYeMingCheng = zhuSheYeMingCheng;
    }

    public String getZhuSheYeMingCheng() 
    {
        return zhuSheYeMingCheng;
    }
    public void setZhuYaoZuFang(String zhuYaoZuFang) 
    {
        this.zhuYaoZuFang = zhuYaoZuFang;
    }

    public String getZhuYaoZuFang() 
    {
        return zhuYaoZuFang;
    }
    public void setGongXiao(String gongXiao) 
    {
        this.gongXiao = gongXiao;
    }

    public String getGongXiao() 
    {
        return gongXiao;
    }
    public void setHuaXueChengFen(String huaXueChengFen) 
    {
        this.huaXueChengFen = huaXueChengFen;
    }

    public String getHuaXueChengFen() 
    {
        return huaXueChengFen;
    }
    public void setZhiMinChengFen(String zhiMinChengFen) 
    {
        this.zhiMinChengFen = zhiMinChengFen;
    }

    public String getZhiMinChengFen() 
    {
        return zhiMinChengFen;
    }
    public void setZhiMinXiBao(String zhiMinXiBao) 
    {
        this.zhiMinXiBao = zhiMinXiBao;
    }

    public String getZhiMinXiBao() 
    {
        return zhiMinXiBao;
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
            .append("zhuSheYeMingCheng", getZhuSheYeMingCheng())
            .append("zhuYaoZuFang", getZhuYaoZuFang())
            .append("gongXiao", getGongXiao())
            .append("huaXueChengFen", getHuaXueChengFen())
            .append("zhiMinChengFen", getZhiMinChengFen())
            .append("zhiMinXiBao", getZhiMinXiBao())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
