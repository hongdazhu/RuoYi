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
import com.ruoyi.web.tdm.domain.TdmKdZhi;
import com.ruoyi.web.tdm.service.ITdmKdZhiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * KD值数据库Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKdZhi")
public class TdmKdZhiController extends BaseController
{
    @Autowired
    private ITdmKdZhiService tdmKdZhiService;

    /**
     * 查询KD值数据库列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKdZhi tdmKdZhi)
    {
        startPage();
        List<TdmKdZhi> list = tdmKdZhiService.selectTdmKdZhiList(tdmKdZhi);
        return getDataTable(list);
    }

    /**
     * 导出KD值数据库列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhi:export')")
    @Log(title = "KD值数据库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKdZhi tdmKdZhi)
    {
        List<TdmKdZhi> list = tdmKdZhiService.selectTdmKdZhiList(tdmKdZhi);
        ExcelUtil<TdmKdZhi> util = new ExcelUtil<TdmKdZhi>(TdmKdZhi.class);
        util.exportExcel(response, list, "KD值数据库数据");
    }

    /**
     * 获取KD值数据库详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKdZhiService.selectTdmKdZhiById(id));
    }

    /**
     * 新增KD值数据库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhi:add')")
    @Log(title = "KD值数据库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKdZhi tdmKdZhi)
    {
        return toAjax(tdmKdZhiService.insertTdmKdZhi(tdmKdZhi));
    }

    /**
     * 修改KD值数据库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhi:edit')")
    @Log(title = "KD值数据库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKdZhi tdmKdZhi)
    {
        return toAjax(tdmKdZhiService.updateTdmKdZhi(tdmKdZhi));
    }

    /**
     * 删除KD值数据库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhi:remove')")
    @Log(title = "KD值数据库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKdZhiService.deleteTdmKdZhiByIds(ids));
    }
}
