<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="受体名称" prop="shouTiMingCheng">
        <el-input
          v-model="queryParams.shouTiMingCheng"
          placeholder="请输入受体名称"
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
          v-hasPermi="['tdm:TdmJiZhunShouTi:add']"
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
          v-hasPermi="['tdm:TdmJiZhunShouTi:edit']"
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
          v-hasPermi="['tdm:TdmJiZhunShouTi:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdm:TdmJiZhunShouTi:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmJiZhunShouTiList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="类型" prop="jiZhunLeiXing" >
        <template slot-scope="scope">
          <span v-if="scope.row.jiZhunLeiXing == 1">抗肿瘤药靶细胞</span>
          <span v-if="scope.row.jiZhunLeiXing == 2">抗生素靶细胞</span>
          <span v-if="scope.row.jiZhunLeiXing == 3">抗精神类药靶细胞</span>
          <span v-if="scope.row.jiZhunLeiXing == 4">免疫制剂靶细胞</span>
          <span v-if="scope.row.jiZhunLeiXing == 5">心脑血管靶细胞</span>
          <span v-if="scope.row.jiZhunLeiXing == 6">抗类过敏靶细胞</span>
          <span v-if="scope.row.jiZhunLeiXing == 7">ACE2靶细胞</span>
        </template>
      </el-table-column>
      <el-table-column label="受体名称" align="center" prop="shouTiMingCheng" />
      <el-table-column label="生物学效应" align="center" prop="shengWuXueXiaoYing" />
      <el-table-column label="配体名称" align="center" prop="peiTiMingCheng" />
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
            v-hasPermi="['tdm:TdmJiZhunShouTi:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdm:TdmJiZhunShouTi:remove']"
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

    <!-- 添加或修改ID-09 -23 基准受体对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="类型" >
          <el-select v-model="form.jiZhunLeiXing" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in stateArr" :key="item.value" :label="item.label" :value="parseInt(item.value)">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="受体名称" prop="shouTiMingCheng">
          <el-input v-model="form.shouTiMingCheng" placeholder="请输入受体名称" />
        </el-form-item>
        <el-form-item label="活性结构" prop="huoXingJieGou">
          <el-input v-model="form.huoXingJieGou" placeholder="请输入活性结构" />
        </el-form-item>
        <el-form-item label="分布特征" prop="fenBuTeZheng">
          <el-input v-model="form.fenBuTeZheng" placeholder="请输入分布特征" />
        </el-form-item>
        <el-form-item label="生物学效应" prop="shengWuXueXiaoYing">
          <el-input v-model="form.shengWuXueXiaoYing" placeholder="请输入生物学效应" />
        </el-form-item>
        <el-form-item label="配体名称" prop="peiTiMingCheng">
          <el-input v-model="form.peiTiMingCheng" placeholder="请输入配体名称" />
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
import { listTdmJiZhunShouTi, getTdmJiZhunShouTi, delTdmJiZhunShouTi, addTdmJiZhunShouTi, updateTdmJiZhunShouTi ,to_examine} from "@/api/tdm/TdmJiZhunShouTi";

export default {
  name: "TdmJiZhunShouTi",
  data() {
    return {
      stateArr: [
        {value: '1',label: '抗肿瘤药靶细胞'},
        {value: '2',label: '抗生素靶细胞'},
        {value: '3',label: '抗精神类药靶细胞'},
        {value: '4',label: '免疫制剂靶细胞'},
        {value: '5',label: '心脑血管靶细胞'},
        {value: '6',label: '抗类过敏靶细胞'},
        {value: '7',label: 'ACE2靶细胞'}],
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
      // ID-09 -23 基准受体表格数据
      TdmJiZhunShouTiList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        jiZhunLeiXing: null,
        shouTiMingCheng: null,
        huoXingJieGou: null,
        fenBuTeZheng: null,
        shengWuXueXiaoYing: null,
        peiTiMingCheng: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        typeId: [],
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        // jiZhunLeiXing: [
        //   { required: true, message: "1:抗肿瘤药靶细胞 2: 抗生素靶细胞 3:抗精神类药靶细胞 4:免疫制剂靶细胞 5:心脑血管靶细胞 6:抗类过敏靶细胞 7:ACE2靶细胞不能为空", trigger: "blur" }
        // ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询ID-09 -23 基准受体列表 */
    getList() {
      this.loading = true;
      listTdmJiZhunShouTi(this.queryParams).then(response => {
        this.TdmJiZhunShouTiList = response.rows;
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
        jiZhunLeiXing: 1,
        shouTiMingCheng: null,
        huoXingJieGou: null,
        fenBuTeZheng: null,
        shengWuXueXiaoYing: null,
        peiTiMingCheng: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        typeId: ['10'],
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
      this.title = "添加ID-09 -23 基准受体";
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_ji_zhun_shou_ti');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_ji_zhun_shou_ti');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmJiZhunShouTi(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改ID-09 -23 基准受体";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmJiZhunShouTi(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmJiZhunShouTi(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除ID-09 -23 基准受体编号为"' + ids + '"的数据项？').then(function() {
        return delTdmJiZhunShouTi(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdm/TdmJiZhunShouTi/export', {
        ...this.queryParams
      }, `TdmJiZhunShouTi_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
