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
import com.ruoyi.web.tdm.domain.TdmChina;
import com.ruoyi.web.tdm.service.ITdmChinaService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * -32中国天然产物化学成分库Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdm/TdmChina")
public class TdmChinaController extends BaseController
{
    @Autowired
    private ITdmChinaService tdmChinaService;

    /**
     * 查询-32中国天然产物化学成分库列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmChina:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmChina tdmChina)
    {
        startPage();
        List<TdmChina> list = tdmChinaService.selectTdmChinaList(tdmChina);
        return getDataTable(list);
    }

    /**
     * 导出-32中国天然产物化学成分库列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmChina:export')")
    @Log(title = "-32中国天然产物化学成分库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmChina tdmChina)
    {
        List<TdmChina> list = tdmChinaService.selectTdmChinaList(tdmChina);
        ExcelUtil<TdmChina> util = new ExcelUtil<TdmChina>(TdmChina.class);
        util.exportExcel(response, list, "-32中国天然产物化学成分库数据");
    }

    /**
     * 获取-32中国天然产物化学成分库详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmChina:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmChinaService.selectTdmChinaById(id));
    }

    /**
     * 新增-32中国天然产物化学成分库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmChina:add')")
    @Log(title = "-32中国天然产物化学成分库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmChina tdmChina)
    {
        return toAjax(tdmChinaService.insertTdmChina(tdmChina));
    }

    /**
     * 修改-32中国天然产物化学成分库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmChina:edit')")
    @Log(title = "-32中国天然产物化学成分库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmChina tdmChina)
    {
        return toAjax(tdmChinaService.updateTdmChina(tdmChina));
    }

    /**
     * 删除-32中国天然产物化学成分库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmChina:remove')")
    @Log(title = "-32中国天然产物化学成分库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmChinaService.deleteTdmChinaByIds(ids));
    }
}
