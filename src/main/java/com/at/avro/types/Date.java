package com.at.avro.types;

import com.at.avro.config.AvroConfig;
import schemacrawler.schema.Column;

/**
 * @author artur@callfire.com
 */
public class Date extends Type {

    private final String logicalType = "timestamp-millis";

    private final String javaClass;

    public Date(Column column, AvroConfig config) {
        super("long");
        this.javaClass = config.getDateTypeClass().getCanonicalName();
    }

    public String getLogicalType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJavaClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
