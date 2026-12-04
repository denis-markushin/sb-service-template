package @packageName@.mapping.converter

import org.mapstruct.Mapper
import org.springframework.core.convert.converter.Converter
import @packageName@.config.MapstructConfig
import @group@.tables.records.@pascalCaseNamePlural@Record
import @group@.types.@pascalCaseName@

@Mapper(config = MapstructConfig::class)
abstract class @pascalCaseNamePlural@Record2@pascalCaseName@Converter : Converter<@pascalCaseNamePlural@Record, @pascalCaseName@> {
    override fun convert(source: @pascalCaseNamePlural@Record): @pascalCaseName@ = @pascalCaseName@(
            id = { source.id },
        )
}
