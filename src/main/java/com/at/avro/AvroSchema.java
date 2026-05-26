package com.at.avro;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import com.at.avro.config.AvroConfig;
import org.apache.commons.lang3.StringUtils;
import schemacrawler.schema.Column;
import schemacrawler.schema.Table;

/**
 * @author artur@callfire.com
 */
public class AvroSchema {

    private final String name;

    private final String namespace;

    private final String doc;

    private List<AvroField> fields;

    private Map<String, String> customProperties = new LinkedHashMap<>();

    public AvroSchema(Table table, AvroConfig avroConfig) {
        this.name = avroConfig.getSchemaNameMapper().apply(table.getName());
        this.namespace = avroConfig.getNamespace();
        this.doc = avroConfig.isUseSqlCommentsAsDoc() ? table.getRemarks() : null;
        this.fields = new ArrayList<>(table.getColumns().size());
        for (Column column : table.getColumns()) {
            this.fields.add(new AvroField(column, avroConfig));
        }
        avroConfig.getAvroSchemaPostProcessor().accept(this, table);
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDocSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AvroField> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addCustomProperty(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getCustomProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
