// ORM class for table 'data_panel_user_fact'
// WARNING: This class is AUTO-GENERATED. Modify at your own risk.
//
// Debug information:
// Generated date: Mon Jul 31 17:22:41 GMT 2017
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

public class codegen_data_panel_user_fact extends SqoopRecord  implements DBWritable, Writable {
  private final int PROTOCOL_VERSION = 3;
  public int getClassFormatVersion() { return PROTOCOL_VERSION; }
  protected ResultSet __cur_result_set;
  private Integer id;
  public Integer get_id() {
    return id;
  }
  public void set_id(Integer id) {
    this.id = id;
  }
  public codegen_data_panel_user_fact with_id(Integer id) {
    this.id = id;
    return this;
  }
  private Integer locationId;
  public Integer get_locationId() {
    return locationId;
  }
  public void set_locationId(Integer locationId) {
    this.locationId = locationId;
  }
  public codegen_data_panel_user_fact with_locationId(Integer locationId) {
    this.locationId = locationId;
    return this;
  }
  private Integer deviceId;
  public Integer get_deviceId() {
    return deviceId;
  }
  public void set_deviceId(Integer deviceId) {
    this.deviceId = deviceId;
  }
  public codegen_data_panel_user_fact with_deviceId(Integer deviceId) {
    this.deviceId = deviceId;
    return this;
  }
  private Integer userId;
  public Integer get_userId() {
    return userId;
  }
  public void set_userId(Integer userId) {
    this.userId = userId;
  }
  public codegen_data_panel_user_fact with_userId(Integer userId) {
    this.userId = userId;
    return this;
  }
  private Integer connectionId;
  public Integer get_connectionId() {
    return connectionId;
  }
  public void set_connectionId(Integer connectionId) {
    this.connectionId = connectionId;
  }
  public codegen_data_panel_user_fact with_connectionId(Integer connectionId) {
    this.connectionId = connectionId;
    return this;
  }
  private Integer agegroupId;
  public Integer get_agegroupId() {
    return agegroupId;
  }
  public void set_agegroupId(Integer agegroupId) {
    this.agegroupId = agegroupId;
  }
  public codegen_data_panel_user_fact with_agegroupId(Integer agegroupId) {
    this.agegroupId = agegroupId;
    return this;
  }
  private Integer panelId;
  public Integer get_panelId() {
    return panelId;
  }
  public void set_panelId(Integer panelId) {
    this.panelId = panelId;
  }
  public codegen_data_panel_user_fact with_panelId(Integer panelId) {
    this.panelId = panelId;
    return this;
  }
  private Integer age;
  public Integer get_age() {
    return age;
  }
  public void set_age(Integer age) {
    this.age = age;
  }
  public codegen_data_panel_user_fact with_age(Integer age) {
    this.age = age;
    return this;
  }
  private Integer networkTypeId;
  public Integer get_networkTypeId() {
    return networkTypeId;
  }
  public void set_networkTypeId(Integer networkTypeId) {
    this.networkTypeId = networkTypeId;
  }
  public codegen_data_panel_user_fact with_networkTypeId(Integer networkTypeId) {
    this.networkTypeId = networkTypeId;
    return this;
  }
  private java.math.BigDecimal userWeight;
  public java.math.BigDecimal get_userWeight() {
    return userWeight;
  }
  public void set_userWeight(java.math.BigDecimal userWeight) {
    this.userWeight = userWeight;
  }
  public codegen_data_panel_user_fact with_userWeight(java.math.BigDecimal userWeight) {
    this.userWeight = userWeight;
    return this;
  }
  private Integer usageLevelId;
  public Integer get_usageLevelId() {
    return usageLevelId;
  }
  public void set_usageLevelId(Integer usageLevelId) {
    this.usageLevelId = usageLevelId;
  }
  public codegen_data_panel_user_fact with_usageLevelId(Integer usageLevelId) {
    this.usageLevelId = usageLevelId;
    return this;
  }
  private Integer noOfDaysActive;
  public Integer get_noOfDaysActive() {
    return noOfDaysActive;
  }
  public void set_noOfDaysActive(Integer noOfDaysActive) {
    this.noOfDaysActive = noOfDaysActive;
  }
  public codegen_data_panel_user_fact with_noOfDaysActive(Integer noOfDaysActive) {
    this.noOfDaysActive = noOfDaysActive;
    return this;
  }
  private java.sql.Timestamp dateTimeStamp;
  public java.sql.Timestamp get_dateTimeStamp() {
    return dateTimeStamp;
  }
  public void set_dateTimeStamp(java.sql.Timestamp dateTimeStamp) {
    this.dateTimeStamp = dateTimeStamp;
  }
  public codegen_data_panel_user_fact with_dateTimeStamp(java.sql.Timestamp dateTimeStamp) {
    this.dateTimeStamp = dateTimeStamp;
    return this;
  }
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_data_panel_user_fact)) {
      return false;
    }
    codegen_data_panel_user_fact that = (codegen_data_panel_user_fact) o;
    boolean equal = true;
    equal = equal && (this.id == null ? that.id == null : this.id.equals(that.id));
    equal = equal && (this.locationId == null ? that.locationId == null : this.locationId.equals(that.locationId));
    equal = equal && (this.deviceId == null ? that.deviceId == null : this.deviceId.equals(that.deviceId));
    equal = equal && (this.userId == null ? that.userId == null : this.userId.equals(that.userId));
    equal = equal && (this.connectionId == null ? that.connectionId == null : this.connectionId.equals(that.connectionId));
    equal = equal && (this.agegroupId == null ? that.agegroupId == null : this.agegroupId.equals(that.agegroupId));
    equal = equal && (this.panelId == null ? that.panelId == null : this.panelId.equals(that.panelId));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.networkTypeId == null ? that.networkTypeId == null : this.networkTypeId.equals(that.networkTypeId));
    equal = equal && (this.userWeight == null ? that.userWeight == null : this.userWeight.equals(that.userWeight));
    equal = equal && (this.usageLevelId == null ? that.usageLevelId == null : this.usageLevelId.equals(that.usageLevelId));
    equal = equal && (this.noOfDaysActive == null ? that.noOfDaysActive == null : this.noOfDaysActive.equals(that.noOfDaysActive));
    equal = equal && (this.dateTimeStamp == null ? that.dateTimeStamp == null : this.dateTimeStamp.equals(that.dateTimeStamp));
    return equal;
  }
  public boolean equals0(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_data_panel_user_fact)) {
      return false;
    }
    codegen_data_panel_user_fact that = (codegen_data_panel_user_fact) o;
    boolean equal = true;
    equal = equal && (this.id == null ? that.id == null : this.id.equals(that.id));
    equal = equal && (this.locationId == null ? that.locationId == null : this.locationId.equals(that.locationId));
    equal = equal && (this.deviceId == null ? that.deviceId == null : this.deviceId.equals(that.deviceId));
    equal = equal && (this.userId == null ? that.userId == null : this.userId.equals(that.userId));
    equal = equal && (this.connectionId == null ? that.connectionId == null : this.connectionId.equals(that.connectionId));
    equal = equal && (this.agegroupId == null ? that.agegroupId == null : this.agegroupId.equals(that.agegroupId));
    equal = equal && (this.panelId == null ? that.panelId == null : this.panelId.equals(that.panelId));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.networkTypeId == null ? that.networkTypeId == null : this.networkTypeId.equals(that.networkTypeId));
    equal = equal && (this.userWeight == null ? that.userWeight == null : this.userWeight.equals(that.userWeight));
    equal = equal && (this.usageLevelId == null ? that.usageLevelId == null : this.usageLevelId.equals(that.usageLevelId));
    equal = equal && (this.noOfDaysActive == null ? that.noOfDaysActive == null : this.noOfDaysActive.equals(that.noOfDaysActive));
    equal = equal && (this.dateTimeStamp == null ? that.dateTimeStamp == null : this.dateTimeStamp.equals(that.dateTimeStamp));
    return equal;
  }
  public void readFields(ResultSet __dbResults) throws SQLException {
    this.__cur_result_set = __dbResults;
    this.id = JdbcWritableBridge.readInteger(1, __dbResults);
    this.locationId = JdbcWritableBridge.readInteger(2, __dbResults);
    this.deviceId = JdbcWritableBridge.readInteger(3, __dbResults);
    this.userId = JdbcWritableBridge.readInteger(4, __dbResults);
    this.connectionId = JdbcWritableBridge.readInteger(5, __dbResults);
    this.agegroupId = JdbcWritableBridge.readInteger(6, __dbResults);
    this.panelId = JdbcWritableBridge.readInteger(7, __dbResults);
    this.age = JdbcWritableBridge.readInteger(8, __dbResults);
    this.networkTypeId = JdbcWritableBridge.readInteger(9, __dbResults);
    this.userWeight = JdbcWritableBridge.readBigDecimal(10, __dbResults);
    this.usageLevelId = JdbcWritableBridge.readInteger(11, __dbResults);
    this.noOfDaysActive = JdbcWritableBridge.readInteger(12, __dbResults);
    this.dateTimeStamp = JdbcWritableBridge.readTimestamp(13, __dbResults);
  }
  public void readFields0(ResultSet __dbResults) throws SQLException {
    this.id = JdbcWritableBridge.readInteger(1, __dbResults);
    this.locationId = JdbcWritableBridge.readInteger(2, __dbResults);
    this.deviceId = JdbcWritableBridge.readInteger(3, __dbResults);
    this.userId = JdbcWritableBridge.readInteger(4, __dbResults);
    this.connectionId = JdbcWritableBridge.readInteger(5, __dbResults);
    this.agegroupId = JdbcWritableBridge.readInteger(6, __dbResults);
    this.panelId = JdbcWritableBridge.readInteger(7, __dbResults);
    this.age = JdbcWritableBridge.readInteger(8, __dbResults);
    this.networkTypeId = JdbcWritableBridge.readInteger(9, __dbResults);
    this.userWeight = JdbcWritableBridge.readBigDecimal(10, __dbResults);
    this.usageLevelId = JdbcWritableBridge.readInteger(11, __dbResults);
    this.noOfDaysActive = JdbcWritableBridge.readInteger(12, __dbResults);
    this.dateTimeStamp = JdbcWritableBridge.readTimestamp(13, __dbResults);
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
    JdbcWritableBridge.writeInteger(id, 1 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(locationId, 2 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(deviceId, 3 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeInteger(userId, 4 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(connectionId, 5 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(agegroupId, 6 + __off, -6, __dbStmt);
    JdbcWritableBridge.writeInteger(panelId, 7 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeInteger(age, 8 + __off, -6, __dbStmt);
    JdbcWritableBridge.writeInteger(networkTypeId, 9 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeBigDecimal(userWeight, 10 + __off, 3, __dbStmt);
    JdbcWritableBridge.writeInteger(usageLevelId, 11 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeInteger(noOfDaysActive, 12 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeTimestamp(dateTimeStamp, 13 + __off, 93, __dbStmt);
    return 13;
  }
  public void write0(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeInteger(id, 1 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(locationId, 2 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(deviceId, 3 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeInteger(userId, 4 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(connectionId, 5 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(agegroupId, 6 + __off, -6, __dbStmt);
    JdbcWritableBridge.writeInteger(panelId, 7 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeInteger(age, 8 + __off, -6, __dbStmt);
    JdbcWritableBridge.writeInteger(networkTypeId, 9 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeBigDecimal(userWeight, 10 + __off, 3, __dbStmt);
    JdbcWritableBridge.writeInteger(usageLevelId, 11 + __off, 5, __dbStmt);
    JdbcWritableBridge.writeInteger(noOfDaysActive, 12 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeTimestamp(dateTimeStamp, 13 + __off, 93, __dbStmt);
  }
  public void readFields(DataInput __dataIn) throws IOException {
this.readFields0(__dataIn);  }
  public void readFields0(DataInput __dataIn) throws IOException {
    if (__dataIn.readBoolean()) { 
        this.id = null;
    } else {
    this.id = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.locationId = null;
    } else {
    this.locationId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.deviceId = null;
    } else {
    this.deviceId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.userId = null;
    } else {
    this.userId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.connectionId = null;
    } else {
    this.connectionId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.agegroupId = null;
    } else {
    this.agegroupId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.panelId = null;
    } else {
    this.panelId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.age = null;
    } else {
    this.age = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.networkTypeId = null;
    } else {
    this.networkTypeId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.userWeight = null;
    } else {
    this.userWeight = com.cloudera.sqoop.lib.BigDecimalSerializer.readFields(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.usageLevelId = null;
    } else {
    this.usageLevelId = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.noOfDaysActive = null;
    } else {
    this.noOfDaysActive = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.dateTimeStamp = null;
    } else {
    this.dateTimeStamp = new Timestamp(__dataIn.readLong());
    this.dateTimeStamp.setNanos(__dataIn.readInt());
    }
  }
  public void write(DataOutput __dataOut) throws IOException {
    if (null == this.id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.id);
    }
    if (null == this.locationId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.locationId);
    }
    if (null == this.deviceId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.deviceId);
    }
    if (null == this.userId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.userId);
    }
    if (null == this.connectionId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.connectionId);
    }
    if (null == this.agegroupId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.agegroupId);
    }
    if (null == this.panelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.panelId);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.age);
    }
    if (null == this.networkTypeId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.networkTypeId);
    }
    if (null == this.userWeight) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    com.cloudera.sqoop.lib.BigDecimalSerializer.write(this.userWeight, __dataOut);
    }
    if (null == this.usageLevelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.usageLevelId);
    }
    if (null == this.noOfDaysActive) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.noOfDaysActive);
    }
    if (null == this.dateTimeStamp) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.dateTimeStamp.getTime());
    __dataOut.writeInt(this.dateTimeStamp.getNanos());
    }
  }
  public void write0(DataOutput __dataOut) throws IOException {
    if (null == this.id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.id);
    }
    if (null == this.locationId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.locationId);
    }
    if (null == this.deviceId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.deviceId);
    }
    if (null == this.userId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.userId);
    }
    if (null == this.connectionId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.connectionId);
    }
    if (null == this.agegroupId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.agegroupId);
    }
    if (null == this.panelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.panelId);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.age);
    }
    if (null == this.networkTypeId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.networkTypeId);
    }
    if (null == this.userWeight) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    com.cloudera.sqoop.lib.BigDecimalSerializer.write(this.userWeight, __dataOut);
    }
    if (null == this.usageLevelId) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.usageLevelId);
    }
    if (null == this.noOfDaysActive) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.noOfDaysActive);
    }
    if (null == this.dateTimeStamp) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.dateTimeStamp.getTime());
    __dataOut.writeInt(this.dateTimeStamp.getNanos());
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
    __sb.append(FieldFormatter.escapeAndEnclose(locationId==null?"null":"" + locationId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(deviceId==null?"null":"" + deviceId, delimiters));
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
    __sb.append(FieldFormatter.escapeAndEnclose(userWeight==null?"null":userWeight.toPlainString(), delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageLevelId==null?"null":"" + usageLevelId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(noOfDaysActive==null?"null":"" + noOfDaysActive, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dateTimeStamp==null?"null":"" + dateTimeStamp, delimiters));
    if (useRecordDelim) {
      __sb.append(delimiters.getLinesTerminatedBy());
    }
    return __sb.toString();
  }
  public void toString0(DelimiterSet delimiters, StringBuilder __sb, char fieldDelim) {
    __sb.append(FieldFormatter.escapeAndEnclose(id==null?"null":"" + id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(locationId==null?"null":"" + locationId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(deviceId==null?"null":"" + deviceId, delimiters));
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
    __sb.append(FieldFormatter.escapeAndEnclose(userWeight==null?"null":userWeight.toPlainString(), delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usageLevelId==null?"null":"" + usageLevelId, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(noOfDaysActive==null?"null":"" + noOfDaysActive, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dateTimeStamp==null?"null":"" + dateTimeStamp, delimiters));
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
      this.id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.locationId = null; } else {
      this.locationId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.deviceId = null; } else {
      this.deviceId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userId = null; } else {
      this.userId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.connectionId = null; } else {
      this.connectionId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.agegroupId = null; } else {
      this.agegroupId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.panelId = null; } else {
      this.panelId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.networkTypeId = null; } else {
      this.networkTypeId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userWeight = null; } else {
      this.userWeight = new java.math.BigDecimal(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageLevelId = null; } else {
      this.usageLevelId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.noOfDaysActive = null; } else {
      this.noOfDaysActive = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.dateTimeStamp = null; } else {
      this.dateTimeStamp = java.sql.Timestamp.valueOf(__cur_str);
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  private void __loadFromFields0(Iterator<String> __it) {
    String __cur_str = null;
    try {
    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.id = null; } else {
      this.id = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.locationId = null; } else {
      this.locationId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.deviceId = null; } else {
      this.deviceId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userId = null; } else {
      this.userId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.connectionId = null; } else {
      this.connectionId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.agegroupId = null; } else {
      this.agegroupId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.panelId = null; } else {
      this.panelId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.networkTypeId = null; } else {
      this.networkTypeId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.userWeight = null; } else {
      this.userWeight = new java.math.BigDecimal(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.usageLevelId = null; } else {
      this.usageLevelId = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.noOfDaysActive = null; } else {
      this.noOfDaysActive = Integer.valueOf(__cur_str);
    }

    __cur_str = __it.next();
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.dateTimeStamp = null; } else {
      this.dateTimeStamp = java.sql.Timestamp.valueOf(__cur_str);
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  public Object clone() throws CloneNotSupportedException {
    codegen_data_panel_user_fact o = (codegen_data_panel_user_fact) super.clone();
    o.dateTimeStamp = (o.dateTimeStamp != null) ? (java.sql.Timestamp) o.dateTimeStamp.clone() : null;
    return o;
  }

  public void clone0(codegen_data_panel_user_fact o) throws CloneNotSupportedException {
    o.dateTimeStamp = (o.dateTimeStamp != null) ? (java.sql.Timestamp) o.dateTimeStamp.clone() : null;
  }

  public Map<String, Object> getFieldMap() {
    Map<String, Object> __sqoop$field_map = new TreeMap<String, Object>();
    __sqoop$field_map.put("id", this.id);
    __sqoop$field_map.put("locationId", this.locationId);
    __sqoop$field_map.put("deviceId", this.deviceId);
    __sqoop$field_map.put("userId", this.userId);
    __sqoop$field_map.put("connectionId", this.connectionId);
    __sqoop$field_map.put("agegroupId", this.agegroupId);
    __sqoop$field_map.put("panelId", this.panelId);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("networkTypeId", this.networkTypeId);
    __sqoop$field_map.put("userWeight", this.userWeight);
    __sqoop$field_map.put("usageLevelId", this.usageLevelId);
    __sqoop$field_map.put("noOfDaysActive", this.noOfDaysActive);
    __sqoop$field_map.put("dateTimeStamp", this.dateTimeStamp);
    return __sqoop$field_map;
  }

  public void getFieldMap0(Map<String, Object> __sqoop$field_map) {
    __sqoop$field_map.put("id", this.id);
    __sqoop$field_map.put("locationId", this.locationId);
    __sqoop$field_map.put("deviceId", this.deviceId);
    __sqoop$field_map.put("userId", this.userId);
    __sqoop$field_map.put("connectionId", this.connectionId);
    __sqoop$field_map.put("agegroupId", this.agegroupId);
    __sqoop$field_map.put("panelId", this.panelId);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("networkTypeId", this.networkTypeId);
    __sqoop$field_map.put("userWeight", this.userWeight);
    __sqoop$field_map.put("usageLevelId", this.usageLevelId);
    __sqoop$field_map.put("noOfDaysActive", this.noOfDaysActive);
    __sqoop$field_map.put("dateTimeStamp", this.dateTimeStamp);
  }

  public void setField(String __fieldName, Object __fieldVal) {
    if ("id".equals(__fieldName)) {
      this.id = (Integer) __fieldVal;
    }
    else    if ("locationId".equals(__fieldName)) {
      this.locationId = (Integer) __fieldVal;
    }
    else    if ("deviceId".equals(__fieldName)) {
      this.deviceId = (Integer) __fieldVal;
    }
    else    if ("userId".equals(__fieldName)) {
      this.userId = (Integer) __fieldVal;
    }
    else    if ("connectionId".equals(__fieldName)) {
      this.connectionId = (Integer) __fieldVal;
    }
    else    if ("agegroupId".equals(__fieldName)) {
      this.agegroupId = (Integer) __fieldVal;
    }
    else    if ("panelId".equals(__fieldName)) {
      this.panelId = (Integer) __fieldVal;
    }
    else    if ("age".equals(__fieldName)) {
      this.age = (Integer) __fieldVal;
    }
    else    if ("networkTypeId".equals(__fieldName)) {
      this.networkTypeId = (Integer) __fieldVal;
    }
    else    if ("userWeight".equals(__fieldName)) {
      this.userWeight = (java.math.BigDecimal) __fieldVal;
    }
    else    if ("usageLevelId".equals(__fieldName)) {
      this.usageLevelId = (Integer) __fieldVal;
    }
    else    if ("noOfDaysActive".equals(__fieldName)) {
      this.noOfDaysActive = (Integer) __fieldVal;
    }
    else    if ("dateTimeStamp".equals(__fieldName)) {
      this.dateTimeStamp = (java.sql.Timestamp) __fieldVal;
    }
    else {
      throw new RuntimeException("No such field: " + __fieldName);
    }
  }
  public boolean setField0(String __fieldName, Object __fieldVal) {
    if ("id".equals(__fieldName)) {
      this.id = (Integer) __fieldVal;
      return true;
    }
    else    if ("locationId".equals(__fieldName)) {
      this.locationId = (Integer) __fieldVal;
      return true;
    }
    else    if ("deviceId".equals(__fieldName)) {
      this.deviceId = (Integer) __fieldVal;
      return true;
    }
    else    if ("userId".equals(__fieldName)) {
      this.userId = (Integer) __fieldVal;
      return true;
    }
    else    if ("connectionId".equals(__fieldName)) {
      this.connectionId = (Integer) __fieldVal;
      return true;
    }
    else    if ("agegroupId".equals(__fieldName)) {
      this.agegroupId = (Integer) __fieldVal;
      return true;
    }
    else    if ("panelId".equals(__fieldName)) {
      this.panelId = (Integer) __fieldVal;
      return true;
    }
    else    if ("age".equals(__fieldName)) {
      this.age = (Integer) __fieldVal;
      return true;
    }
    else    if ("networkTypeId".equals(__fieldName)) {
      this.networkTypeId = (Integer) __fieldVal;
      return true;
    }
    else    if ("userWeight".equals(__fieldName)) {
      this.userWeight = (java.math.BigDecimal) __fieldVal;
      return true;
    }
    else    if ("usageLevelId".equals(__fieldName)) {
      this.usageLevelId = (Integer) __fieldVal;
      return true;
    }
    else    if ("noOfDaysActive".equals(__fieldName)) {
      this.noOfDaysActive = (Integer) __fieldVal;
      return true;
    }
    else    if ("dateTimeStamp".equals(__fieldName)) {
      this.dateTimeStamp = (java.sql.Timestamp) __fieldVal;
      return true;
    }
    else {
      return false;    }
  }
}
