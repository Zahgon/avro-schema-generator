package com.at.avro;

import java.util.StringJoiner;
import com.at.avro.types.Type;

/**
 * Represents a field type in avro schema.
 *
 * @author artur@callfire.com
 */
public class AvroType {

    private final Type type;

    private final boolean nullable;

    public AvroType(Type type, boolean nullable) {
        this.type = type;
        this.nullable = nullable;
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
