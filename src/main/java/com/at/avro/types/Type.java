package com.at.avro.types;

/**
 * @author artur@callfire.com
 */
public abstract class Type {

    protected final String primitiveType;

    public Type(String primitiveType) {
        this.primitiveType = primitiveType;
    }

    public String getPrimitiveType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
