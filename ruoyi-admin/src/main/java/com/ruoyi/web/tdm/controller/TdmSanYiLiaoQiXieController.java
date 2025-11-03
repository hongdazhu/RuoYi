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
import com.ruoyi.web.tdm.domain.TdmSanYiLiaoQiXie;
import com.ruoyi.web.tdm.service.ITdmSanYiLiaoQiXieService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-07 三类医疗器械Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdm/TdmSanYiLiaoQiXie")
public class TdmSanYiLiaoQiXieController extends BaseController
{
    @Autowired
    private ITdmSanYiLiaoQiXieService tdmSanYiLiaoQiXieService;

    /**
     * 查询ID-07 三类医疗器械列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSanYiLiaoQiXie:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie)
    {
        startPage();
        List<TdmSanYiLiaoQiXie> list = tdmSanYiLiaoQiXieService.selectTdmSanYiLiaoQiXieList(tdmSanYiLiaoQiXie);
        return getDataTable(list);
    }

    /**
     * 导出ID-07 三类医疗器械列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSanYiLiaoQiXie:export')")
    @Log(title = "ID-07 三类医疗器械", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie)
    {
        List<TdmSanYiLiaoQiXie> list = tdmSanYiLiaoQiXieService.selectTdmSanYiLiaoQiXieList(tdmSanYiLiaoQiXie);
        ExcelUtil<TdmSanYiLiaoQiXie> util = new ExcelUtil<TdmSanYiLiaoQiXie>(TdmSanYiLiaoQiXie.class);
        util.exportExcel(response, list, "ID-07 三类医疗器械数据");
    }

    /**
     * 获取ID-07 三类医疗器械详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSanYiLiaoQiXie:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmSanYiLiaoQiXieService.selectTdmSanYiLiaoQiXieById(id));
    }

    /**
     * 新增ID-07 三类医疗器械
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSanYiLiaoQiXie:add')")
    @Log(title = "ID-07 三类医疗器械", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie)
    {
        return toAjax(tdmSanYiLiaoQiXieService.insertTdmSanYiLiaoQiXie(tdmSanYiLiaoQiXie));
    }

    /**
     * 修改ID-07 三类医疗器械
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSanYiLiaoQiXie:edit')")
    @Log(title = "ID-07 三类医疗器械", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmSanYiLiaoQiXie tdmSanYiLiaoQiXie)
    {
        return toAjax(tdmSanYiLiaoQiXieService.updateTdmSanYiLiaoQiXie(tdmSanYiLiaoQiXie));
    }

    /**
     * 删除ID-07 三类医疗器械
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSanYiLiaoQiXie:remove')")
    @Log(title = "ID-07 三类医疗器械", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmSanYiLiaoQiXieService.deleteTdmSanYiLiaoQiXieByIds(ids));
    }
}
