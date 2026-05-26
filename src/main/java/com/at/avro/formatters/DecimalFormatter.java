package com.at.avro.formatters;

import com.at.avro.config.FormatterConfig;
import com.at.avro.types.Decimal;
import static java.lang.String.format;

/**
 * @author artur@callfire.com
 */
public class DecimalFormatter implements Formatter<Decimal> {

    @Override
    public String toJson(Decimal decimal, FormatterConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
