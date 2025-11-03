<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="药品名称" prop="yaoPinMingCheng">
        <el-input
          v-model="queryParams.yaoPinMingCheng"
          placeholder="请输入药品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['tdmdata:TdmYaoDaiDongLiXue:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['tdmdata:TdmYaoDaiDongLiXue:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['tdmdata:TdmYaoDaiDongLiXue:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdmdata:TdmYaoDaiDongLiXue:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmYaoDaiDongLiXueList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="药品名称" align="center" prop="yaoPinMingCheng" />
      <el-table-column label="峰浓度Cmax (mg/L)" align="center" prop="yaoPinNongDu" />
      <el-table-column label="处理状态" align="center" key="shenHe" id="colourType">
        <template slot-scope="scope">
          <el-button type="success">
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 0 ">未审核</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 1 ">已初审</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 2 ">已终审</span>
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['tdmdata:TdmYaoDaiDongLiXue:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdmdata:TdmYaoDaiDongLiXue:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改药代动力学管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="药品名称" prop="yaoPinMingCheng">
          <el-input v-model="form.yaoPinMingCheng" placeholder="请输入药品名称" />
        </el-form-item>
        <el-form-item label="峰浓度Cmax (mg/L)" prop="yaoPinNongDu">
          <el-input v-model="form.yaoPinNongDu" placeholder="请输入药品浓度" />
        </el-form-item>
        <el-form-item label="达峰时间Tmax (h)" prop="daFengShiJian">
          <el-input v-model="form.daFengShiJian" placeholder="请输入达峰时间" />
        </el-form-item>
        <el-form-item label="血浆清除率(mL/min)" prop="moDuanXiaoChuSuLv">
          <el-input v-model="form.moDuanXiaoChuSuLv" placeholder="请输入末端消除速率" />
        </el-form-item>
        <el-form-item label="生物半衰期t1/2 (h)" prop="moDuanXiaoChuBanShuaiQi">
          <el-input v-model="form.moDuanXiaoChuBanShuaiQi" placeholder="请输入末端消除半衰期" />
        </el-form-item>
        <el-form-item label="药时曲线下面积AUC(0-t) ( mg/L*h)" prop="yaoShiQuXianXiaMianJi">
          <el-input v-model="form.yaoShiQuXianXiaMianJi" placeholder="请输入药时曲线下面积" />
        </el-form-item>
<!--        <el-form-item label="清除率" prop="qingChuLv">-->
<!--          <el-input v-model="form.qingChuLv" placeholder="请输入清除率" />-->
<!--        </el-form-item>-->
        <el-form-item label="表观分布容积(L)" prop="biaoGuanFenBuRongJi">
          <el-input v-model="form.biaoGuanFenBuRongJi" placeholder="请输入表观分布容积" />
        </el-form-item>
<!--        <el-form-item label="平均驻留时间" prop="pingJunZhuLiuShiJian">-->
<!--          <el-input v-model="form.pingJunZhuLiuShiJian" placeholder="请输入平均驻留时间" />-->
<!--        </el-form-item>-->
        <el-form-item label="生物利用度 (%)" prop="shengWuLiYongDu">
          <el-input v-model="form.shengWuLiYongDu" placeholder="请输入生物利用度" />
        </el-form-item>
<!--        <el-form-item label="参考链接" prop="canKaoLianJie">-->
<!--          <el-input v-model="form.canKaoLianJie" placeholder="请输入参考链接" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="参考附件">-->
<!--          <file-upload v-model="form.canKaoFuJian"/>-->
<!--        </el-form-item>-->
        <el-form-item label="进食影响与否" prop="jinShiYingXiang">
          <el-input v-model="form.jinShiYingXiang" placeholder="请输入进食影响与否" />
        </el-form-item>
        <el-form-item label="血浆蛋白结合率(%)" prop="xueJiangDanBai">
          <el-input v-model="form.xueJiangDanBai" placeholder="请输入血浆蛋白结合" />
        </el-form-item>
        <el-form-item label="代谢酶" prop="daiXieMei">
          <el-input v-model="form.daiXieMei" placeholder="请输入代谢酶" />
        </el-form-item>
        <el-form-item label="主要代谢产物" prop="daiXieChanWu">
          <el-input v-model="form.daiXieChanWu" placeholder="请输入主要代谢产物" />
        </el-form-item>
        <el-form-item label="代谢物的药物作用" prop="daiXieYaoWuZuoYong">
          <el-input v-model="form.daiXieYaoWuZuoYong" placeholder="请输入代谢物的药物作用" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTdmYaoDaiDongLiXue, getTdmYaoDaiDongLiXue, delTdmYaoDaiDongLiXue, addTdmYaoDaiDongLiXue, updateTdmYaoDaiDongLiXue,to_examine } from "@/api/tdmdata/TdmYaoDaiDongLiXue";

export default {
  name: "TdmYaoDaiDongLiXue",
  data() {
    return {
      typeIdArr: [
        {key: "10", label: "通用",},
        {key: "1001", label: "复杂体系",},
        {key: "1002", label: "肿瘤药物",},
        {key: "100101", label: "过敏物",}],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 药代动力学管理表格数据
      TdmYaoDaiDongLiXueList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: [],
        yaoPinMingCheng: null,
        yaoPinNongDu: null,
        daFengShiJian: null,
        moDuanXiaoChuSuLv: null,
        moDuanXiaoChuBanShuaiQi: null,
        yaoShiQuXianXiaMianJi: null,
        qingChuLv: null,
        biaoGuanFenBuRongJi: null,
        pingJunZhuLiuShiJian: null,
        shengWuLiYongDu: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        shenHe: null,
        jinShiYingXiang: null,
        xueJiangDanBai: null,
        daiXieMei: null,
        daiXieChanWu: null,
        daiXieYaoWuZuoYong: null,
        tongYongMing: null,
        yingWenMingChen: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        yaoPinMingCheng: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        yaoPinNongDu: [
          { required: true, message: "药品浓度不能为空", trigger: "blur" }
        ],
        daFengShiJian: [
          { required: true, message: "达峰时间不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询药代动力学管理列表 */
    getList() {
      this.loading = true;
      listTdmYaoDaiDongLiXue(this.queryParams).then(response => {
        this.TdmYaoDaiDongLiXueList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        typeId: ['10'],
        yaoPinMingCheng: null,
        yaoPinNongDu: null,
        daFengShiJian: null,
        moDuanXiaoChuSuLv: null,
        moDuanXiaoChuBanShuaiQi: null,
        yaoShiQuXianXiaMianJi: null,
        qingChuLv: null,
        biaoGuanFenBuRongJi: null,
        pingJunZhuLiuShiJian: null,
        shengWuLiYongDu: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        shenHe: null,
        jinShiYingXiang: null,
        xueJiangDanBai: null,
        daiXieMei: null,
        daiXieChanWu: null,
        daiXieYaoWuZuoYong: null,
        tongYongMing: null,
        yingWenMingChen: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加药代动力学管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmYaoDaiDongLiXue(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改药代动力学管理";
      });
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_yao_dai_dong_li_xue');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_yao_dai_dong_li_xue');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmYaoDaiDongLiXue(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmYaoDaiDongLiXue(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除药代动力学管理编号为"' + ids + '"的数据项？').then(function() {
        return delTdmYaoDaiDongLiXue(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdmdata/TdmYaoDaiDongLiXue/export', {
        ...this.queryParams
      }, `TdmYaoDaiDongLiXue_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
