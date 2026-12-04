package @packageName@.service

import com.netflix.graphql.dgs.exceptions.DgsEntityNotFoundException
import graphql.relay.Connection
import org.demalab.graphql.dgs.pagination.RelayPageable
import org.demalab.graphql.dgs.utils.OrderByClausesMapping
import org.demalab.graphql.dgs.utils.convert
import org.demalab.graphql.dgs.utils.getAllBy
import org.demalab.graphql.dgs.utils.map
import org.demalab.graphql.dgs.utils.toConnection
import org.jooq.Condition
import org.jooq.impl.DSL.noCondition
import org.springframework.core.convert.ConversionService
import org.springframework.stereotype.Service
import @codegenPackage@.Tables.@screamingSnakeCaseNamePlural@
import @packageName@.repo.@pascalCaseName@Repo
import @codegenPackage@.types.@pascalCaseName@
import @codegenPackage@.types.@pascalCaseName@Filter
import @codegenPackage@.types.@pascalCaseName@Sort
import java.util.UUID

@Service
class @pascalCaseName@Service(
    private val cs: ConversionService,
    private val @camelCaseName@Repo: @pascalCaseName@Repo,
) {
    init {
        OrderByClausesMapping.register {
            key(@pascalCaseName@Sort.CREATED_AT_DESC).fields(@screamingSnakeCaseNamePlural@.CREATED_AT.desc(), @screamingSnakeCaseNamePlural@.ID.asc())
        }
    }

    fun getById(id: UUID): @pascalCaseName@ = @camelCaseName@Repo
        .getOneBy { it.ID.eq(id) }
        ?.let { cs.convert<@pascalCaseName@>(it) }
        ?: throw DgsEntityNotFoundException()

    fun getAll(
        relayPageable: RelayPageable,
        filter: @pascalCaseName@Filter?,
    ): Connection<@pascalCaseName@> {
        val condition: Condition = cs.convert(filter) ?: noCondition()
        return @camelCaseName@Repo
            .getAllBy(relayPageable = relayPageable, where = condition)
            .toConnection(relayPageable)
            .map(cs::convert)
    }
}
