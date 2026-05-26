package com.at.avro.config;

import java.math.BigDecimal;
import java.util.Date;
import java.util.function.BiConsumer;
import java.util.function.Function;
import com.at.avro.AvroSchema;
import schemacrawler.schema.Table;

/**
 * Configuration that allows avro model tweaking. Model is then used to generate schemas.
 *
 * @author artur@callfire.com
 */
public class AvroConfig {

    private boolean representEnumsAsStrings = false;

    private boolean nullableTrueByDefault = false;

    private boolean allFieldsDefaultNull = false;

    private boolean useSqlCommentsAsDoc = false;

    private Class<?> decimalTypeClass = BigDecimal.class;

    private Class<?> dateTypeClass = Date.class;

    private final String namespace;

    private Function<String, String> schemaNameMapper = tableName -> tableName;

    private Function<String, String> fieldNameMapper = columnName -> columnName;

    private Function<String, String> unknownTypeResolver = dbType -> {
        throw new IllegalArgumentException("unknown data type: " + dbType);
    };

    private BiConsumer<AvroSchema, Table> avroSchemaPostProcessor = (schema, table) -> {
    };

    public AvroConfig(String namespace) {
        this.namespace = namespace;
    }

    /**
     * Provide custom schema name resolver function which takes DB table name as an input.
     * Table name is used by default.
     */
    public AvroConfig setSchemaNameMapper(Function<String, String> schemaNameMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<String, String> getSchemaNameMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Provide custom field names resolver function which takes DB column name as an input.
     * Column name is used by default.
     */
    public AvroConfig setFieldNameMapper(Function<String, String> fieldNameMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<String, String> getFieldNameMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve 'enum' type to 'string' instead of 'enum'.
     */
    public AvroConfig setRepresentEnumsAsStrings(boolean representEnumsAsStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean representEnumsAsStrings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set to true to make all fields default to null. DB column definition is used by default.
     */
    public AvroConfig setAllFieldsDefaultNull(boolean allFieldsDefaultNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAllFieldsDefaultNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set to true to make all fields nullable in avro schema. DB column definition is used by default.
     */
    public AvroConfig setNullableTrueByDefault(boolean nullableTrueByDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNullableTrueByDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a "java-class" property in this fields definition.
     * This might be used by avro java code generator to use the class you want for dates.
     */
    public AvroConfig setDateTypeClass(Class<?> dateTypeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getDateTypeClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a "java-class" property in this fields definition.
     * This might be used by avro java code generator to use the class you want for decimals.
     */
    public AvroConfig setDecimalTypeClass(Class<?> decimalTypeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getDecimalTypeClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Provide mapper for unknown db types. Throws IllegalArgumentException by default.
     * For example, if you want to default all unknown types to string:
     * <code>
     *     avroConfig.setUnknownTypeResolver(type -> "string")
     * </code>
     * IllegalArgumentException is thrown by default.
     */
    public AvroConfig setUnknownTypeResolver(Function<String, String> unknownTypeResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<String, String> getUnknownTypeResolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set a callback that will be called after avro model was built.
     * Schema model is ready by this point, but you can still modify it by adding custom properties.
     */
    public AvroConfig setAvroSchemaPostProcessor(BiConsumer<AvroSchema, Table> avroSchemaPostProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BiConsumer<AvroSchema, Table> getAvroSchemaPostProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set to true to use SQL comments at table and field level as optional avro doc fields.
     */
    public AvroConfig setUseSqlCommentsAsDoc(boolean useSqlCommentsAsDoc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseSqlCommentsAsDoc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
