# demo-database-mongodb

## 使用function的小技巧

> 在function中需要使用循环，比如拼接字符串，然后使用拼接字符串作为一个变量使用，有时这个变量放入执行CRUD脚本中无法生效，
> 可以用脚本打印出来，在手动放入CRUD脚本中执行
>
> update，insert方法有返回值，可以使用printjson函数打印，如
>
> let result = db.getCollection('test').updateOne({},{$set:{name:'liu'}});
>
> printjson(result);

## function

* 拷贝

```
db.getCollection("pointValueDTO").find({}).forEach(function(obj){
    var colName = 'point_value_' + obj.ev_id;
    var count = db.getCollection(colName).count({'time':obj.time});
    if(count == 0){
        db.getCollection(colName).insert(obj);
    }
})
```

* 过滤和指定字段求和

```
db.point_value_1
.aggregate([
{$match:{'time':{'$gte':1569351860719,'$lt':1569356860719}}},
{ $group: { _id : null, total: { $sum : '$value' } } }
])
```

* 查询指定字段重复的数据

```
db.getCollection('point_value_1').aggregate([{ $group: { _id : '$time', count: { $sum : 1 } } },{ $match: { count: { $gt : 1} } }])
```

* 更改数据类型:https://blog.csdn.net/hhtnan/article/details/78902774

```
db.getCollection('point_value_6527').find({'_id':ObjectId("5d1d9d7f67cb440db0019fbc")}).forEach(
    function(data){
        var newValue = parseFloat(data.value);
        db.getCollection('point_value_6527').updateOne(
            {_id:data['_id']},
            {'$set':{'value': newValue}}
        )
    }
)
```

```
//查询所有的集合，过滤符合条件的集合，更改数据类型
//原生api查询并转换成对象，会严格匹配类型转换，BigDecimal对应mongo的Decimal128
db.getCollectionNames().forEach(
    function(colName){
        if(colName.startsWith('point_value_')){
            print(colName);
            db.getCollection(colName).find().forEach(
                function(pointData){
                    //转Double用parseFloat，转BigDecimal用NumberDecimal
                    var newValue = NumberDecimal(pointData.value);
                    var newOriginalValue = NumberDecimal(pointData.original_value);
                    db.getCollection(colName).updateOne(
                        {_id:pointData['_id']},
                        {'$set':{'value': newValue,'original_value': newOriginalValue}}
                    )
                }
            )
        }
    }
)
```

```
//使用mongo自带的$addFields、$toDouble、$convert来转换
//https://stackoverflow.com/questions/56880268/how-to-convert-numberdecimal-to-double-in-mongodb-shell
示例
db.getCollectionNames().forEach(
    function(colName){
        //温度监测点ID
        let templature = [1,3,9,11,15,16,17,18,19,20,21,23,29,31,33,35,37,39,41,43,45,47,49,51,53,55,57,59,61,63,65,67,69,71,73,75,77,79,81,86,87,88,90,93,94,97,99,101,103,109,110,113,114,117,118,121,122,125,126,129,130,133,134,137,138,141,142,145,146,149,150,153,154,157,158,161,162,165,166,169,170,173,174,177,178,181,182,185,186,189,190,193,194,197,198,201,202,205,206,209,210,216,218,220,221,222,223,226,227,230,232,235,236,245,246,247,249,251,253,254,257,259,261,262,265,266,269,270,273,274,277,278,281,282,285,286,287,288,289,290,293,294];
        //振动监测点ID
        let vibration = [2,4,10,12,13,14,22,24,25,26,27,28,30,32,34,36,38,40,42,44,46,48,50,52,54,56,58,60,62,64,66,68,70,72,74,76,78,80,82,83,84,89,91,92,98,100,102,104,111,112,115,116,119,120,123,124,127,128,131,132,135,136,139,140,143,144,147,148,151,152,155,156,159,160,163,164,167,168,171,172,175,176,179,180,183,184,187,188,191,192,195,196,199,200,203,204,207,208,211,212,213,215,217,219,224,225,228,229,233,234,237,238,239,240,241,242,243,244,248,250,252,255,256,258,260,263,264,267,268,271,272,275,276,279,280,283,284,291,292,295,296];
        if(colName.startsWith('point_value')){
            print(colName);
            let maxValue;
            let pointId = parseInt(colName.replace('point_value_',''));
            let include = templature.includes(pointId);
            if(include){
                maxValue = 200;
            }
            let include2 = vibration.includes(pointId);
            if(include2){
                maxValue = 20;
            }
            if(!include && !include2){
                return;
            }
            let agg = db.getCollection(colName).aggregate([
                {$match: {'time':{$gte:1576573500000, $lte:1576573800000}}},
                {$group:{_id:null, avg:{$avg:'$value'}}},
                {$addFields:{avg:{$toDouble:'$avg'}}}
                ]);
            let avg = 0;
            if(agg.hasNext()){
                avg = agg.next().avg;
            }
            print(avg);
            db.getCollection(colName).find({'time':{$gte:1576574400000,$lte:1576577400000},'value':{$eq:maxValue}}).forEach(
                function(data){
                    let result = Math.random() + parseFloat(avg);
                    print(result);
                    db.getCollection(colName).updateOne(
                        {_id:data['_id']},
                        {'$set':{'value': NumberDecimal(result)}}
                    )
                }
            )
        }
    }
)
```

* 更改字段名，并迁移数据--不需要这么麻烦，直接使用aggregation或update with aggregation

```
db.getCollectionNames().forEach(
    function(colName){
        var pointId = parseInt(colName.replace('point_value_',''));
        if(pointId >= 356){
            print(colName);
            db.getCollection(colName).find({'dcs_value_type':{$exists:true}}).forEach(
                function(pointData){
                    if(!pointData.dcs_value){
                        pointData.dcs_value = false;
                    }
                    if(!pointData.dcs_value_str){
                        pointData.dcs_value_str = '';
                    }
                    db.getCollection(colName).updateOne(
                        {_id:pointData['_id']},
                        {'$set':{'dataType': pointData.dcs_value_type,'switcher': pointData.dcs_value,'stringValue':pointData.dcs_value_str},
                         '$unset':{'dcs_value_type':'','dcs_value':'','dcs_value_str':''}
                        }
                    )
                }
            )
        }
    }
)
```

* 更加复杂的查询范例

```
db.getCollectionNames().forEach(
    function(colName){
        if(colName.startsWith('trend_data_')){
            print(colName);
            var interval = 0;
            if(colName.indexOf('five_min') != -1){
                interval = 300000;
            }
            if(colName.indexOf('fifteen_min') != -1){
                interval = 900000;
            }
            if(colName.indexOf('thrity_min') != -1){
                interval = 1800000;
            }
            if(colName.indexOf('one_hour') != -1){
                interval = 3600000;
            }
            if(colName.indexOf('two_hour') != -1){
                interval = 7200000;
            }
            if(colName.indexOf('three_hour') != -1){
                interval = 10800000;
            }
            if(colName.indexOf('six_hour') != -1){
                interval = 21600000;
            }
            if(colName.indexOf('twelve_hour') != -1){
                interval = 43200000;
            }
            if(colName.indexOf('one_day') != -1){
                interval = 86400000;
            }
            if(colName.indexOf('three_day') != -1){
                interval = 259200000;
            }
            if(colName.indexOf('seven_day') != -1){
                interval = 604800000;
            }
            if(colName.indexOf('fourteen_day') != -1){
                interval = 1209600000;
            }
            if(colName.indexOf('one_month') != -1){
                interval = 2592000000;
            }
            db.getCollection(colName).find({value:0}).forEach(
                function(pointData){
                    var originalDataColName = 'point_value_' + pointData.ev_id;
                    var startTime = pointData.time - interval;
                    var agg = db.getCollection(originalDataColName).aggregate([
                        {$match:{'time':{$gte:startTime, $lt:pointData.time}}},
                        {$group:{_id:null, avg:{$avg:'$value'}}}
                    ]);
                    if(agg.hasNext()){
                        db.getCollection(colName).updateOne(
                            {_id:pointData['_id']},
                            {'$set':{'value': agg.next().avg}}
                        )
                    }
               
                }
            )
        }
    }
)
```

* 查询值为NaN的列

```
db.getCollection(colName).find({'value':NaN})
```

* 存储过程，即函数function，使用这种方法执行function需要执行账户有权限

```
db.system.js.save({
    _id:'change_value_type',
    value:function() {
        var collectionNames = db.getCollectionNames();
        for(collectionName in collectionNames){
            if(!collectionName.startsWith('point_value_')){
                continue;
            }
            db.getCollection(collectionName).find().forEach(
                function(data){
                    var newValue = parseFloat(data.value);
                    db.getCollection(colName).updateOne(
                        {_id:data['_id']},
                        {'$set':{'value': newValue}}
                    )
                }
            )
        }
}
})
db.eval('change_value_type()')
```

* mongo可以这样用js

  - 用法1：

  ```
  Order.updateMany({
              created: {$gte: new Date(new Date().getTime() - 1 * 60 * 60 * 1000)},
              $or: [{practiceUnit: {$exists: false}}, {practiceUnit: ''}],
              status: 'waiting'
          },{$set: {practiceUnit: 'internal'}})
          .then(orders => {
              console.info(orders);
          })
          .catch(err => next(err));
  ```

  - 用法2：

```
db.getCollectionNames().forEach(
     function(colName){
         if(colName.startsWith('trend_data_')){
             print(colName);
             db.getCollection(colName).remove({'time':{'$gt':1581564636802}});
         }
     }
 )
```

* 修改数据类型

```
db.blockCode.find().forEach(function(x){db.blockCode.updateOne({'_id':ObjectId(x['_id'])},{$set:{level:NumberInt(x.level),nature:NumberInt(x.nature)}});})
```


> 下面这个示例更加简单，性能更好


```mongodb-json

 db.agricultureLeadingCompany.updateMany(
 {},
 [
	{$set:{authenticationYear:{$toInt:'$authenticationYear'}}}
 ]
 )
```

* 增加字段：计算公式

```
db.temperatures.updateMany({},[{$set:{"amount":{$add:['$amount', 1]}}}])
```

* 根据数据类型查询数据，取值看$type函数

```
db.censusDataCompanyLegalEntity_2023.find({agentType:{$type:'string'}})
```

* mongodb的aggregate中获取array里面的object的指定字段的值

```
数据结构如图
document{
_id:1,
a:2,
my_arr:[{inner_a:3,inner_b:4}]
}
在project里要获取inner_a的值，方法如下：
{
show_a: {$arrayElemAt: ["$my_arr.inner_a",0]}
}
```

* 将字段A的数据迁移到字段B，并删除字段A

  - 使用update with aggregation实现，和普通update相比，第二个参数是中括号

  ```mongodb-json
  db.getCollection('test').updateMany(
  {},
  [
    {$set: {a: '$b'}},
    {unset: ['b','c']}
  ])
  ```
  - 直接使用aggregation实现
