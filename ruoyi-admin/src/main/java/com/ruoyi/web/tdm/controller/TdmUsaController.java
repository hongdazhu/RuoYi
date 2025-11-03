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
import com.ruoyi.web.tdm.domain.TdmUsa;
import com.ruoyi.web.tdm.service.ITdmUsaService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * -31美国化学文摘网络版Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdm/TdmUsa")
public class TdmUsaController extends BaseController
{
    @Autowired
    private ITdmUsaService tdmUsaService;

    /**
     * 查询-31美国化学文摘网络版列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmUsa:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmUsa tdmUsa)
    {
        startPage();
        List<TdmUsa> list = tdmUsaService.selectTdmUsaList(tdmUsa);
        return getDataTable(list);
    }

    /**
     * 导出-31美国化学文摘网络版列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmUsa:export')")
    @Log(title = "-31美国化学文摘网络版", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmUsa tdmUsa)
    {
        List<TdmUsa> list = tdmUsaService.selectTdmUsaList(tdmUsa);
        ExcelUtil<TdmUsa> util = new ExcelUtil<TdmUsa>(TdmUsa.class);
        util.exportExcel(response, list, "-31美国化学文摘网络版数据");
    }

    /**
     * 获取-31美国化学文摘网络版详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmUsa:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmUsaService.selectTdmUsaById(id));
    }

    /**
     * 新增-31美国化学文摘网络版
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmUsa:add')")
    @Log(title = "-31美国化学文摘网络版", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmUsa tdmUsa)
    {
        return toAjax(tdmUsaService.insertTdmUsa(tdmUsa));
    }

    /**
     * 修改-31美国化学文摘网络版
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmUsa:edit')")
    @Log(title = "-31美国化学文摘网络版", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmUsa tdmUsa)
    {
        return toAjax(tdmUsaService.updateTdmUsa(tdmUsa));
    }

    /**
     * 删除-31美国化学文摘网络版
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmUsa:remove')")
    @Log(title = "-31美国化学文摘网络版", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmUsaService.deleteTdmUsaByIds(ids));
    }
}
