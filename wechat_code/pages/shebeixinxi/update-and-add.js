// pages/edit/edit.js

const {
detail,
option,
update,
add,
list,
follow,
faceMatch,
session,
rubbish,
levelOption,
baiduIdentify
} = require("../../api/index.js")

const des = require('../../utils/des.js')
const utils = require("../../utils/index.js")

Page({

/**
* 页面的初始数据
*/
data: {
imgIcon: "../../static/upload.png",
editStatus: false,
baseURL:'',
sessionReadArr:[],

detailList: null,
id: "",
cross:"",
ruleForm:{},
userid:getApp().globalData.userInfo.id,
userInfo:getApp().globalData.userInfo,
ro:{
},

shebeibianhao:"",
shebeimingcheng:"",
shebeitupian:"",
shebeixinghao:"",
shebeiweizhi:"",
caigouriqi:"请选择日期",
shebeizhuangtaiList:"正常,损坏".split(','),
shebeizhuangtaiIndex:0,
zhuyishixiang:"",
shebeiyongtu:"",
},


/**
* 生命周期函数--监听页面加载
*/
async onLoad(options) {
let userid
if (options?.id) {
this.setData({
editStatus: true
})

}
let nowTable = wx.getStorageSync("nowTable");
const res = await session(nowTable)
if(res.data.code==0){
getApp().globalData.userInfo=res?.data
userid = res?.data.id
this.setData({
userid
})

}
let baseURL =wx.getStorageSync('baseURL') + '/'
const id = getApp().globalData.detailId
this.setData({
refid:id,
baseURL
})
//人脸识别
this.setData({
shebeizhuangtaiList:  "正常,损坏".split(',')

})
let  ro=this.data.ro
if(options?.cross){
var obj = wx.getStorageSync('crossObj');
let refobjempty={}
for (var o in obj){
if(o=='shebeibianhao'){
    refobjempty["shebeibianhao"]=obj[o]
ro.shebeibianhao = true;
continue;
}else{
    refobjempty["shebeibianhao"]=this.getUUID()
}

if(o=='shebeimingcheng'){
    refobjempty["shebeimingcheng"]=obj[o]
ro.shebeimingcheng = true;
continue;
}else{
}

if(o=='shebeitupian'){
 refobjempty['shebeitupian']=obj[o];
 refobjempty['shebeitupianPath']=baseURL+ obj[o].split(",")[0];
ro.shebeitupian = true;
continue;
}else{
}

if(o=='shebeixinghao'){
    refobjempty["shebeixinghao"]=obj[o]
ro.shebeixinghao = true;
continue;
}else{
}

if(o=='shebeiweizhi'){
    refobjempty["shebeiweizhi"]=obj[o]
ro.shebeiweizhi = true;
continue;
}else{
}

if(o=='zhuyishixiang'){
    refobjempty["zhuyishixiang"]=obj[o]
ro.zhuyishixiang = true;
continue;
}else{
}

if(o=='shebeiyongtu'){
    refobjempty["shebeiyongtu"]=obj[o]
ro.shebeiyongtu = true;
continue;
}else{
}

if(o=='shebeixiangqing'){
 getApp().globalData.editorContent=obj[o]
ro.shebeixiangqing = true;
continue;
}else{
}

if(o=='caigouriqi'){
    refobjempty["caigouriqi"]=obj[o]
ro.caigouriqi = true;
continue;
}else{
}

if(o=='shebeizhuangtai'){
    refobjempty["shebeizhuangtai"]=obj[o]
ro.shebeizhuangtai = true;
continue;
}else{
}

}

let  statusColumnName=wx.getStorageSync('statusColumnName');
statusColumnName=statusColumnName.replace('[',"").replace(']',"");
this.setData({
ro,
cross:options?.cross,
statusColumnName
})
this.setData(refobjempty)
}
if(id){
// 如果上一级页面传递了id，获取改id数据信息
const data=getApp().globalData.detailList;
let dataEmpty={};
const  def_10= 0  ;
this.data.shebeizhuangtaiList.map((v, index) => {
if (v == data.shebeizhuangtai|| (v == def_10 && def_10 !=null)) {
 this.setData({
   shebeizhuangtaiIndex: index,
   shebeizhuangtai: v,
 })
}else if (this.data.shebeizhuangtaiList.length == 1) {
 this.setData({
   shebeizhuangtaiIndex: 0,
   shebeizhuangtai: v,
 })
}
})
for (var o in data){



if(o=='shebeitupian') {
dataEmpty['shebeitupian']=data[o];
dataEmpty['shebeitupianPath']=baseURL+ data[o].split(",")[0];
}





if(o=='shebeixiangqing') {
 getApp().globalData.editorContent = data[o];
}


}
const url = wx.getStorageSync("baseURL") + "/"
const detailList = data
let  objtemp= {
detailList,
'ro.shebeibianhao':true,
 shebeibianhao: data.shebeibianhao ? data.shebeibianhao  : this.getUUID(),
 shebeitupian:data?.shebeitupian?.split(',')[0],
 shebeitupianPath:baseURL+data?.shebeitupian?.split(',')[0],
 shebeizhuangtai:this.data.shebeizhuangtaiList[this.data.shebeizhuangtaiIndex],
}
this.data.editStatus? getApp().globalData.editorContent=data.shebeixiangqing:""
this.setData(objtemp);

//ss读取
let h = this.data
let c = this.data
let d1 = this.data
let d2 = this.data
this.setData({
});
this.setData(dataEmpty)
}else {
this.setData({
shebeibianhao: this.getUUID(),
})
}
// ss读取
let sessionReadArr=[]
this.setData({
cross:options?.cross,
ro,
id,
})

if (wx.getStorageSync('raffleType') ) {
 wx.removeStorageSync('raffleType')
 setTimeout(() => {
  this.submit()
 }, 300)
}










},
getUUID () {
return new Date().getTime();
},
onUnload: function () {
getApp().globalData.editorContent = ''
getApp().globalData.editorContent = ''
getApp().globalData.editorContent = ''
},
onShow() {

},
 commentScore(e){
 if(this.data?.commentScore){
  this.setData({
   commentScore:e.detail
  })
 }
 },






//shebeizhuangtai, 0
// 下拉变化
shebeizhuangtaiChange(e) {
this.setData({
 shebeizhuangtaiIndex:   e.detail.value,
 shebeizhuangtai :this.data.shebeizhuangtaiList[e.detail.value]
})
},





















uploadshebeitupian() {
wx.chooseImage({
count: 1,
sizeType: ['compressed'],
sourceType: ['album', 'camera'],
success: async (res) => {
const tempFilePaths = res.tempFilePaths;
// 本地临时图片的路径
this.setData({
 shebeitupianPath: tempFilePaths[0]
})
let _this = this;
// 上传网络图片
const baseURL = wx.getStorageSync('baseURL')
wx.uploadFile({
url: `${baseURL}/file/upload`,
filePath: res.tempFilePaths[0],
name: 'file',
header: {
 'Token': wx.getStorageSync('token')
},
success: (uploadFileRes) => {
 let result = JSON.parse(uploadFileRes.data);
// result.file是上传成功为网络图片的名称
 if (result.code == 0) {
  this.setData({
    shebeitupian: 'file/' + result.file
  })
 } else {
  wx.showToast({
   title: result.msg,
   icon: 'none',
   duration: 2000
  });
 }
}
})

this.setData({
face: tempFilePaths[0]
});

}
})
},












zhuyishixiangInput(e){
this.setData({
zhuyishixiang: e.detail.value // 每次输入变化时更新文本框的值
});},




zhuyishixiangInput(e) {
this.setData({
zhuyishixiang: e.detail.value // 每次输入变化时更新文本框的值
});
},
shebeiyongtuInput(e){
this.setData({
shebeiyongtu: e.detail.value // 每次输入变化时更新文本框的值
});},




shebeiyongtuInput(e) {
this.setData({
shebeiyongtu: e.detail.value // 每次输入变化时更新文本框的值
});
},








caigouriqiChange(e) {
this.setData({
caigouriqi: e.detail.value
})
let h = this.data;
let c=this.data
let d2 = this.data
},






async submit() {
let that = this
var query = wx.createSelectorQuery();
// 在 Page 中的某个方法中调用
query.select('#zhuyishixiang').boundingClientRect();
query.exec(function (res) {
//res就是 所有标签为v1的元素的信息 的数组
that.setData({
zhuyishixiang: res[0]?.dataset?.info
})
})
// 在 Page 中的某个方法中调用
query.select('#shebeiyongtu').boundingClientRect();
query.exec(function (res) {
//res就是 所有标签为v1的元素的信息 的数组
that.setData({
shebeiyongtu: res[0]?.dataset?.info
})
})
if(this.data.caigouriqi?.includes("请选择") || this.data.caigouriqi==""){
wx.showToast({
icon: "none",
title: `采购日期不能为空`,
})
return
}

const baseURL = wx.getStorageSync('baseURL') + "/"
const regex = new RegExp(baseURL, "g");
const obj={
shebeibianhao: this.data. shebeibianhao,
shebeimingcheng: this.data. shebeimingcheng,
shebeitupian:this.data.shebeitupian?.replace(regex, ""),
shebeixinghao: this.data. shebeixinghao,
shebeiweizhi: this.data. shebeiweizhi,
zhuyishixiang: this.data. zhuyishixiang,
shebeiyongtu: this.data. shebeiyongtu,
shebeixiangqing: getApp().globalData.editorContent,
caigouriqi: this.data. caigouriqi,
shebeizhuangtai:this.data.shebeizhuangtai?this.data.shebeizhuangtai:this.data.shebeizhuangtaiList[this.data.shebeizhuangtaiIndex],
}
const detailId= getApp().globalData.detailId
const tableName= `shebeixinxi`
//跨表计算判断
var obj2;
var  ruleForm=obj
obj2 = ruleForm
this.data.refid==""? ruleForm['refid']= getApp().globalData.detailId:""
ruleForm['userid']=getApp().globalData.userInfo.id;
var userInfo=getApp().globalData.userInfo
const sessionReadArr=this.data.sessionReadArr
const phonePattern = /^\(?\d{3}\)?[-.\s]?\d{3}[-.\s]?\d{4}$/;
const mobilePattern = /^(?:\+?86)?1[3-9]\d{9}$/;
const emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
const idPattern = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[1-2]\d|3[0-1])\d{3}[\dxX]$/;
const urlPattern = /^(http|https):\/\/[\w\-]+(\.[\w\-]+)+[/#?]?.*$/;




if(!this.data.shebeimingcheng ){
wx.showToast({
icon: "none",
title: `设备名称不能为空`,
})
return
}








if(!this.data.shebeixinghao ){
wx.showToast({
icon: "none",
title: `设备型号不能为空`,
})
return
}




















let shebeixiangqing=  getApp().globalData.editorContent
ruleForm['shebeixiangqing']=getApp().globalData.editorContent
if(shebeixiangqing==='' ){
wx.showToast({
icon: "none",
title: `设备详情不能为空`,
})
return
}









if(this.data.shebeizhuangtaiList[this.data.shebeizhuangtaiIndex]==undefined && !this.data.shebeizhuangtai ){
wx.showToast({
icon: "none",
title: `设备状态不能为空`,
})
return
}
//更新跨表属性
var crossuserid;
var crossrefid;
var crossoptnum;
if(this.data.cross) {
wx.setStorageSync('crossCleanType', true);
var statusColumnName = wx.getStorageSync('statusColumnName');
var statusColumnValue = wx.getStorageSync('statusColumnValue');
if (statusColumnName != '') {
obj2 = wx.getStorageSync('crossObj');
if (!statusColumnName.startsWith("[")) {
for (var o in obj2) {
if (statusColumnName==o){
obj2[o] = statusColumnValue;
}

}
var table = wx.getStorageSync('crossTable');

await update(table, obj2)
} else {

crossuserid =getApp().globalData.userInfo.id
crossrefid =  this.data.id
crossoptnum = wx.getStorageSync('statusColumnName');
crossoptnum = crossoptnum.replace(/\[/, "").replace(/\]/, "");
}
}
}
this.data.cross ? (crossrefid = obj2.id, crossuserid =getApp().globalData.userInfo.id) : ""
ruleForm?.crossrefid==undefined? ( ruleForm["crossrefid"] = obj2.id, ruleForm["crossuserid"] =getApp().globalData.userInfo.id ): "";
ruleForm?.shhf?ruleForm.shhf=this.data.shhf:''
if(crossrefid && crossuserid) {
ruleForm['crossuserid'] =getApp().globalData.userInfo.id;
ruleForm['crossrefid'] =obj2.id;
this.setData({
ruleForm
})
let params = {
page: 1,
limit: 10,
crossuserid: crossuserid,
crossrefid: crossrefid,
}
const tips = wx.getStorageSync('tips')
let corssRes = await list(`shebeixinxi`, params)
crossoptnum = wx.getStorageSync('statusColumnName');
crossoptnum = crossoptnum.match(/\d+/g);
if (corssRes?.data?.total >= parseInt(crossoptnum)) {
wx.showToast({
icon: "none",
title: tips,
})
wx.removeStorageSync('crossCleanType');
return ;
}
else {
//跨表计算
if (ruleForm.id ) {
await update(`shebeixinxi`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
 await add(`shebeixinxi`, ruleForm)
}
}
}
else {
//跨表计算
if (ruleForm.id || this.data.editStatus) {
this.data.editStatus?ruleForm['id']= getApp().globalData.detailId:""
await update(`shebeixinxi`, ruleForm)
}
else {
 this.data?.commentScore?ruleForm['score']= this.data.commentScore:'';
await add(`shebeixinxi`, ruleForm)
}
}
getApp().globalData.editorContent=''
wx.showToast({
title: '提交成功',
icon: "none"
})
const preId = getApp().globalData.detailId

if(table){
let res = await detail(table, preId)
if(res.code==0){
getApp().globalData.detailList = res.data
}

}
wx.navigateBack({
delta: 1,
complete: () => {
// 触发事件通知，传递需要更新的数据
const pages = getCurrentPages();
if (pages.length >= 1) {
const prePage = pages[pages.length - 2];
prePage.onLoad(); //
}
}
})

},
onHide() {

},


/**
* 生命周期函数--监听页面卸载
*/
onUnload() {

},


/**
* 页面相关事件处理函数--监听用户下拉动作
*/
onPullDownRefresh() {

},

/**
* 页面上拉触底事件的处理函数
*/
onReachBottom() {

},

/**
* 用户点击右上角分享
*/
onShareAppMessage() {

}
})