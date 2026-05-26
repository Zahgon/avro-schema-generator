package com.at.avro.types;

import com.at.avro.config.AvroConfig;
import schemacrawler.schema.Column;

/**
 * @author artur@callfire.com
 */
public class Decimal extends Type {

    private final int precision;

    private final int scale;

    private final String javaClass;

    private final String logicalType = "decimal";

    public Decimal(Column column, AvroConfig config) {
        super("string");
        this.precision = column.getSize();
        this.scale = column.getDecimalDigits();
        this.javaClass = config.getDecimalTypeClass().getCanonicalName();
    }

    public String getJavaClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLogicalType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
