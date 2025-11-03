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
          v-hasPermi="['admin:TdmFda:add']"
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
          v-hasPermi="['admin:TdmFda:edit']"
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
          v-hasPermi="['admin:TdmFda:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:TdmFda:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmFdaList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="药品名称" align="center" prop="yaoPinMingCheng" />
      <el-table-column label="适应症" align="center" prop="shiYingZheng" />
      <el-table-column label="活性成分" align="center" prop="huoXingChengFen" />
      <el-table-column label="剂型" align="center" prop="jiXingGuiGe" />
<!--      <el-table-column label="审核状态" align="center" prop="shenHe" />-->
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
            v-hasPermi="['admin:TdmFda:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:TdmFda:remove']"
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

    <!-- 添加或修改FDA数据库管理对话框 -->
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
        <el-form-item label="适应症" prop="shiYingZheng">
          <el-input v-model="form.shiYingZheng" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="活性成分" prop="huoXingChengFen">
          <el-input v-model="form.huoXingChengFen" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="非活性成分" prop="feiHuoXingChengFen">
          <el-input v-model="form.feiHuoXingChengFen" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="剂型" prop="jiXingGuiGe">
          <el-input v-model="form.jiXingGuiGe" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="给药途径" prop="geiYao">
          <el-input v-model="form.geiYao" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="规格" prop="guiGe">
          <el-input v-model="form.guiGe" placeholder="请输入规格" />
        </el-form-item>
        <el-form-item label="物理特性" prop="wuLiTeXing">
          <el-input v-model="form.wuLiTeXing" placeholder="请输入物理特性" />
        </el-form-item>
        <el-form-item label="临床药理学反应" prop="linChuangFanYing">
          <el-input v-model="form.linChuangFanYing" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="不良反应" prop="buLiangFanYing">
          <el-input v-model="form.buLiangFanYing" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="禁忌症" prop="jinJiRenQun">
          <el-input v-model="form.jinJiRenQun" placeholder="请输入禁忌症" />
        </el-form-item>
        <el-form-item label="贮藏" prop="zhuCang">
          <el-input v-model="form.zhuCang" placeholder="请输入贮藏" />
        </el-form-item>
        <el-form-item label="分子结构">
          <image-upload v-model="form.fenZiJieGou"/>
        </el-form-item>
        <el-form-item label="参考附件">
          <file-upload v-model="form.canKaoFuJian"/>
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
import { listTdmFda, getTdmFda, delTdmFda, addTdmFda, updateTdmFda,to_examine } from "@/api/admin/TdmFda";

export default {
  name: "TdmFda",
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
      // FDA数据库管理表格数据
      TdmFdaList: [],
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
        shiYingZheng: null,
        huoXingChengFen: null,
        feiHuoXingChengFen: null,
        jiXingGuiGe: null,
        geiYao: null,
        guiGe: null,
        fenZiJieGou: null,
        wuLiTeXing: null,
        linChuangFanYing: null,
        buLiangFanYing: null,
        jinJiRenQun: null,
        zhuCang: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        state: null,
        chuShenYiJian: null,
        zhongShenYiJian: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        yaoPinMingCheng: [
          { required: true, message: "药品名称不能为空", trigger: "blur" }
        ],
        huoXingChengFen: [
          { required: true, message: "活性成分不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询FDA数据库管理列表 */
    getList() {
      this.loading = true;
      listTdmFda(this.queryParams).then(response => {
        this.TdmFdaList = response.rows;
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
        shiYingZheng: null,
        huoXingChengFen: null,
        feiHuoXingChengFen: null,
        jiXingGuiGe: null,
        geiYao: null,
        guiGe: null,
        fenZiJieGou: null,
        wuLiTeXing: null,
        linChuangFanYing: null,
        buLiangFanYing: null,
        jinJiRenQun: null,
        zhuCang: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        state: null,
        chuShenYiJian: null,
        zhongShenYiJian: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        shenHe: null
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
      this.title = "添加FDA数据库管理";
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_fda');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_fda');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmFda(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改FDA数据库管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmFda(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmFda(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除FDA数据库管理编号为"' + ids + '"的数据项？').then(function() {
        return delTdmFda(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('admin/TdmFda/export', {
        ...this.queryParams
      }, `TdmFda_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
