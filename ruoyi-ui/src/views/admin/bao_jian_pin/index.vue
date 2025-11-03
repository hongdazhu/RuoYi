<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
<!--      <el-form-item>-->
<!--        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>-->
<!--        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>-->
<!--      </el-form-item>-->
    </el-form>
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['admin:bao_jian_pin:add']"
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
          v-hasPermi="['admin:bao_jian_pin:edit']"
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
          v-hasPermi="['admin:bao_jian_pin:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:bao_jian_pin:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="bao_jian_pinList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="类型" prop="baoJianLeiXing" >
        <template slot-scope="scope">
          <span v-if="scope.row.baoJianLeiXing == 1">营养型保健品</span>
          <span v-if="scope.row.baoJianLeiXing == 2">强化型保健品</span>
          <span v-if="scope.row.baoJianLeiXing == 3">功能型保健品</span>
          <span v-if="scope.row.baoJianLeiXing == 4">功能因子型保健品</span>
          <span v-if="scope.row.baoJianLeiXing == 5">细胞层级型保健品</span>
        </template>
      </el-table-column>
      <el-table-column label="品种" align="center" prop="pinZhong" />
      <el-table-column label="主要原料" align="center" prop="zhuYaoYuanLiao" />
      <el-table-column label="功效成分" align="center" prop="gongXiaoChengFen" />
      <el-table-column label="保健功能" align="center" prop="baoJiangGongNeng" />
      <el-table-column label="适宜人群" align="center" prop="shiYiRenQun" />
      <el-table-column label="执行标准" align="center" prop="zhiXingBiaoZhun" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      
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
            v-hasPermi="['admin:bao_jian_pin:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:bao_jian_pin:remove']"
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

    <!-- 添加或修改ID-08 保健品数据库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="类型" >
          <el-select v-model="form.baoJianLeiXing" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in stateArr" :key="item.value" :label="item.label" :value="parseInt(item.value)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="品种" prop="pinZhong">
          <el-input v-model="form.pinZhong" placeholder="请输入品种" />
        </el-form-item>
        <el-form-item label="主要原料" prop="zhuYaoYuanLiao">
          <el-input v-model="form.zhuYaoYuanLiao" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="功效成分" prop="gongXiaoChengFen">
          <el-input v-model="form.gongXiaoChengFen" placeholder="请输入功效成分" />
        </el-form-item>
        <el-form-item label="保健功能" prop="baoJiangGongNeng">
          <el-input v-model="form.baoJiangGongNeng" placeholder="请输入保健功能" />
        </el-form-item>
        <el-form-item label="适宜人群" prop="shiYiRenQun">
          <el-input v-model="form.shiYiRenQun" placeholder="请输入适宜人群" />
        </el-form-item>
        <el-form-item label="执行标准" prop="zhiXingBiaoZhun">
          <el-input v-model="form.zhiXingBiaoZhun" type="textarea" placeholder="请输入内容" />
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
  import { listBao_jian_pin, getBao_jian_pin, delBao_jian_pin, addBao_jian_pin, updateBao_jian_pin, to_examine } from "@/api/admin/bao_jian_pin";

  export default {
    name: "Bao_jian_pin",
    data() {
      return {
        stateArr: [
          {value: '1',label: '营养型保健品'},
          {value: '2',label: '强化型保健品'},
          {value: '3',label: '功能型保健品'},
          {value: '4',label: '功能因子型保健品'},
          {value: '5',label: '细胞层级型保健品'}
        ],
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
        // ID-08 保健品数据库表格数据
        bao_jian_pinList: [],
        // 弹出层标题
        title: "",
        // 是否显示弹出层
        open: false,
        // 审核时间范围
        daterangeCreateTime: [],
        // 查询参数
        queryParams: {
          pageNum: 1,
          pageSize: 10,
          baoJianLeiXing: null,
          pinZhong: null,
          zhuYaoYuanLiao: null,
          gongXiaoChengFen: null,
          baoJiangGongNeng: null,
          shiYiRenQun: null,
          zhiXingBiaoZhun: null,
          createTime: null,
          typeId: [],
          shenHe: null
        },
        // 表单参数
        form: {},
        // 表单校验
        rules: {
          // baoJianLeiXing: [
          //   { required: true, message: "1:营养型保健品 2:强化型保健品 3:功能型保健品 4:功能因子型保健品 5:细胞层级型保健品不能为空", trigger: "change" }
          // ],
          typeId: [
            { required: true, message: "类型不能为空", trigger: "blur" }
          ],
        }
      };
    },
    created() {
      this.getList();
    },
    methods: {
      /** 查询ID-08 保健品数据库列表 */
      getList() {
        this.loading = true;
        this.queryParams.params = {};
        if (null != this.daterangeCreateTime && '' != this.daterangeCreateTime) {
          this.queryParams.params["beginCreateTime"] = this.daterangeCreateTime[0];
          this.queryParams.params["endCreateTime"] = this.daterangeCreateTime[1];
        }
        listBao_jian_pin(this.queryParams).then(response => {
          this.bao_jian_pinList = response.rows;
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
          baoJianLeiXing: 1,
          pinZhong: null,
          zhuYaoYuanLiao: null,
          gongXiaoChengFen: null,
          baoJiangGongNeng: null,
          shiYiRenQun: null,
          zhiXingBiaoZhun: null,
          createTime: null,
          updateTime: null,
          typeId: ['10'],
          shenHe: 0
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
        this.daterangeCreateTime = [];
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
        this.title = "添加ID-08 保健品数据库";
      },
      /** 修改按钮操作 */
      handleUpdate(row) {
        this.reset();
        const id = row.id || this.ids
        getBao_jian_pin(id).then(response => {
          this.form = response.data;
          this.form.typeId = this.form.typeId.split(",");
          this.open = true;
          this.title = "修改ID-08 保健品数据库";
        });
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            this.form.typeId = this.form.typeId.join(",");
            if (this.form.id != null) {
              updateBao_jian_pin(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.open = false;
                this.getList();
              });
            } else {
              addBao_jian_pin(this.form).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.open = false;
                this.getList();
              });
            }
          }
        });
      },
      getValue: function(row) {
        // 修改值为已初审
        if (row.shenHe == 0){
          to_examine(row.id,1);
          // 修改值为已终审
        } else if (row.shenHe == 1){
          to_examine(row.id,2);
        } else if (row.shenHe == 2){
          this.$modal.msgSuccess("已终审！");
        }
        this.getList();
      },
      /** 删除按钮操作 */
      handleDelete(row) {
        const ids = row.id || this.ids;
        this.$modal.confirm('是否确认删除ID-08 保健品数据库编号为"' + ids + '"的数据项？').then(function() {
          return delBao_jian_pin(ids);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        }).catch(() => {});
      },
      /** 导出按钮操作 */
      handleExport() {
        this.download('admin/bao_jian_pin/export', {
          ...this.queryParams
        }, `bao_jian_pin_${new Date().getTime()}.xlsx`)
      }
    }
  };
</script>
