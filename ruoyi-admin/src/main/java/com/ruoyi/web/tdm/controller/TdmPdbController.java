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
import com.ruoyi.web.tdm.domain.TdmPdb;
import com.ruoyi.web.tdm.service.ITdmPdbService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * -31 PDB网址  Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmPdb")
public class TdmPdbController extends BaseController
{
    @Autowired
    private ITdmPdbService tdmPdbService;

    /**
     * 查询-31 PDB网址  列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmPdb:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmPdb tdmPdb)
    {
        startPage();
        List<TdmPdb> list = tdmPdbService.selectTdmPdbList(tdmPdb);
        return getDataTable(list);
    }

    /**
     * 导出-31 PDB网址  列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmPdb:export')")
    @Log(title = "-31 PDB网址  ", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmPdb tdmPdb)
    {
        List<TdmPdb> list = tdmPdbService.selectTdmPdbList(tdmPdb);
        ExcelUtil<TdmPdb> util = new ExcelUtil<TdmPdb>(TdmPdb.class);
        util.exportExcel(response, list, "-31 PDB网址  数据");
    }

    /**
     * 获取-31 PDB网址  详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmPdb:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmPdbService.selectTdmPdbById(id));
    }

    /**
     * 新增-31 PDB网址  
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmPdb:add')")
    @Log(title = "-31 PDB网址  ", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmPdb tdmPdb)
    {
        return toAjax(tdmPdbService.insertTdmPdb(tdmPdb));
    }

    /**
     * 修改-31 PDB网址  
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmPdb:edit')")
    @Log(title = "-31 PDB网址  ", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmPdb tdmPdb)
    {
        return toAjax(tdmPdbService.updateTdmPdb(tdmPdb));
    }

    /**
     * 删除-31 PDB网址  
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmPdb:remove')")
    @Log(title = "-31 PDB网址  ", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmPdbService.deleteTdmPdbByIds(ids));
    }
}
