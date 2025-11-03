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
import com.ruoyi.web.tdmdata.domain.TdmYiYiLiaoQiXie;
import com.ruoyi.web.tdmdata.service.ITdmYiYiLiaoQiXieService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 医疗器械Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmYiYiLiaoQiXie")
public class TdmYiYiLiaoQiXieController extends BaseController
{
    @Autowired
    private ITdmYiYiLiaoQiXieService tdmYiYiLiaoQiXieService;

    /**
     * 查询医疗器械列表
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmYiYiLiaoQiXie:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie)
    {
        startPage();
        List<TdmYiYiLiaoQiXie> list = tdmYiYiLiaoQiXieService.selectTdmYiYiLiaoQiXieList(tdmYiYiLiaoQiXie);
        return getDataTable(list);
    }

    /**
     * 导出医疗器械列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYiYiLiaoQiXie:export')")
    @Log(title = "医疗器械", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie)
    {
        List<TdmYiYiLiaoQiXie> list = tdmYiYiLiaoQiXieService.selectTdmYiYiLiaoQiXieList(tdmYiYiLiaoQiXie);
        ExcelUtil<TdmYiYiLiaoQiXie> util = new ExcelUtil<TdmYiYiLiaoQiXie>(TdmYiYiLiaoQiXie.class);
        util.exportExcel(response, list, "医疗器械数据");
    }

    /**
     * 获取医疗器械详细信息
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmYiYiLiaoQiXie:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmYiYiLiaoQiXieService.selectTdmYiYiLiaoQiXieById(id));
    }

    /**
     * 新增医疗器械
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiYiLiaoQiXie:add')")
    @Log(title = "医疗器械", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie)
    {
        return toAjax(tdmYiYiLiaoQiXieService.insertTdmYiYiLiaoQiXie(tdmYiYiLiaoQiXie));
    }

    /**
     * 修改医疗器械
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiYiLiaoQiXie:edit')")
    @Log(title = "医疗器械", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie)
    {
        return toAjax(tdmYiYiLiaoQiXieService.updateTdmYiYiLiaoQiXie(tdmYiYiLiaoQiXie));
    }

    /**
     * 删除医疗器械
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiYiLiaoQiXie:remove')")
    @Log(title = "医疗器械", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmYiYiLiaoQiXieService.deleteTdmYiYiLiaoQiXieByIds(ids));
    }
}
