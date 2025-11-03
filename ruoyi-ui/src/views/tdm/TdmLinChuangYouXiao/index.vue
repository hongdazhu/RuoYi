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
          v-hasPermi="['tdm:TdmLinChuangYouXiao:add']"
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
          v-hasPermi="['tdm:TdmLinChuangYouXiao:edit']"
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
          v-hasPermi="['tdm:TdmLinChuangYouXiao:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdm:TdmLinChuangYouXiao:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmLinChuangYouXiaoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="药品名称" align="center" prop="yaoPinMingCheng" />
      <el-table-column label="适应症" align="center" prop="shiYingZheng" />
      <el-table-column label="有效浓度范围" align="center" prop="youXiaoNongDuFanWei" />
      <el-table-column label="单位" align="center" prop="danWei" />
<!--      <el-table-column label="审核" align="center" prop="shenHe" />-->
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
            v-hasPermi="['tdm:TdmLinChuangYouXiao:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdm:TdmLinChuangYouXiao:remove']"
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

    <!-- 添加或修改ID-11 -23 临床有效浓度对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="药品名称" prop="yaoPinMingCheng">
          <el-input v-model="form.yaoPinMingCheng" placeholder="请输入药品名称" />
        </el-form-item>
        <el-form-item label="适应症" prop="shiYingZheng">
          <el-input v-model="form.shiYingZheng" placeholder="请输入适应症" />
        </el-form-item>
        <el-form-item label="有效浓度范围" prop="youXiaoNongDuFanWei">
          <el-input v-model="form.youXiaoNongDuFanWei" placeholder="请输入有效浓度范围" />
        </el-form-item>
        <el-form-item label="单位" prop="danWei">
          <el-input v-model="form.danWei" placeholder="请输入单位" />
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
import { listTdmLinChuangYouXiao, getTdmLinChuangYouXiao, delTdmLinChuangYouXiao, addTdmLinChuangYouXiao, updateTdmLinChuangYouXiao ,to_examine} from "@/api/tdm/TdmLinChuangYouXiao";

export default {
  name: "TdmLinChuangYouXiao",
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
      // ID-11 -23 临床有效浓度表格数据
      TdmLinChuangYouXiaoList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        yaoPinMingCheng: null,
        shiYingZheng: null,
        youXiaoNongDuFanWei: null,
        danWei: null,
        typeId: [],
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询ID-11 -23 临床有效浓度列表 */
    getList() {
      this.loading = true;
      listTdmLinChuangYouXiao(this.queryParams).then(response => {
        this.TdmLinChuangYouXiaoList = response.rows;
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
        yaoPinMingCheng: null,
        shiYingZheng: null,
        youXiaoNongDuFanWei: null,
        danWei: null,
        createTime: null,
        updateTime: null,
        typeId: [],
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
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_lin_chuang_you_xiao');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_lin_chuang_you_xiao');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加ID-11 -23 临床有效浓度";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmLinChuangYouXiao(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改ID-11 -23 临床有效浓度";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmLinChuangYouXiao(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmLinChuangYouXiao(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除ID-11 -23 临床有效浓度编号为"' + ids + '"的数据项？').then(function() {
        return delTdmLinChuangYouXiao(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdm/TdmLinChuangYouXiao/export', {
        ...this.queryParams
      }, `TdmLinChuangYouXiao_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
