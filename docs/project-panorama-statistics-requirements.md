# 全景统计项目接口需求分析

## 1. 背景与目标

新增“全景统计项目”查询接口，用于按“专项 + 年度”汇总项目全生命周期关键数据。页面样式可参考现有截图的“表格 + 图表”布局，但统计字段不照搬截图字段；确定展示维度为“专项”和“年度”，其余字段根据当前工程已有项目、预立项、预算、合同、付款数据能力设计。

本需求基于当前后端代码分析：

- 项目申报主表：`PMS_XMXX`
- 年度专项配置表：`PMS_YEARLY_SPECIAL_PROJECT`
- 预算申请表：`YSSQ_ML`
- 合同表：`CONTRACT_PROJECT_ML`、`CONTRACT_PROJECT_GLMX`
- 付款表：`PAY_PROJECT_ML`

## 2. 统计口径

### 2.1 统计主维度

| 展示字段 | 接口字段 | 来源 | 说明 |
| --- | --- | --- | --- |
| 专项 | `specialProjectName` | `PMS_XMXX.ZXMC`，可关联 `PMS_YEARLY_SPECIAL_PROJECT.SPECIAL_PROJECT_NAME` | 建议同时返回 `specialProjectCode`，前端展示名称，后端按代码优先分组 |
| 年度 | `year` | 建议使用 `PMS_XMXX.KJND` / `PMS_YEARLY_SPECIAL_PROJECT.KJND` | 当前工程中 `KJND` 为会计年度，`SBND` 为申报年度；全景统计建议以 `KJND` 作为默认年度口径 |

> 注意：现有 `ProjectQueryParams.kjnd` 在部分汇总列表中实际过滤的是 `PMS_XMXX.SBND`，但项目进度明细中过滤的是 `PMS_XMXX.KJND`。新接口需要明确年度口径，避免沿用旧参数造成歧义。

### 2.2 数据范围

默认统计当前登录机构数据：

- `GSDM = LoginInfo.getCurrCorpCode()`
- 项目主表默认过滤 `DEL = 0`
- 年度专项配置默认过滤 `DEL = 0`
- 合同只统计已审核通过合同：参考现有进度 SQL，`CONTRACT_PROJECT_ML.SHZT = 2` 且 `DEL = 0`
- 预算只统计终审预算：参考现有进度 SQL，`YSSQ_ML.SHZT = 4`
- 付款默认统计未删除付款：`PAY_PROJECT_ML.DEL = 0`

## 3. 建议展示字段与计算方式

### 3.1 基础统计字段

| 展示字段 | 接口字段 | 计算方式 |
| --- | --- | --- |
| 专项 | `specialProjectName` | 分组字段，优先按专项代码 `ZXDM` 分组，名称取 `ZXMC` |
| 年度 | `year` | 分组字段，默认 `KJND` |
| 项目总数 | `projectCount` | `COUNT(DISTINCT PMS_XMXX.XMBH)` |

### 3.2 金额统计字段

| 展示字段 | 接口字段 | 计算方式 |
| --- | --- | --- |
| 申报金额合计 | `applyAmountTotal` | `SUM(PMS_XMXX.SBJE)` |
| 计划预算合计 | `planBudgetTotal` | `SUM(PMS_XMXX.ZJJHYS)` |
| 执行预算合计 | `executionBudgetTotal` | `SUM(YSSQ_ML.YSSQJE)`，仅统计 `YSSQ_ML.SHZT = 4` |
| 已签合同金额 | `contractAmountTotal` | `SUM(CONTRACT_PROJECT_GLMX.HTJE)`，经 `CONTRACT_PROJECT_ML` 按项目编号关联，且合同主表已审核、未删除 |
| 已付款金额 | `paidAmountTotal` | `SUM(PAY_PROJECT_ML.BCZFJE)` |
| 预算结余 | `budgetBalance` | `executionBudgetTotal - paidAmountTotal` |
| 预算执行率 | `budgetExecutionRate` | `paidAmountTotal / executionBudgetTotal * 100%`；执行预算为 0 时返回 `0%` |
| 合同占预算比例 | `contractBudgetRate` | `contractAmountTotal / executionBudgetTotal * 100%`；执行预算为 0 时返回 `0%` |
| 付款占合同比例 | `paymentContractRate` | `paidAmountTotal / contractAmountTotal * 100%`；合同金额为 0 时返回 `0%` |
| 预算批复率 | `budgetApprovalRate` | `executionBudgetTotal / planBudgetTotal * 100%`；计划预算为 0 时返回 `0%` |

### 3.3 审核状态统计字段

项目审核状态来自 `PMS_XMXX.SHZT`，现有注释口径为：

- `1`：已保存
- `2`：已提交
- `3`：审核中
- `4`：已终审
- `5`：已退回
- `6`：已暂存

| 展示字段 | 接口字段 | 计算方式 |
| --- | --- | --- |
| 已保存数 | `savedCount` | `COUNT(CASE WHEN SHZT = 1 THEN 1 END)` |
| 已提交数 | `submittedCount` | `COUNT(CASE WHEN SHZT = 2 THEN 1 END)` |
| 审核中数 | `auditingCount` | `COUNT(CASE WHEN SHZT = 3 THEN 1 END)` |
| 已终审数 | `finalApprovedCount` | `COUNT(CASE WHEN SHZT = 4 THEN 1 END)` |
| 已退回数 | `returnedCount` | `COUNT(CASE WHEN SHZT = 5 THEN 1 END)` |
| 暂存数 | `temporaryCount` | `COUNT(CASE WHEN SHZT = 6 THEN 1 END)` |
| 终审率 | `finalApprovedRate` | `finalApprovedCount / projectCount * 100%` |
| 退回率 | `returnedRate` | `returnedCount / projectCount * 100%` |

### 3.4 项目阶段统计字段

项目流程阶段来自 `PMS_XMXX.LCZT`，现有注释口径为：

- `1`：申报
- `2`：论证
- `3`：申购
- `4`：签订
- `5`：建设
- `6`：验收
- `7`：支付

| 展示字段 | 接口字段 | 计算方式 |
| --- | --- | --- |
| 申报阶段数 | `declareStageCount` | `COUNT(CASE WHEN LCZT = 1 THEN 1 END)` |
| 论证阶段数 | `argumentStageCount` | `COUNT(CASE WHEN LCZT = 2 THEN 1 END)` |
| 申购阶段数 | `purchaseStageCount` | `COUNT(CASE WHEN LCZT = 3 THEN 1 END)` |
| 签订阶段数 | `contractStageCount` | `COUNT(CASE WHEN LCZT = 4 THEN 1 END)` |
| 建设阶段数 | `constructionStageCount` | `COUNT(CASE WHEN LCZT = 5 THEN 1 END)` |
| 验收阶段数 | `acceptanceStageCount` | `COUNT(CASE WHEN LCZT = 6 THEN 1 END)` |
| 支付阶段数 | `paymentStageCount` | `COUNT(CASE WHEN LCZT = 7 THEN 1 END)` |
| 支付阶段占比 | `paymentStageRate` | `paymentStageCount / projectCount * 100%` |

### 3.5 核心进度比例字段

此类字段建议作为全景统计的重点指标展示。为保证比例可解释，每个比例字段都建议同时返回对应数量字段。

| 展示字段 | 接口字段 | 建议计算方式 |
| --- | --- | --- |
| 已论证项目数 | `arguedProjectCount` | 推荐：`COUNT(CASE WHEN LCZT >= 3 THEN 1 END)`，表示已完成论证并进入后续环节；如业务要求“论证通过”，可改用 `SFJSLZ = 1` 或 `SFKXXLZ = 1` |
| 论证率 | `argumentRate` | `arguedProjectCount / projectCount * 100%` |
| 已签约项目数 | `signedProjectCount` | 推荐：按合同表聚合后，`COUNT(CASE WHEN contractAmount > 0 THEN 1 END)`；若只按流程阶段，则可用 `LCZT >= 4` |
| 签约率 | `signingRate` | `signedProjectCount / projectCount * 100%` |
| 已开工/建设项目数 | `constructionStartedCount` | `COUNT(CASE WHEN LCZT >= 5 THEN 1 END)` |
| 开工/建设率 | `constructionStartedRate` | `constructionStartedCount / projectCount * 100%` |
| 已完工项目数 | `completedProjectCount` | 推荐：`COUNT(CASE WHEN LCZT >= 6 THEN 1 END)`，以进入验收或支付阶段视为完工；如存在验收单据，可改为验收终审通过数 |
| 完工率 | `completionRate` | `completedProjectCount / projectCount * 100%` |
| 已付款项目数 | `paidProjectCount` | 推荐：按付款表聚合后，`COUNT(CASE WHEN paidAmount > 0 THEN 1 END)`；若只按流程阶段，则可用 `LCZT >= 7` |
| 付款率 | `paymentRate` | `paidProjectCount / projectCount * 100%` |

### 3.6 时间与风险统计字段

| 展示字段 | 接口字段 | 计算方式 |
| --- | --- | --- |
| 最早申报时间 | `firstApplyTime` | `MIN(PMS_XMXX.SBSJ)` |
| 最近申报时间 | `lastApplyTime` | `MAX(PMS_XMXX.SBSJ)` |
| 已逾期项目数 | `overdueProjectCount` | `COUNT(CASE WHEN PROJECT_END_TIME < SYSDATE AND LCZT < 6 THEN 1 END)`；是否以验收前算逾期需业务确认 |
| 即将到期项目数 | `nearDueProjectCount` | `COUNT(CASE WHEN PROJECT_END_TIME BETWEEN SYSDATE AND SYSDATE + nearDueDays AND LCZT < 6 THEN 1 END)` |
| 逾期率 | `overdueRate` | `overdueProjectCount / projectCount * 100%` |
| 即将到期率 | `nearDueRate` | `nearDueProjectCount / projectCount * 100%` |

## 4. 建议图表数据

接口可在同一次返回中附带图表块，便于页面展示全景概览：

| 图表 | 接口字段 | 数据来源 |
| --- | --- | --- |
| 金额结构饼图 | `amountChart` | 计划预算、执行预算、已签合同、已付款 |
| 审核状态分布饼图 | `auditStatusChart` | `SHZT` 分桶 |
| 流程阶段分布饼图 | `stageChart` | `LCZT` 分桶 |
| 核心进度比例图 | `progressRateChart` | 论证率、签约率、开工/建设率、完工率、付款率 |
| 年度趋势折线图 | `yearTrendChart` | 按年度汇总项目数、预算、付款 |

若列表页只需要表格，图表数据可通过 `includeChart = true/false` 控制，避免不必要计算。

## 5. 查询接口设计

### 5.1 接口建议

- 请求方式：`POST`
- 接口路径：`/project/qry/queryProjectPanoramaStatistics`
- 返回形式：分页列表 + 汇总合计 + 可选图表数据

### 5.2 请求参数

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `year` | `String` | 否 | 年度，默认不传表示全部年度；建议对应 `KJND` |
| `yearType` | `String` | 否 | 年度口径：`KJND` 会计年度、`SBND` 申报年度；默认 `KJND` |
| `specialProjectCode` | `String` | 否 | 专项代码，精确过滤 |
| `specialProjectName` | `String` | 否 | 专项名称，模糊过滤 |
| `projectTypeCode` | `String` | 否 | 专项类型代码，对应 `ZXLXDM` / `TYPE_CODE` |
| `projectTypeName` | `String` | 否 | 专项类型名称，对应 `ZXLXMC` / `TYPE_NAME` |
| `applyDeptCode` | `String` | 否 | 申报部门代码，对应 `SBBMDM` |
| `useDeptCode` | `String` | 否 | 使用/责任部门代码，对应 `SYBMDM` |
| `auditStatus` | `Integer` | 否 | 审核状态 `SHZT` |
| `flowStatus` | `Integer` | 否 | 流程状态 `LCZT` |
| `applyStartTime` | `String` | 否 | 申报开始时间，对应 `SBSJ >= applyStartTime` |
| `applyEndTime` | `String` | 否 | 申报结束时间，对应 `SBSJ <= applyEndTime` |
| `keyword` | `String` | 否 | 模糊搜索项目编号/项目名称/专项名称 |
| `includeFund` | `Boolean` | 否 | 是否统计预算、合同、付款数据，默认 `true` |
| `includeChart` | `Boolean` | 否 | 是否返回图表数据，默认 `false` |
| `nearDueDays` | `Integer` | 否 | 即将到期天数，默认 `30` |
| `pageNum` | `Integer` | 否 | 当前页，默认 `1` |
| `pageSize` | `Integer` | 否 | 每页数量，默认 `10` |

### 5.3 请求示例

```json
{
  "year": "2026",
  "yearType": "KJND",
  "specialProjectName": "信息化",
  "projectTypeCode": "",
  "applyDeptCode": "",
  "auditStatus": null,
  "flowStatus": null,
  "applyStartTime": "2026-01-01 00:00:00",
  "applyEndTime": "2026-12-31 23:59:59",
  "keyword": "",
  "includeFund": true,
  "includeChart": true,
  "nearDueDays": 30,
  "pageNum": 1,
  "pageSize": 10
}
```

### 5.4 响应字段建议

```json
{
  "total": 1,
  "list": [
    {
      "specialProjectCode": "ZX001",
      "specialProjectName": "信息化项目",
      "year": "2026",
      "projectTypeCode": "LX001",
      "projectTypeName": "数字化",
      "projectCount": 22,
      "applyAmountTotal": 12000000,
      "planBudgetTotal": 10000000,
      "executionBudgetTotal": 9500000,
      "contractAmountTotal": 7000000,
      "paidAmountTotal": 4200000,
      "budgetBalance": 5300000,
      "budgetExecutionRate": "44.21%",
      "contractBudgetRate": "73.68%",
      "paymentContractRate": "60.00%",
      "budgetApprovalRate": "95.00%",
      "savedCount": 1,
      "submittedCount": 2,
      "auditingCount": 3,
      "finalApprovedCount": 16,
      "returnedCount": 0,
      "temporaryCount": 0,
      "finalApprovedRate": "72.73%",
      "returnedRate": "0.00%",
      "declareStageCount": 2,
      "argumentStageCount": 3,
      "purchaseStageCount": 4,
      "contractStageCount": 5,
      "constructionStageCount": 6,
      "acceptanceStageCount": 1,
      "paymentStageCount": 1,
      "paymentStageRate": "4.55%",
      "arguedProjectCount": 17,
      "argumentRate": "77.27%",
      "signedProjectCount": 12,
      "signingRate": "54.55%",
      "constructionStartedCount": 8,
      "constructionStartedRate": "36.36%",
      "completedProjectCount": 2,
      "completionRate": "9.09%",
      "paidProjectCount": 5,
      "paymentRate": "22.73%",
      "firstApplyTime": "2026-01-10 09:00:00",
      "lastApplyTime": "2026-05-12 15:30:00",
      "overdueProjectCount": 1,
      "nearDueProjectCount": 2,
      "overdueRate": "4.55%",
      "nearDueRate": "9.09%"
    }
  ],
  "summary": {
    "projectCount": 22,
    "planBudgetTotal": 10000000,
    "executionBudgetTotal": 9500000,
    "paidAmountTotal": 4200000,
    "budgetExecutionRate": "44.21%",
    "argumentRate": "77.27%",
    "signingRate": "54.55%",
    "completionRate": "9.09%",
    "paymentRate": "22.73%"
  },
  "charts": {
    "amountChart": [],
    "auditStatusChart": [],
    "stageChart": [],
    "progressRateChart": [],
    "yearTrendChart": []
  }
}
```

## 6. 实现建议

1. 新增专用参数类，例如 `ProjectPanoramaStatisticsQueryParams`，不要直接复用 `ProjectQueryParams.kjnd`，避免年度口径混乱。
2. 新增专用 VO，例如 `ProjectPanoramaStatisticsVO`，字段按本文“响应字段建议”定义。
3. 新增 Mapper 聚合 SQL，按 `ZXDM/ZXMC + KJND` 分组；预算、合同、付款金额先按 `XMBH` 聚合，再关联主表，避免一对多关联导致金额重复。
4. 新接口默认只按当前登录机构统计，权限口径应与项目申报查询保持一致；如果要沿用年度专项配置的数据授权，需要补充 `GPM_USERDATA` 过滤规则。
5. 金额字段建议统一返回原始金额，前端负责展示“元/万元”；如后端转换单位，需要增加 `amountUnit` 参数并在响应中返回单位。

## 7. 待业务确认事项

- “年度”最终采用 `KJND` 会计年度，还是 `SBND` 申报年度；本文建议默认 `KJND`。
- 论证率采用 `LCZT >= 3` 还是采用 `SFJSLZ` / `SFKXXLZ` 论证通过字段，需结合业务含义确认。
- 合同状态当前进度 SQL 使用 `CONTRACT_PROJECT_ML.SHZT = 2` 作为已审核合同，是否等同业务上的“已签合同”需确认。
- 完工率是否以 `LCZT >= 6` 验收阶段作为完工判断，还是需要关联验收单终审结果。
- 付款率是按“已付款项目数 / 项目总数”统计，还是按“已付款金额 / 合同金额”统计；本文将前者定义为 `paymentRate`，后者定义为 `paymentContractRate`。
- 逾期项目是否以项目结束时间 `PROJECT_END_TIME` 且未验收作为判断条件。
- 全景统计是否需要部门负责人仅看本部门数据；当前项目列表对部门负责人有特殊过滤逻辑，新接口需确认是否继承。
