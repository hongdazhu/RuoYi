package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配方颗粒对象 tdm_pei_fang_ke_li
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmPeiFangKeLi extends BaseEntity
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

    /** 来源 */
    @Excel(name = "来源")
    private String laiYaun;

    /** 制法 */
    @Excel(name = "制法")
    private String zhiFa;

    /** 性状 */
    @Excel(name = "性状")
    private String xingZhuang;

    /** 鉴别 */
    @Excel(name = "鉴别")
    private String jianBie;

    /** 检查 */
    @Excel(name = "检查")
    private String jianCha;

    /** 溢出物 */
    @Excel(name = "溢出物")
    private String yiChuWu;

    /** 特征图谱 */
    @Excel(name = "特征图谱")
    private String teZhengTuPu;

    /** 含量测定 */
    @Excel(name = "含量测定")
    private String hanLiangCeDing;

    /** 规格 */
    @Excel(name = "规格")
    private String guiGe;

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
    public void setLaiYaun(String laiYaun) 
    {
        this.laiYaun = laiYaun;
    }

    public String getLaiYaun() 
    {
        return laiYaun;
    }
    public void setZhiFa(String zhiFa) 
    {
        this.zhiFa = zhiFa;
    }

    public String getZhiFa() 
    {
        return zhiFa;
    }
    public void setXingZhuang(String xingZhuang) 
    {
        this.xingZhuang = xingZhuang;
    }

    public String getXingZhuang() 
    {
        return xingZhuang;
    }
    public void setJianBie(String jianBie) 
    {
        this.jianBie = jianBie;
    }

    public String getJianBie() 
    {
        return jianBie;
    }
    public void setJianCha(String jianCha) 
    {
        this.jianCha = jianCha;
    }

    public String getJianCha() 
    {
        return jianCha;
    }
    public void setYiChuWu(String yiChuWu) 
    {
        this.yiChuWu = yiChuWu;
    }

    public String getYiChuWu() 
    {
        return yiChuWu;
    }
    public void setTeZhengTuPu(String teZhengTuPu) 
    {
        this.teZhengTuPu = teZhengTuPu;
    }

    public String getTeZhengTuPu() 
    {
        return teZhengTuPu;
    }
    public void setHanLiangCeDing(String hanLiangCeDing) 
    {
        this.hanLiangCeDing = hanLiangCeDing;
    }

    public String getHanLiangCeDing() 
    {
        return hanLiangCeDing;
    }
    public void setGuiGe(String guiGe) 
    {
        this.guiGe = guiGe;
    }

    public String getGuiGe() 
    {
        return guiGe;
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
            .append("laiYaun", getLaiYaun())
            .append("zhiFa", getZhiFa())
            .append("xingZhuang", getXingZhuang())
            .append("jianBie", getJianBie())
            .append("jianCha", getJianCha())
            .append("yiChuWu", getYiChuWu())
            .append("teZhengTuPu", getTeZhengTuPu())
            .append("hanLiangCeDing", getHanLiangCeDing())
            .append("guiGe", getGuiGe())
            .append("shenHe", getShenHe())
            .toString();
    }
}
