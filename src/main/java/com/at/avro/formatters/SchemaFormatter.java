package com.at.avro.formatters;

import com.at.avro.config.FormatterConfig;
import com.at.avro.AvroField;
import com.at.avro.AvroSchema;

/**
 * Writes avro schema json based on AvroSchema bean.
 *
 * @author artur@callfire.com
 */
public class SchemaFormatter implements Formatter<AvroSchema> {

    @Override
    public String toJson(AvroSchema avroSchema, FormatterConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String formatLine(FormatterConfig config, String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String formatFields(FormatterConfig config, AvroSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
