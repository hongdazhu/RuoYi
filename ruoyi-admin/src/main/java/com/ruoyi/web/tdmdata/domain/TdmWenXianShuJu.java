package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文献数据库管理对象 tdm_wen_xian_shu_ju
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmWenXianShuJu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 1:单体化合物 2:复杂样品 3:致敏文献 4:文献库 */
    @Excel(name = "1:单体化合物 2:复杂样品 3:致敏文献 4:文献库")
    private Long leiXing;

    /** 标题 */
    @Excel(name = "标题")
    private String biaoTi;

    /** 作者 */
    @Excel(name = "作者")
    private String zuoZhe;

    /** 关键词 */
    @Excel(name = "关键词")
    private String guanJianCi;

    /** 年份 */
    @Excel(name = "年份")
    private String nianFen;

    /** 来源 */
    @Excel(name = "来源")
    private String laiYuan;

    /** 摘要 */
    @Excel(name = "摘要")
    private String zhaiYao;

    /** 参考链接 */
    @Excel(name = "参考链接")
    private String canKaoLianJie;

    /** 参考附件 */
    @Excel(name = "参考附件")
    private String canKaoFuJian;

    /** 创建人id */
    @Excel(name = "创建人id")
    private String createById;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人id */
    @Excel(name = "修改人id")
    private String updateById;

    /** 修改人 */
    @Excel(name = "修改人")
    private String updateByName;

    /** 审核状态  0:未审核 1:已初审 2:已终审 */
    @Excel(name = "审核状态  0:未审核 1:已初审 2:已终审")
    private Long shenHe;

    /** 药品名称 */
    @Excel(name = "药品名称")
    private String yaoPinMingCheng;

    /** 数据参数 */
    @Excel(name = "数据参数")
    private String shuJuCanShu;

    /** 临时 */
    @Excel(name = "临时")
    private String yaowujiben;

    /** 临时 */
    @Excel(name = "临时")
    private String yaodaidong;

    /** 临时 */
    @Excel(name = "临时")
    private String zhiliaoyaowu;

    /** 临时 */
    @Excel(name = "临时")
    private String yaopwuxianghu;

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
    public void setLeiXing(Long leiXing) 
    {
        this.leiXing = leiXing;
    }

    public Long getLeiXing() 
    {
        return leiXing;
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
    public void setGuanJianCi(String guanJianCi) 
    {
        this.guanJianCi = guanJianCi;
    }

    public String getGuanJianCi() 
    {
        return guanJianCi;
    }
    public void setNianFen(String nianFen) 
    {
        this.nianFen = nianFen;
    }

    public String getNianFen() 
    {
        return nianFen;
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
    public void setCanKaoLianJie(String canKaoLianJie) 
    {
        this.canKaoLianJie = canKaoLianJie;
    }

    public String getCanKaoLianJie() 
    {
        return canKaoLianJie;
    }
    public void setCanKaoFuJian(String canKaoFuJian) 
    {
        this.canKaoFuJian = canKaoFuJian;
    }

    public String getCanKaoFuJian() 
    {
        return canKaoFuJian;
    }
    public void setCreateById(String createById) 
    {
        this.createById = createById;
    }

    public String getCreateById() 
    {
        return createById;
    }
    public void setCreateByName(String createByName) 
    {
        this.createByName = createByName;
    }

    public String getCreateByName() 
    {
        return createByName;
    }
    public void setUpdateById(String updateById) 
    {
        this.updateById = updateById;
    }

    public String getUpdateById() 
    {
        return updateById;
    }
    public void setUpdateByName(String updateByName) 
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName() 
    {
        return updateByName;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }
    public void setYaoPinMingCheng(String yaoPinMingCheng) 
    {
        this.yaoPinMingCheng = yaoPinMingCheng;
    }

    public String getYaoPinMingCheng() 
    {
        return yaoPinMingCheng;
    }
    public void setShuJuCanShu(String shuJuCanShu) 
    {
        this.shuJuCanShu = shuJuCanShu;
    }

    public String getShuJuCanShu() 
    {
        return shuJuCanShu;
    }
    public void setYaowujiben(String yaowujiben) 
    {
        this.yaowujiben = yaowujiben;
    }

    public String getYaowujiben() 
    {
        return yaowujiben;
    }
    public void setYaodaidong(String yaodaidong) 
    {
        this.yaodaidong = yaodaidong;
    }

    public String getYaodaidong() 
    {
        return yaodaidong;
    }
    public void setZhiliaoyaowu(String zhiliaoyaowu) 
    {
        this.zhiliaoyaowu = zhiliaoyaowu;
    }

    public String getZhiliaoyaowu() 
    {
        return zhiliaoyaowu;
    }
    public void setYaopwuxianghu(String yaopwuxianghu) 
    {
        this.yaopwuxianghu = yaopwuxianghu;
    }

    public String getYaopwuxianghu() 
    {
        return yaopwuxianghu;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("typeId", getTypeId())
            .append("leiXing", getLeiXing())
            .append("biaoTi", getBiaoTi())
            .append("zuoZhe", getZuoZhe())
            .append("guanJianCi", getGuanJianCi())
            .append("nianFen", getNianFen())
            .append("laiYuan", getLaiYuan())
            .append("zhaiYao", getZhaiYao())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .append("yaoPinMingCheng", getYaoPinMingCheng())
            .append("shuJuCanShu", getShuJuCanShu())
            .append("yaowujiben", getYaowujiben())
            .append("yaodaidong", getYaodaidong())
            .append("zhiliaoyaowu", getZhiliaoyaowu())
            .append("yaopwuxianghu", getYaopwuxianghu())
            .toString();
    }
}
