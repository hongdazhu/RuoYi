package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CMC文献分类对象 tdm_cmc_wen_xian
 * 
 * @author ly
 * @date 2022-03-10
 */
public class TdmCmcWenXian extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 1:单体化合物 2:复杂样品 */
    @Excel(name = "1:单体化合物 2:复杂样品")
    private Long leiXing;

    /** 关键词 */
    @Excel(name = "关键词")
    private String gaunJianCi;

    /** 标题 */
    @Excel(name = "标题")
    private String biaoTi;

    /** 作者 */
    @Excel(name = "作者")
    private String zuoZhe;

    /** 年份 */
    @Excel(name = "年份")
    private String nianFen;

    /** 引用率 */
    @Excel(name = "引用率")
    private String yinYongLv;

    /** 来源 */
    @Excel(name = "来源")
    private String laiYuan;

    /** 摘要 */
    @Excel(name = "摘要")
    private String zhaiYao;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 审核状态 */
    @Excel(name = "审核状态")
    private Long shenHe;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setLeiXing(Long leiXing) 
    {
        this.leiXing = leiXing;
    }

    public Long getLeiXing() 
    {
        return leiXing;
    }
    public void setGaunJianCi(String gaunJianCi) 
    {
        this.gaunJianCi = gaunJianCi;
    }

    public String getGaunJianCi() 
    {
        return gaunJianCi;
    }
    public void setBiaoTi(String biaoTi) 
    {
        this.biaoTi = biaoTi;
    }

    public String getBiaoTi() 
    {
        return biaoTi;
    }
    public void setZuoZhe(String zuoZhe) 
    {
        this.zuoZhe = zuoZhe;
    }

    public String getZuoZhe() 
    {
        return zuoZhe;
    }
    public void setNianFen(String nianFen) 
    {
        this.nianFen = nianFen;
    }

    public String getNianFen() 
    {
        return nianFen;
    }
    public void setYinYongLv(String yinYongLv) 
    {
        this.yinYongLv = yinYongLv;
    }

    public String getYinYongLv() 
    {
        return yinYongLv;
    }
    public void setLaiYuan(String laiYuan) 
    {
        this.laiYuan = laiYuan;
    }

    public String getLaiYuan() 
    {
        return laiYuan;
    }
    public void setZhaiYao(String zhaiYao) 
    {
        this.zhaiYao = zhaiYao;
    }

    public String getZhaiYao() 
    {
        return zhaiYao;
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
            .append("leiXing", getLeiXing())
            .append("gaunJianCi", getGaunJianCi())
            .append("biaoTi", getBiaoTi())
            .append("zuoZhe", getZuoZhe())
            .append("nianFen", getNianFen())
            .append("yinYongLv", getYinYongLv())
            .append("laiYuan", getLaiYuan())
            .append("zhaiYao", getZhaiYao())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
