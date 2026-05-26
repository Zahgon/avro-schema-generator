package com.at.avro.formatters;

import com.at.avro.config.FormatterConfig;
import com.at.avro.types.Type;
import com.at.avro.AvroType;

/**
 * Writes avro field type info.
 *
 * @author artur@callfire.com
 */
public class TypeFormatter implements Formatter<AvroType> {

    @Override
    public String toJson(AvroType avroType, FormatterConfig formatterConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
