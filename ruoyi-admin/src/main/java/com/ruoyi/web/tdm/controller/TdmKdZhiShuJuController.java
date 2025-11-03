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
import com.ruoyi.web.tdm.domain.TdmKdZhiShuJu;
import com.ruoyi.web.tdm.service.ITdmKdZhiShuJuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 值数据库管理Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKdZhiShuJu")
public class TdmKdZhiShuJuController extends BaseController
{
    @Autowired
    private ITdmKdZhiShuJuService tdmKdZhiShuJuService;

    /**
     * 查询值数据库管理列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShuJu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        startPage();
        List<TdmKdZhiShuJu> list = tdmKdZhiShuJuService.selectTdmKdZhiShuJuList(tdmKdZhiShuJu);
        return getDataTable(list);
    }

    /**
     * 导出值数据库管理列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShuJu:export')")
    @Log(title = "值数据库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        List<TdmKdZhiShuJu> list = tdmKdZhiShuJuService.selectTdmKdZhiShuJuList(tdmKdZhiShuJu);
        ExcelUtil<TdmKdZhiShuJu> util = new ExcelUtil<TdmKdZhiShuJu>(TdmKdZhiShuJu.class);
        util.exportExcel(response, list, "值数据库管理数据");
    }

    /**
     * 获取值数据库管理详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShuJu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKdZhiShuJuService.selectTdmKdZhiShuJuById(id));
    }

    /**
     * 新增值数据库管理
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShuJu:add')")
    @Log(title = "值数据库管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        return toAjax(tdmKdZhiShuJuService.insertTdmKdZhiShuJu(tdmKdZhiShuJu));
    }

    /**
     * 修改值数据库管理
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShuJu:edit')")
    @Log(title = "值数据库管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKdZhiShuJu tdmKdZhiShuJu)
    {
        return toAjax(tdmKdZhiShuJuService.updateTdmKdZhiShuJu(tdmKdZhiShuJu));
    }

    /**
     * 删除值数据库管理
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiShuJu:remove')")
    @Log(title = "值数据库管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKdZhiShuJuService.deleteTdmKdZhiShuJuByIds(ids));
    }
}
