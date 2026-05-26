package com.at.avro.formatters;

import com.at.avro.config.FormatterConfig;
import com.at.avro.AvroField;
import com.at.avro.AvroType;

/**
 * @author artur@callfire.com
 */
public class FieldFormatter implements Formatter<AvroField> {

    @Override
    public String toJson(AvroField field, FormatterConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean shouldDefaultBeQuoted(AvroField avroField) {
        return avroField.getType().getType().getPrimitiveType().equals("string") && avroField.getDefaultValue() != null;
    }
}
