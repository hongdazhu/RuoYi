package com.ruoyi.web.tdm.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.web.tdm.domain.TdmJieReZhenTongYao;
import com.ruoyi.web.tdm.service.ITdmJieReZhenTongYaoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmJieReZhenTongYao")
public class TdmJieReZhenTongYaoController extends BaseController
{
    @Autowired
    private ITdmJieReZhenTongYaoService tdmJieReZhenTongYaoService;

    /**
     * 查询ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJieReZhenTongYao:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmJieReZhenTongYao tdmJieReZhenTongYao)
    {
        startPage();
        List<TdmJieReZhenTongYao> list = tdmJieReZhenTongYaoService.selectTdmJieReZhenTongYaoList(tdmJieReZhenTongYao);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJieReZhenTongYao:export')")
    @Log(title = "ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmJieReZhenTongYao tdmJieReZhenTongYao)
    {
        List<TdmJieReZhenTongYao> list = tdmJieReZhenTongYaoService.selectTdmJieReZhenTongYaoList(tdmJieReZhenTongYao);
        ExcelUtil<TdmJieReZhenTongYao> util = new ExcelUtil<TdmJieReZhenTongYao>(TdmJieReZhenTongYao.class);
        util.exportExcel(response, list, "ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药数据");
    }

    /**
     * 获取ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJieReZhenTongYao:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmJieReZhenTongYaoService.selectTdmJieReZhenTongYaoById(id));
    }

    /**
     * 新增ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJieReZhenTongYao:add')")
    @Log(title = "ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmJieReZhenTongYao tdmJieReZhenTongYao)
    {
        return toAjax(tdmJieReZhenTongYaoService.insertTdmJieReZhenTongYao(tdmJieReZhenTongYao));
    }

    /**
     * 修改ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJieReZhenTongYao:edit')")
    @Log(title = "ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmJieReZhenTongYao tdmJieReZhenTongYao)
    {
        return toAjax(tdmJieReZhenTongYaoService.updateTdmJieReZhenTongYao(tdmJieReZhenTongYao));
    }

    /**
     * 删除ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJieReZhenTongYao:remove')")
    @Log(title = "ID-05 -21 -35 解热镇痛药、非甾体抗炎药及抗痛风药", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmJieReZhenTongYaoService.deleteTdmJieReZhenTongYaoByIds(ids));
    }
}
