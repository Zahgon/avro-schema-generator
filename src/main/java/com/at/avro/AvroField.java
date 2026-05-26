package com.at.avro;

import com.at.avro.config.AvroConfig;
import org.apache.commons.lang3.StringUtils;
import schemacrawler.schema.Column;
import java.util.StringJoiner;

/**
 * @author artur@callfire.com
 */
public class AvroField {

    private static final Object NOT_SET = new Object();

    private String name;

    private AvroType type;

    private Object defaultValue = NOT_SET;

    private String doc;

    public AvroField(Column column, AvroConfig avroConfig) {
        String columnName = column.getName().replaceAll("`", "").replaceAll("\"", "").replaceAll("'", "");
        name = avroConfig.getFieldNameMapper().apply(columnName);
        type = AvroTypeUtil.getAvroType(column, avroConfig);
        if (avroConfig.isAllFieldsDefaultNull()) {
            defaultValue = null;
        } else if (column.getDefaultValue() != null) {
            defaultValue = column.getDefaultValue().contains("NULL") ? null : defaultValue;
        }
        if (avroConfig.isUseSqlCommentsAsDoc()) {
            doc = column.getRemarks();
        }
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AvroType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDefaultValueSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDoc(String doc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDocSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
