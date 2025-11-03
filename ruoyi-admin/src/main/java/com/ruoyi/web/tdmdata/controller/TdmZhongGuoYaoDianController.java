package com.ruoyi.web.tdmdata.controller;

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
import com.ruoyi.web.tdmdata.domain.TdmZhongGuoYaoDian;
import com.ruoyi.web.tdmdata.service.ITdmZhongGuoYaoDianService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 中国药典数据库管理Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmZhongGuoYaoDian")
public class TdmZhongGuoYaoDianController extends BaseController
{
    @Autowired
    private ITdmZhongGuoYaoDianService tdmZhongGuoYaoDianService;

    /**
     * 查询中国药典数据库管理列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongGuoYaoDian:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        startPage();
        List<TdmZhongGuoYaoDian> list = tdmZhongGuoYaoDianService.selectTdmZhongGuoYaoDianList(tdmZhongGuoYaoDian);
        return getDataTable(list);
    }

    /**
     * 导出中国药典数据库管理列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongGuoYaoDian:export')")
    @Log(title = "中国药典数据库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        List<TdmZhongGuoYaoDian> list = tdmZhongGuoYaoDianService.selectTdmZhongGuoYaoDianList(tdmZhongGuoYaoDian);
        ExcelUtil<TdmZhongGuoYaoDian> util = new ExcelUtil<TdmZhongGuoYaoDian>(TdmZhongGuoYaoDian.class);
        util.exportExcel(response, list, "中国药典数据库管理数据");
    }

    /**
     * 获取中国药典数据库管理详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongGuoYaoDian:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmZhongGuoYaoDianService.selectTdmZhongGuoYaoDianById(id));
    }

    /**
     * 新增中国药典数据库管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongGuoYaoDian:add')")
    @Log(title = "中国药典数据库管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        return toAjax(tdmZhongGuoYaoDianService.insertTdmZhongGuoYaoDian(tdmZhongGuoYaoDian));
    }

    /**
     * 修改中国药典数据库管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongGuoYaoDian:edit')")
    @Log(title = "中国药典数据库管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        return toAjax(tdmZhongGuoYaoDianService.updateTdmZhongGuoYaoDian(tdmZhongGuoYaoDian));
    }

    /**
     * 删除中国药典数据库管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmZhongGuoYaoDian:remove')")
    @Log(title = "中国药典数据库管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmZhongGuoYaoDianService.deleteTdmZhongGuoYaoDianByIds(ids));
    }
}
