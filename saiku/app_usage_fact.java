// ORM class for table 'app_usage_fact'
// WARNING: This class is AUTO-GENERATED. Modify at your own risk.
//
// Debug information:
// Generated date: Mon Jun 26 00:10:32 GMT 2017
// For connector: org.apache.sqoop.manager.GenericJdbcManager
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.Writable;
import org.apache.hadoop.mapred.lib.db.DBWritable;
import com.cloudera.sqoop.lib.JdbcWritableBridge;
import com.cloudera.sqoop.lib.DelimiterSet;
import com.cloudera.sqoop.lib.FieldFormatter;
import com.cloudera.sqoop.lib.RecordParser;
import com.cloudera.sqoop.lib.BooleanParser;
import com.cloudera.sqoop.lib.BlobRef;
import com.cloudera.sqoop.lib.ClobRef;
import com.cloudera.sqoop.lib.LargeObjectLoader;
import com.cloudera.sqoop.lib.SqoopRecord;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class app_usage_fact extends SqoopRecord  implements DBWritable, Writable {
  private final int PROTOCOL_VERSION = 3;
  public int getClassFormatVersion() { return PROTOCOL_VERSION; }
  protected ResultSet __cur_result_set;
  private Long id;
  public Long get_id() {
    return id;
  }
  public void set_id(Long id) {
    this.id = id;
  }
  public app_usage_fact with_id(Long id) {
    this.id = id;
    return this;
  }
  private Long categoryId;
  public Long get_categoryId() {
    return categoryId;
  }
  public void set_categoryId(Long categoryId) {
    this.categoryId = categoryId;
  }
  public app_usage_fact with_categoryId(Long categoryId) {
    this.categoryId = categoryId;
    return this;
  }
  private Long locationId;
  public Long get_locationId() {
    return locationId;
  }
  public void set_locationId(Long locationId) {
    this.locationId = locationId;
  }
  public app_usage_fact with_locationId(Long locationId) {
    this.locationId = locationId;
    return this;
  }
  private Long deviceId;
  public Long get_deviceId() {
    return deviceId;
  }
  public void set_deviceId(Long deviceId) {
    this.deviceId = deviceId;
  }
  public app_usage_fact with_deviceId(Long deviceId) {
    this.deviceId = deviceId;
    return this;
  }
  private Long dateId;
  public Long get_dateId() {
    return dateId;
  }
  public void set_dateId(Long dateId) {
    this.dateId = dateId;
  }
  public app_usage_fact with_dateId(Long dateId) {
    this.dateId = dateId;
    return this;
  }
  private Long timeId;
  public Long get_timeId() {
    return timeId;
  }
  public void set_timeId(Long timeId) {
    this.timeId = timeId;
  }
  public app_usage_fact with_timeId(Long timeId) {
    this.timeId = timeId;
    return this;
  }
  private Long userId;
  public Long get_userId() {
    return userId;
  }
  public void set_userId(Long userId) {
    this.userId = userId;
  }
  public app_usage_fact with_userId(Long userId) {
    this.userId = userId;
    return this;
  }
  private Long connectionId;
  public Long get_connectionId() {
    return connectionId;
  }
  public void set_connectionId(Long connectionId) {
    this.connectionId = connectionId;
  }
  public app_usage_fact with_connectionId(Long connectionId) {
    this.connectionId = connectionId;
    return this;
  }
  private Long agegroupId;
  public Long get_agegroupId() {
    return agegroupId;
  }
  public void set_agegroupId(Long agegroupId) {
    this.agegroupId = agegroupId;
  }
  public app_usage_fact with_agegroupId(Long agegroupId) {
    this.agegroupId = agegroupId;
    return this;
  }
  private Long panelId;
  public Long get_panelId() {
    return panelId;
  }
  public void set_panelId(Long panelId) {
    this.panelId = panelId;
  }
  public app_usage_fact with_panelId(Long panelId) {
    this.panelId = panelId;
    return this;
  }
  private Long age;
  public Long get_age() {
    return age;
  }
  public void set_age(Long age) {
    this.age = age;
  }
  public app_usage_fact with_age(Long age) {
    this.age = age;
    return this;
  }
  private Long networkTypeId;
  public Long get_networkTypeId() {
    return networkTypeId;
  }
  public void set_networkTypeId(Long networkTypeId) {
    this.networkTypeId = networkTypeId;
  }
  public app_usage_fact with_networkTypeId(Long networkTypeId) {
    this.networkTypeId = networkTypeId;
    return this;
  }
  private Double userWeight;
  public Double get_userWeight() {
    return userWeight;
  }
  public void set_userWeight(Double userWeight) {
    this.userWeight = userWeight;
  }
  public app_usage_fact with_userWeight(Double userWeight) {
    this.userWeight = userWeight;
    return this;
  }
  private Double usageDPD;
  public Double get_usageDPD() {
    return usageDPD;
  }
  public void set_usageDPD(Double usageDPD) {
    this.usageDPD = usageDPD;
  }
  public app_usage_fact with_usageDPD(Double usageDPD) {
    this.usageDPD = usageDPD;
    return this;
  }
  private Double usageSPD;
  public Double get_usageSPD() {
    return usageSPD;
  }
  public void set_usageSPD(Double usageSPD) {
    this.usageSPD = usageSPD;
  }
  public app_usage_fact with_usageSPD(Double usageSPD) {
    this.usageSPD = usageSPD;
    return this;
  }
  private Long usageLevelId;
  public Long get_usageLevelId() {
    return usageLevelId;
  }
  public void set_usageLevelId(Long usageLevelId) {
    this.usageLevelId = usageLevelId;
  }
  public app_usage_fact with_usageLevelId(Long usageLevelId) {
    this.usageLevelId = usageLevelId;
    return this;
  }
  private String usageType;
  public String get_usageType() {
    return usageType;
  }
  public void set_usageType(String usageType) {
    this.usageType = usageType;
  }
  public app_usage_fact with_usageType(String usageType) {
    this.usageType = usageType;
    return this;
  }
  private String dateTimeStamp;
  public String get_dateTimeStamp() {
    return dateTimeStamp;
  }
  public void set_dateTimeStamp(String dateTimeStamp) {
    this.dateTimeStamp = dateTimeStamp;
  }
  public app_usage_fact with_dateTimeStamp(String dateTimeStamp) {
    this.dateTimeStamp = dateTimeStamp;
    return this;
  }
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof app_usage_fact)) {
      return false;
    }
    app_usage_fact that = (app_usage_fact) o;
    boolean equal = true;
    equal = equal && (this.id == null ? that.id == null : this.id.equals(that.id));
    equal = equal && (this.categoryId == null ? that.categoryId == null : this.categoryId.equals(that.categoryId));
    equal = equal && (this.locationId == null ? that.locationId == null : this.locationId.equals(that.locationId));
    equal = equal && (this.deviceId == null ? that.deviceId == null : this.deviceId.equals(that.deviceId));
    equal = equal && (this.dateId == null ? that.dateId == null : this.dateId.equals(that.dateId));
    equal = equal && (this.timeId == null ? that.timeId == null : this.timeId.equals(that.timeId));
    equal = equal && (this.userId == null ? that.userId == null : this.userId.equals(that.userId));
    equal = equal && (this.connectionId == null ? that.connectionId == null : this.connectionId.equals(that.connectionId));
    equal = equal && (this.agegroupId == null ? that.agegroupId == null : this.agegroupId.equals(that.agegroupId));
    equal = equal && (this.panelId == null ? that.panelId == null : this.panelId.equals(that.panelId));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.networkTypeId == null ? that.networkTypeId == null : this.networkTypeId.equals(that.networkTypeId));
    equal = equal && (this.userWeight == null ? that.userWeight == null : this.userWeight.equals(that.userWeight));
    equal = equal && (this.usageDPD == null ? that.usageDPD == null : this.usageDPD.equals(that.usageDPD));
    equal = equal && (this.usageSPD == null ? that.usageSPD == null : this.usageSPD.equals(that.usageSPD));
    equal = equal && (this.usageLevelId == null ? that.usageLevelId == null : this.usageLevelId.equals(that.usageLevelId));
    equal = equal && (this.usageType == null ? that.usageType == null : this.usageType.equals(that.usageType));
    equal = equal && (this.dateTimeStamp == null ? that.dateTimeStamp == null : this.dateTimeStamp.equals(that.dateTimeStamp));
    return equal;
  }
  public boolean equals0(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof app_usage_fact)) {
      return false;
    }
    app_usage_fact that = (app_usage_fact) o;
    boolean equal = true;
    equal = equal && (this.id == null ? that.id == null : this.id.equals(that.id));
    equal = equal && (this.categoryId == null ? that.categoryId == null : this.categoryId.equals(that.categoryId));
    equal = equal && (this.locationId == null ? that.locationId == null : this.locationId.equals(that.locationId));
    equal = equal && (this.deviceId == null ? that.deviceId == null : this.deviceId.equals(that.deviceId));
    equal = equal && (this.dateId == null ? that.dateId == null : this.dateId.equals(that.dateId));
    equal = equal && (this.timeId == null ? that.timeId == null : this.timeId.equals(that.timeId));
    equal = equal && (this.userId == null ? that.userId == null : this.userId.equals(that.userId));
    equal = equal && (this.connectionId == null ? that.connectionId == null : this.connectionId.equals(that.connectionId));
    equal = equal && (this.agegroupId == null ? that.agegroupId == null : this.agegroupId.equals(that.agegroupId));
    equal = equal && (this.panelId == null ? that.panelId == null : this.panelId.equals(that.panelId));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.networkTypeId == null ? that.networkTypeId == null : this.networkTypeId.equals(that.networkTypeId));
    equal = equal && (this.userWeight == null ? that.userWeight == null : this.userWeight.equals(that.userWeight));
    equal = equal && (this.usageDPD == null ? that.usageDPD == null : this.usageDPD.equals(that.usageDPD));
    equal = equal && (this.usageSPD == null ? that.usageSPD == null : this.usageSPD.equals(that.usageSPD));
    equal = equal && (this.usageLevelId == null ? that.usageLevelId == null : this.usageLevelId.equals(that.usageLevelId));
    equal = equal && (this.usageType == null ? that.usageType == null : this.usageType.equals(that.usageType));
    equal = equal && (this.dateTimeStamp == null ? that.dateTimeStamp == null : this.dateTimeStamp.equals(that.dateTimeStamp));
    return equal;
  }
  public void readFields(ResultSet __dbResults) throws SQLException {
    this.__cur_result_set = __dbResults;
    this.id = JdbcWritableBridge.readLong(1, __dbResults);
    this.categoryId = JdbcWritableBridge.readLong(2, __dbResults);
    this.locationId = JdbcWritableBridge.readLong(3, __dbResults);
    this.deviceId = JdbcWritableBridge.readLong(4, __dbResults);
    this.dateId = JdbcWritableBridge.readLong(5, __dbResults);
    this.timeId = JdbcWritableBridge.readLong(6, __dbResults);
    this.userId = JdbcWritableBridge.readLong(7, __dbResults);
    this.connectionId = JdbcWritableBridge.readLong(8, __dbResults);
    this.agegroupId = JdbcWritableBridge.readLong(9, __dbResults);
    this.panelId = JdbcWritableBridge.readLong(10, __dbResults);
    this.age = JdbcWritableBridge.readLong(11, __dbResults);
    this.networkTypeId = JdbcWritableBridge.readLong(12, __dbResults);
    this.userWeight = JdbcWritableBridge.readDouble(13, __dbResults);
    this.usageDPD = JdbcWritableBridge.readDouble(14, __dbResults);
    this.usageSPD = JdbcWritableBridge.readDouble(15, __dbResults);
    this.usageLevelId = JdbcWritableBridge.readLong(16, __dbResults);
    this.usageType = JdbcWritableBridge.readString(17, __dbResults);
    this.dateTimeStamp = JdbcWritableBridge.readString(18, __dbResults);
  }
  public void readFields0(ResultSet __dbResults) throws SQLException {
    this.id = JdbcWritableBridge.readLong(1, __dbResults);
    this.categoryId = JdbcWritableBridge.readLong(2, __dbResults);
    this.locationId = JdbcWritableBridge.readLong(3, __dbResults);
    this.deviceId = JdbcWritableBridge.readLong(4, __dbResults);
    this.dateId = JdbcWritableBridge.readLong(5, __dbResults);
    this.timeId = JdbcWritableBridge.readLong(6, __dbResults);
    this.userId = JdbcWritableBridge.readLong(7, __dbResults);
    this.connectionId = JdbcWritableBridge.readLong(8, __dbResults);
    this.agegroupId = JdbcWritableBridge.readLong(9, __dbResults);
    this.panelId = JdbcWritableBridge.readLong(10, __dbResults);
    this.age = JdbcWritableBridge.readLong(11, __dbResults);
    this.networkTypeId = JdbcWritableBridge.readLong(12, __dbResults);
    this.userWeight = JdbcWritableBridge.readDouble(13, __dbResults);
    this.usageDPD = JdbcWritableBridge.readDouble(14, __dbResults);
    this.usageSPD = JdbcWritableBridge.readDouble(15, __dbResults);
    this.usageLevelId = JdbcWritableBridge.readLong(16, __dbResults);
    this.usageType = JdbcWritableBridge.readString(17, __dbResults);
    this.dateTimeStamp = JdbcWritableBridge.readString(18, __dbResults);
  }
  public void loadLargeObjects(LargeObjectLoader __loader)
      throws SQLException, IOException, InterruptedException {
  }
  public void loadLargeObjects0(LargeObjectLoader __loader)
      throws SQLException, IOException, InterruptedException {
  }
  public void write(PreparedStatement __dbStmt) throws SQLException {
    write(__dbStmt, 0);
  }

  public int write(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeLong(id, 1 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(categoryId, 2 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(locationId, 3 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(deviceId, 4 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(dateId, 5 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(timeId, 6 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(userId, 7 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(connectionId, 8 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(agegroupId, 9 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(panelId, 10 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(age, 11 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(networkTypeId, 12 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeDouble(userWeight, 13 + __off, 8, __dbStmt);
    JdbcWritableBridge.writeDouble(usageDPD, 14 + __off, 8, __dbStmt);
    JdbcWritableBridge.writeDouble(usageSPD, 15 + __off, 8, __dbStmt);
    JdbcWritableBridge.writeLong(usageLevelId, 16 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeString(usageType, 17 + __off, -1, __dbStmt);
    JdbcWritableBridge.writeString(dateTimeStamp, 18 + __off, -1, __dbStmt);
    return 18;
  }
  public void write0(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeLong(id, 1 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(categoryId, 2 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(locationId, 3 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(deviceId, 4 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(dateId, 5 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(timeId, 6 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(userId, 7 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(connectionId, 8 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(agegroupId, 9 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(panelId, 10 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(age, 11 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeLong(networkTypeId, 12 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeDouble(userWeight, 13 + __off, 8, __dbStmt);
    JdbcWritableBridge.writeDouble(usageDPD, 14 + __off, 8, __dbStmt);
    JdbcWritableBridge.writeDouble(usageSPD, 15 + __off, 8, __dbStmt);
    JdbcWritableBridge.writeLong(usageLevelId, 16 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeString(usageType, 17 + __off, -1, __dbStmt);
    JdbcWritableBridge.writeString(dateTimeStamp, 18 + __off, -1, __dbStmt);
  }
  public void readFields(DataInput __dataIn) throws IOException {
this.readFields0(__dataIn);  }
  public void readFields0(DataInput __dataIn) throws IOException {
    if (__dataIn.readBoolean()) { 
        this.id = null;
    } else {
    this.id = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.categoryId = null;
    } else {
    this.categoryId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.locationId = null;
    } else {
    this.locationId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.deviceId = null;
    } else {
    this.deviceId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.dateId = null;
    } else {
    this.dateId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.timeId = null;
    } else {
    this.timeId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.userId = null;
    } else {
    this.userId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.connectionId = null;
    } else {
    this.connectionId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.agegroupId = null;
    } else {
    this.agegroupId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.panelId = null;
    } else {
    this.panelId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.age = null;
    } else {
    this.age = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.networkTypeId = null;
    } else {
    this.networkTypeId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.userWeight = null;
    } else {
    this.userWeight = Double.valueOf(__dataIn.readDouble());
    }
    if (__dataIn.readBoolean()) { 
        this.usageDPD = null;
    } else {
    this.usageDPD = Double.valueOf(__dataIn.readDouble());
    }
    if (__dataIn.readBoolean()) { 
        this.usageSPD = null;
    } else {
    this.usageSPD = Double.valueOf(__dataIn.readDouble());
    }
    if (__dataIn.readBoolean()) { 
        this.usageLevelId = null;
    } else {
    this.usageLevelId = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.usageType = null;
    } else {
    this.usageType = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.dateTimeStamp = null;
    } else {
    this.dateTimeStamp = Text.readString(__dataIn);
    }
  }
  public void write(DataOutput __dataOut) throws IOException {
    if (null == this.id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.id);
    }
    if (null == this.categoryId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.categoryId);
    }
    if (null == this.locationId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.locationId);
    }
    if (null == this.deviceId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.deviceId);
    }
    if (null == this.dateId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.dateId);
    }
    if (null == this.timeId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.timeId);
    }
    if (null == this.userId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.userId);
    }
    if (null == this.connectionId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.connectionId);
    }
    if (null == this.agegroupId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.agegroupId);
    }
    if (null == this.panelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.panelId);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.age);
    }
    if (null == this.networkTypeId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.networkTypeId);
    }
    if (null == this.userWeight) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeDouble(this.userWeight);
    }
    if (null == this.usageDPD) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeDouble(this.usageDPD);
    }
    if (null == this.usageSPD) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeDouble(this.usageSPD);
    }
    if (null == this.usageLevelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.usageLevelId);
    }
    if (null == this.usageType) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, usageType);
    }
    if (null == this.dateTimeStamp) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, dateTimeStamp);
    }
  }
  public void write0(DataOutput __dataOut) throws IOException {
    if (null == this.id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.id);
    }
    if (null == this.categoryId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.categoryId);
    }
    if (null == this.locationId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.locationId);
    }
    if (null == this.deviceId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.deviceId);
    }
    if (null == this.dateId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.dateId);
    }
    if (null == this.timeId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.timeId);
    }
    if (null == this.userId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.userId);
    }
    if (null == this.connectionId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.connectionId);
    }
    if (null == this.agegroupId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.agegroupId);
    }
    if (null == this.panelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.panelId);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.age);
    }
    if (null == this.networkTypeId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.networkTypeId);
    }
    if (null == this.userWeight) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeDouble(this.userWeight);
    }
    if (null == this.usageDPD) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeDouble(this.usageDPD);
    }
    if (null == this.usageSPD) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeDouble(this.usageSPD);
    }
    if (null == this.usageLevelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.usageLevelId);
    }
    if (null == this.usageType) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, usageType);
    }
    if (null == this.dateTimeStamp) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, dateTimeStamp);
    }
  }
  private static final DelimiterSet __outputDelimiters = new DelimiterSet((char) 44, (char) 10, (char) 0, (char) 0, false);
  public String toString() {
    return toString(__outputDelimiters, true);
  }
  public String toString(DelimiterSet delimiters) {
    return toString(delimiters, true);
  }
  public String toString(boolean useRecordDelim) {
    return toString(__outputDelimiters, useRecordDelim);
  }
  public String toString(DelimiterSet delimiters, boolean useRecordDelim) {
    StringBuilder __sb = new StringBuilder();
    char fieldDelim = delimiters.getFieldsTerminatedBy();
    __sb.append(FieldFormatter.escapeAndEnclose(id==null?"null":"" + id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(categoryId==null?"null":"" + categoryId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(locationId==null?"null":"" + locationId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(deviceId==null?"null":"" + deviceId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dateId==null?"null":"" + dateId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(timeId==null?"null":"" + timeId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(userId==null?"null":"" + userId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(connectionId==null?"null":"" + connectionId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(agegroupId==null?"null":"" + agegroupId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(panelId==null?"null":"" + panelId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(age==null?"null":"" + age, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(networkTypeId==null?"null":"" + networkTypeId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(userWeight==null?"null":"" + userWeight, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageDPD==null?"null":"" + usageDPD, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageSPD==null?"null":"" + usageSPD, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageLevelId==null?"null":"" + usageLevelId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageType==null?"null":usageType, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dateTimeStamp==null?"null":dateTimeStamp, delimiters));
    if (useRecordDelim) {
      __sb.append(delimiters.getLinesTerminatedBy());
    }
    return __sb.toString();
  }
  public void toString0(DelimiterSet delimiters, StringBuilder __sb, char fieldDelim) {
    __sb.append(FieldFormatter.escapeAndEnclose(id==null?"null":"" + id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(categoryId==null?"null":"" + categoryId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(locationId==null?"null":"" + locationId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(deviceId==null?"null":"" + deviceId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dateId==null?"null":"" + dateId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(timeId==null?"null":"" + timeId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(userId==null?"null":"" + userId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(connectionId==null?"null":"" + connectionId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(agegroupId==null?"null":"" + agegroupId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(panelId==null?"null":"" + panelId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(age==null?"null":"" + age, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(networkTypeId==null?"null":"" + networkTypeId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(userWeight==null?"null":"" + userWeight, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageDPD==null?"null":"" + usageDPD, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageSPD==null?"null":"" + usageSPD, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageLevelId==null?"null":"" + usageLevelId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageType==null?"null":usageType, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dateTimeStamp==null?"null":dateTimeStamp, delimiters));
  }
  private static final DelimiterSet __inputDelimiters = new DelimiterSet((char) 44, (char) 10, (char) 0, (char) 0, false);
  private RecordParser __parser;
  public void parse(Text __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(CharSequence __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(byte [] __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(char [] __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(ByteBuffer __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(CharBuffer __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  private void __loadFromFields(List<String> fields) {
    Iterator<String> __it = fields.listIterator();
    String __cur_str = null;
    try {
    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.id = null; } else {
      this.id = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.categoryId = null; } else {
      this.categoryId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.locationId = null; } else {
      this.locationId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.deviceId = null; } else {
      this.deviceId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.dateId = null; } else {
      this.dateId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.timeId = null; } else {
      this.timeId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userId = null; } else {
      this.userId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.connectionId = null; } else {
      this.connectionId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.agegroupId = null; } else {
      this.agegroupId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.panelId = null; } else {
      this.panelId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.networkTypeId = null; } else {
      this.networkTypeId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userWeight = null; } else {
      this.userWeight = Double.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageDPD = null; } else {
      this.usageDPD = Double.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageSPD = null; } else {
      this.usageSPD = Double.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageLevelId = null; } else {
      this.usageLevelId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.usageType = null; } else {
      this.usageType = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.dateTimeStamp = null; } else {
      this.dateTimeStamp = __cur_str;
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  private void __loadFromFields0(Iterator<String> __it) {
    String __cur_str = null;
    try {
    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.id = null; } else {
      this.id = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.categoryId = null; } else {
      this.categoryId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.locationId = null; } else {
      this.locationId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.deviceId = null; } else {
      this.deviceId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.dateId = null; } else {
      this.dateId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.timeId = null; } else {
      this.timeId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userId = null; } else {
      this.userId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.connectionId = null; } else {
      this.connectionId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.agegroupId = null; } else {
      this.agegroupId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.panelId = null; } else {
      this.panelId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.networkTypeId = null; } else {
      this.networkTypeId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userWeight = null; } else {
      this.userWeight = Double.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageDPD = null; } else {
      this.usageDPD = Double.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageSPD = null; } else {
      this.usageSPD = Double.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageLevelId = null; } else {
      this.usageLevelId = Long.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.usageType = null; } else {
      this.usageType = __cur_str;
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null")) { this.dateTimeStamp = null; } else {
      this.dateTimeStamp = __cur_str;
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  public Object clone() throws CloneNotSupportedException {
    app_usage_fact o = (app_usage_fact) super.clone();
    return o;
  }

  public void clone0(app_usage_fact o) throws CloneNotSupportedException {
  }

  public Map<String, Object> getFieldMap() {
    Map<String, Object> __sqoop$field_map = new TreeMap<String, Object>();
    __sqoop$field_map.put("id", this.id);
    __sqoop$field_map.put("categoryId", this.categoryId);
    __sqoop$field_map.put("locationId", this.locationId);
    __sqoop$field_map.put("deviceId", this.deviceId);
    __sqoop$field_map.put("dateId", this.dateId);
    __sqoop$field_map.put("timeId", this.timeId);
    __sqoop$field_map.put("userId", this.userId);
    __sqoop$field_map.put("connectionId", this.connectionId);
    __sqoop$field_map.put("agegroupId", this.agegroupId);
    __sqoop$field_map.put("panelId", this.panelId);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("networkTypeId", this.networkTypeId);
    __sqoop$field_map.put("userWeight", this.userWeight);
    __sqoop$field_map.put("usageDPD", this.usageDPD);
    __sqoop$field_map.put("usageSPD", this.usageSPD);
    __sqoop$field_map.put("usageLevelId", this.usageLevelId);
    __sqoop$field_map.put("usageType", this.usageType);
    __sqoop$field_map.put("dateTimeStamp", this.dateTimeStamp);
    return __sqoop$field_map;
  }

  public void getFieldMap0(Map<String, Object> __sqoop$field_map) {
    __sqoop$field_map.put("id", this.id);
    __sqoop$field_map.put("categoryId", this.categoryId);
    __sqoop$field_map.put("locationId", this.locationId);
    __sqoop$field_map.put("deviceId", this.deviceId);
    __sqoop$field_map.put("dateId", this.dateId);
    __sqoop$field_map.put("timeId", this.timeId);
    __sqoop$field_map.put("userId", this.userId);
    __sqoop$field_map.put("connectionId", this.connectionId);
    __sqoop$field_map.put("agegroupId", this.agegroupId);
    __sqoop$field_map.put("panelId", this.panelId);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("networkTypeId", this.networkTypeId);
    __sqoop$field_map.put("userWeight", this.userWeight);
    __sqoop$field_map.put("usageDPD", this.usageDPD);
    __sqoop$field_map.put("usageSPD", this.usageSPD);
    __sqoop$field_map.put("usageLevelId", this.usageLevelId);
    __sqoop$field_map.put("usageType", this.usageType);
    __sqoop$field_map.put("dateTimeStamp", this.dateTimeStamp);
  }

  public void setField(String __fieldName, Object __fieldVal) {
    if ("id".equals(__fieldName)) {
      this.id = (Long) __fieldVal;
    }
    else    if ("categoryId".equals(__fieldName)) {
      this.categoryId = (Long) __fieldVal;
    }
    else    if ("locationId".equals(__fieldName)) {
      this.locationId = (Long) __fieldVal;
    }
    else    if ("deviceId".equals(__fieldName)) {
      this.deviceId = (Long) __fieldVal;
    }
    else    if ("dateId".equals(__fieldName)) {
      this.dateId = (Long) __fieldVal;
    }
    else    if ("timeId".equals(__fieldName)) {
      this.timeId = (Long) __fieldVal;
    }
    else    if ("userId".equals(__fieldName)) {
      this.userId = (Long) __fieldVal;
    }
    else    if ("connectionId".equals(__fieldName)) {
      this.connectionId = (Long) __fieldVal;
    }
    else    if ("agegroupId".equals(__fieldName)) {
      this.agegroupId = (Long) __fieldVal;
    }
    else    if ("panelId".equals(__fieldName)) {
      this.panelId = (Long) __fieldVal;
    }
    else    if ("age".equals(__fieldName)) {
      this.age = (Long) __fieldVal;
    }
    else    if ("networkTypeId".equals(__fieldName)) {
      this.networkTypeId = (Long) __fieldVal;
    }
    else    if ("userWeight".equals(__fieldName)) {
      this.userWeight = (Double) __fieldVal;
    }
    else    if ("usageDPD".equals(__fieldName)) {
      this.usageDPD = (Double) __fieldVal;
    }
    else    if ("usageSPD".equals(__fieldName)) {
      this.usageSPD = (Double) __fieldVal;
    }
    else    if ("usageLevelId".equals(__fieldName)) {
      this.usageLevelId = (Long) __fieldVal;
    }
    else    if ("usageType".equals(__fieldName)) {
      this.usageType = (String) __fieldVal;
    }
    else    if ("dateTimeStamp".equals(__fieldName)) {
      this.dateTimeStamp = (String) __fieldVal;
    }
    else {
      throw new RuntimeException("No such field: " + __fieldName);
    }
  }
  public boolean setField0(String __fieldName, Object __fieldVal) {
    if ("id".equals(__fieldName)) {
      this.id = (Long) __fieldVal;
      return true;
    }
    else    if ("categoryId".equals(__fieldName)) {
      this.categoryId = (Long) __fieldVal;
      return true;
    }
    else    if ("locationId".equals(__fieldName)) {
      this.locationId = (Long) __fieldVal;
      return true;
    }
    else    if ("deviceId".equals(__fieldName)) {
      this.deviceId = (Long) __fieldVal;
      return true;
    }
    else    if ("dateId".equals(__fieldName)) {
      this.dateId = (Long) __fieldVal;
      return true;
    }
    else    if ("timeId".equals(__fieldName)) {
      this.timeId = (Long) __fieldVal;
      return true;
    }
    else    if ("userId".equals(__fieldName)) {
      this.userId = (Long) __fieldVal;
      return true;
    }
    else    if ("connectionId".equals(__fieldName)) {
      this.connectionId = (Long) __fieldVal;
      return true;
    }
    else    if ("agegroupId".equals(__fieldName)) {
      this.agegroupId = (Long) __fieldVal;
      return true;
    }
    else    if ("panelId".equals(__fieldName)) {
      this.panelId = (Long) __fieldVal;
      return true;
    }
    else    if ("age".equals(__fieldName)) {
      this.age = (Long) __fieldVal;
      return true;
    }
    else    if ("networkTypeId".equals(__fieldName)) {
      this.networkTypeId = (Long) __fieldVal;
      return true;
    }
    else    if ("userWeight".equals(__fieldName)) {
      this.userWeight = (Double) __fieldVal;
      return true;
    }
    else    if ("usageDPD".equals(__fieldName)) {
      this.usageDPD = (Double) __fieldVal;
      return true;
    }
    else    if ("usageSPD".equals(__fieldName)) {
      this.usageSPD = (Double) __fieldVal;
      return true;
    }
    else    if ("usageLevelId".equals(__fieldName)) {
      this.usageLevelId = (Long) __fieldVal;
      return true;
    }
    else    if ("usageType".equals(__fieldName)) {
      this.usageType = (String) __fieldVal;
      return true;
    }
    else    if ("dateTimeStamp".equals(__fieldName)) {
      this.dateTimeStamp = (String) __fieldVal;
      return true;
    }
    else {
      return false;    }
  }
}
