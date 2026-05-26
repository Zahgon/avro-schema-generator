package com.at.avro.types;

import java.util.Arrays;
import schemacrawler.schema.Column;

/**
 * @author artur@callfire.com
 */
public class Enum extends Type {

    private final String name;

    private final String[] symbols;

    public Enum(Column column) {
        super("enum");
        this.name = column.getName();
        String allowedValues = column.getAttribute("COLUMN_TYPE").toString();
        this.symbols = allowedValues.replaceFirst("enum", "").replaceFirst("ENUM", "").replace(")", "").replace("(", "").split(",");
        for (int i = 0; i < symbols.length; i++) {
            symbols[i] = symbols[i].trim().replaceAll("'", "");
        }
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getSymbols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
