<template>
  <div>
    <div class="center_view">
      <div class="list_search_view">
        <el-form :model="searchQuery" class="search_form">
          <div class="search_view">
            <div class="search_label">
              车位编号：
            </div>
            <div class="search_box">
              <el-input v-model="searchQuery.cheweibianhao" class="search_inp" clearable
                        placeholder="车位编号">
              </el-input>
            </div>
          </div>
          <div class="search_view">
            <div class="search_label">
              车位状态：
            </div>
            <div class="search_box">
              <el-select
                  v-model="searchQuery.cheweizhuangtai"
                  class="search_sel"
                  clearable
                  placeholder="车位状态"
              >
                <el-option v-for="item in cheweizhuangtaiLists" :label="item" :value="item"></el-option>
              </el-select>
            </div>
          </div>
          <div class="search_btn_view">
            <el-button class="search_btn" size="small" type="primary" @click="searchClick()">搜索</el-button>
          </div>
        </el-form>
        <div class="btn_view">
          <el-button v-if="btnAuth('cheweixinxi','新增')" class="add_btn" type="success" @click="addClick">
            新增
          </el-button>
          <el-button v-if="btnAuth('cheweixinxi','车位统计')" class="statis_btn" type="warning" @click="echartClick1">
            车位统计
          </el-button>
        </div>
      </div>
      <div v-if="btnAuth('cheweixinxi','查看')"
           class="dataList"
      >
        <div v-for="(item,index) in list" :key="item.id" class="item">
          <template v-if="item.cheweitupian">
            <el-image v-if="item.cheweitupian.substring(0,4)=='http'" :preview-src-list="[item.cheweitupian.split(',')[0]]"
                      :src="item.cheweitupian.split(',')[0]"
                      preview-teleported></el-image>
            <el-image v-else :preview-src-list="[$config.url+item.cheweitupian.split(',')[0]]"
                      :src="$config.url+item.cheweitupian.split(',')[0]"
                      preview-teleported>
            </el-image>
          </template>
          <div class="title">车位编号：{{ item.cheweibianhao }}</div>
          <div class="title">车位状态：{{ item.cheweizhuangtai }}</div>
          <div class="btns">
            <el-button v-if=" btnAuth('cheweixinxi','查看')" class="view_btn" type="info" @click="infoClick(item.id)">
              详情
            </el-button>
            <el-button v-if=" btnAuth('cheweixinxi','修改')" class="edit_btn" type="primary"
                       @click="editClick(item.id)">
              修改
            </el-button>
            <el-button v-if="btnAuth('cheweixinxi','删除')" class="del_btn" type="danger" @click="delClick(item.id)">
              删除
            </el-button>
            <el-button v-if="btnAuth('cheweixinxi','预约')" class="cross_btn" type="success"
                       @click="cheweiyuyueCrossAddOrUpdateHandler(item,'cross','','','cheweizhuangtai','已停车','已停车,空闲'.split(',')[0])">
              预约
            </el-button>
          </div>
        </div>
      </div>
      <el-pagination
          v-model:current-page="listQuery.page"
          :hide-on-single-page="false"
          :layout="layouts.join(',')"
          :page-size="listQuery.limit"
          :page-sizes="[10, 20, 30, 40, 50, 100]"
          :style='{}'
          :total="total"
          background
          next-text="➨"
          prev-text="➨"
          @size-change="sizeChange"
          @current-change="currentChange"/>
    </div>
    <formModel ref="formRef" @formModelChange="formModelChange"></formModel>
    <!-- 统计图弹窗 -->
    <el-dialog v-model="echartVisible" title="统计图" width="70%">
      <div id="cheweizhuangtaiEchart1" style="width:100%;height:600px;"></div>
      <template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="echartVisible=false">取消</el-button>
				</span>
      </template>
    </el-dialog>
    <cheweiyuyueFormModel ref="cheweiyuyueFormModelRef" @formModelChange="formModelChange"></cheweiyuyueFormModel>
  </div>
</template>
<script setup>
import axios from 'axios'
import {computed, getCurrentInstance, inject, nextTick, onMounted, ref} from 'vue'
import {useRoute} from 'vue-router'
import {ElMessageBox} from 'element-plus'
import {useStore} from 'vuex';
import formModel from './formModel.vue'
import cheweiyuyueFormModel from '@/views/cheweiyuyue/formModel'

const store = useStore()
const user = computed(() => store.getters['user/session'])
const avatar = ref(store.state.user.avatar)
const context = getCurrentInstance()?.appContext.config.globalProperties;
//基础信息

const tableName = 'cheweixinxi'
const formName = '车位信息'
const route = useRoute()
//基础信息
onMounted(() => {
})
//列表数据
const list = ref(null)
const table = ref(null)
const listQuery = ref({
  page: 1,
  limit: 20,
  sort: 'id',
  order: 'desc'
})
const searchQuery = ref({})
const selRows = ref([])
const listLoading = ref(false)
const listChange = (row) => {
  nextTick(() => {
    //table.value.clearSelection()
    table.value.toggleRowSelection(row)
  })
}
//列表
const getList = () => {
  listLoading.value = true
  let params = JSON.parse(JSON.stringify(listQuery.value))
  params['sort'] = 'id'
  params['order'] = 'desc'
  if (searchQuery.value.cheweibianhao && searchQuery.value.cheweibianhao != '') {
    params['cheweibianhao'] = '%' + searchQuery.value.cheweibianhao + '%'
  }
  if (searchQuery.value.cheweizhuangtai && searchQuery.value.cheweizhuangtai != '') {
    params['cheweizhuangtai'] = searchQuery.value.cheweizhuangtai
  }
  context.$http({
    url: `${tableName}/page`,
    method: 'get',
    params: params
  }).then(res => {
    listLoading.value = false
    list.value = res.data.data.list
    total.value = Number(res.data.data.total)
  })
}
//删
const delClick = (id) => {
  let ids = ref([])
  if (id) {
    ids.value = [id]
  } else {
    if (selRows.value.length) {
      for (let x in selRows.value) {
        ids.value.push(selRows.value[x].id)
      }
    } else {
      return false
    }
  }
  ElMessageBox.confirm(`是否删除选中${formName}`, '提示', {
    confirmButtonText: '是',
    cancelButtonText: '否',
    type: 'warning',
  }).then(() => {
    context.$http({
      url: `${tableName}/delete`,
      method: 'post',
      data: ids.value
    }).then(res => {
      context?.$toolUtil.message('删除成功', 'success', () => {
        getList()
      })
    })
  })
}
//多选
const handleSelectionChange = (e) => {
  selRows.value = e
}
//列表数据
//分页
const total = ref(0)
const layouts = ref(["total", "prev", "pager", "next", "sizes", "jumper"])
const sizeChange = (size) => {
  listQuery.value.limit = size
  getList()
}
const currentChange = (page) => {
  listQuery.value.page = page
  getList()
}
//分页
//权限验证
const btnAuth = (e, a) => {
  return context?.$toolUtil.isAuth(e, a)
}
//搜索
const cheweizhuangtaiLists = ref([])
const getcheweizhuangtaiLists = () => {
  cheweizhuangtaiLists.value = '已停车,空闲'.split(',')
}
getcheweizhuangtaiLists()
const searchClick = () => {
  listQuery.value.page = 1
  getList()
}
//表单
const formRef = ref(null)
const formModelChange = () => {
  searchClick()
}
const addClick = () => {
  formRef.value.init()
}
const editClick = (id = null) => {
  if (id) {
    formRef.value.init(id, 'edit')
    return
  }
  if (selRows.value.length) {
    formRef.value.init(selRows.value[0].id, 'edit')
  }
}

const infoClick = (id = null) => {
  if (id) {
    formRef.value.init(id, 'info')
  } else if (selRows.value.length) {
    formRef.value.init(selRows.value[0].id, 'info')
  }
}
// 表单
// 预览文件
const preClick = (file) => {
  if (!file) {
    context?.$toolUtil.message('文件不存在', 'error')
  }
  window.open(context?.$config.url + file)
}
// 下载文件
const download = (file) => {
  if (!file) {
    context?.$toolUtil.message('文件不存在', 'error')
  }
  let arr = file.replace(new RegExp('file/', "g"), "")
  axios.get((location.href.split(context?.$config.name).length > 1 ? location.href.split(context?.$config.name)[0] : '') + context?.$config.name + '/file/download?fileName=' + arr, {
    headers: {
      token: context?.$toolUtil.storageGet('Token')
    },
    responseType: "blob"
  }).then(({
             data
           }) => {
    const binaryData = [];
    binaryData.push(data);
    const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
      type: 'application/pdf;chartset=UTF-8'
    }))
    const a = document.createElement('a')
    a.href = objectUrl
    a.download = arr
    // a.click()
    // 下面这个写法兼容火狐
    a.dispatchEvent(new MouseEvent('click', {
      bubbles: true,
      cancelable: true,
      view: window
    }))
    window.URL.revokeObjectURL(data)
  })
}
// 统计图1
const echarts = inject("echarts")
const echartVisible = ref(false)
const echartClick1 = () => {
  echartVisible.value = true
  nextTick(() => {
    var cheweizhuangtaiEchart1 = echarts.init(document.getElementById("cheweizhuangtaiEchart1"), 'theme');
    context.$http({
      url: `${tableName}/group/cheweizhuangtai`,
      method: 'get'
    }).then(res => {
      let obj = res.data.data
      let xAxis = [];
      let yAxis = [];
      let dataList = []
      for (let i = 0; i < obj.length; i++) {
        xAxis.push(obj[i].cheweizhuangtai);
        yAxis.push(parseFloat((obj[i].total)));
        dataList.push({
          value: parseFloat((obj[i].total)),
          name: obj[i].cheweizhuangtai
        })
      }
      var option = {};
      option = {
        title: {
          text: '车位统计',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: '{b} : {c}'
        },
        xAxis: {
          data: xAxis,
          type: 'category',
          axisLabel: {
            "interval": 0,
            "rotate": 30
          }
        },
        yAxis: {
          type: 'value',
          "minInterval": 1
        },
        series: {
          data: yAxis,
          type: 'bar',
          barWidth: 20
        }
      }
      // 使用刚指定的配置项和数据显示图表。
      cheweizhuangtaiEchart1.setOption(option);
      //根据窗口的大小变动图表
      window.onresize = function () {
        cheweizhuangtaiEchart1.resize();
      };
    })
  })
}

const cheweiyuyueFormModelRef = ref(null)
const cheweiyuyueCrossAddOrUpdateHandler = (row, type, crossOptAudit, crossOptPay, statusColumnName, tips, statusColumnValue) => {
  if (statusColumnName != '' && !statusColumnName.startsWith("[")) {
    var obj = row
    for (var o in obj) {
      if (o == statusColumnName && obj[o] == statusColumnValue) {
        context?.$toolUtil.message(tips, 'error')
        return;
      }
    }
  }
  nextTick(() => {
    cheweiyuyueFormModelRef.value.init(row.id, 'cross', '预约', row, 'cheweixinxi', statusColumnName, tips, statusColumnValue)
  })
}
//初始化
const init = () => {
  cheweizhuangtaiLists.value = '已停车,空闲'.split(',')
  getList()
}
init()
</script>
<style lang="scss" scoped>

// 操作盒子
.list_search_view {
  // 搜索盒子
  .search_form {
    // 子盒子
    .search_view {
      // 搜索label
      .search_label {
      }

      // 搜索item
      .search_box {
        // 输入框
        :deep(.search_inp) {
        }

        // 下拉框
        :deep(.search_sel) {
          //去掉默认样式
          .select-trigger {
            height: 100%;

            .el-input {
              height: 100%;
            }
          }
        }
      }
    }

    // 搜索按钮盒子
    .search_btn_view {
      // 搜索按钮
      .search_btn {
      }

      // 搜索按钮-悬浮
      .search_btn:hover {
      }
    }
  }

  //头部按钮盒子
  .btn_view {
    // 其他
    :deep(.el-button--default) {
    }

    // 其他-悬浮
    :deep(.el-button--default:hover) {
    }

    // 新增
    :deep(.el-button--success) {
    }

    // 新增-悬浮
    :deep(.el-button--success:hover) {
    }

    // 删除
    :deep(.el-button--danger) {
    }

    // 删除-悬浮
    :deep(.el-button--danger:hover) {
    }

    // 统计
    :deep(.el-button--warning) {
    }

    // 统计-悬浮
    :deep(.el-button--warning:hover) {
    }
  }
}

// 表格样式
.el-table {
  :deep(.el-table__header-wrapper) {
    thead {
      tr {
        th {
          .cell {
          }
        }
      }
    }
  }

  :deep(.el-table__body-wrapper) {
    tbody {
      tr {
        td {
          .cell {
            // 编辑
            .el-button--primary {
            }

            // 编辑-悬浮
            .el-button--primary:hover {
            }

            // 详情
            .el-button--info {
            }

            // 详情-悬浮
            .el-button--info:hover {
            }

            // 删除
            .el-button--danger {
            }

            // 删除-悬浮
            .el-button--danger:hover {
            }

            // 跨表
            .el-button--success {
            }

            // 跨表-悬浮
            .el-button--success:hover {
            }

            // 操作
            .el-button--warning {
            }

            // 操作-悬浮
            .el-button--warning:hover {
            }
          }
        }
      }

      tr:hover {
        td {
        }
      }
    }
  }
}

// 分页器
.el-pagination {
  // 总页码
  :deep(.el-pagination__total) {
  }

  // 上一页
  :deep(.btn-prev) {
  }

  // 下一页
  :deep(.btn-next) {
  }

  // 上一页禁用
  :deep(.btn-prev:disabled) {
  }

  // 下一页禁用
  :deep(.btn-next:disabled) {
  }

  // 页码
  :deep(.el-pager) {
    // 数字
    .number {
    }

    // 数字悬浮
    .number:hover {
    }

    // 选中
    .number.is-active {
    }
  }

  // sizes
  :deep(.el-pagination__sizes) {
    display: inline-block;
    vertical-align: top;
    font-size: 13px;
    line-height: 28px;
    height: 28px;

    .el-select {
    }
  }

  // 跳页
  :deep(.el-pagination__jump) {
    // 输入框
    .el-input {
    }
  }
}
</style>
