package com.at.avro.formatters;

import com.at.avro.config.FormatterConfig;
import com.at.avro.types.Date;

/**
 * @author artur@callfire.com
 */
public class DateFormatter implements Formatter<Date> {

    @Override
    public String toJson(Date date, FormatterConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
