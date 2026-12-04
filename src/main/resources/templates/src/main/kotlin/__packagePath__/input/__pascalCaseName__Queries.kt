package @packageName@.input

import com.netflix.graphql.dgs.DgsComponent
import com.netflix.graphql.dgs.DgsData
import com.netflix.graphql.dgs.DgsQuery
import graphql.relay.Connection
import org.demalab.graphql.dgs.pagination.RelayPageable
import @codegenPackage@.DgsConstants
import @packageName@.service.@pascalCaseName@Service
import @codegenPackage@.types.@pascalCaseName@
import @codegenPackage@.types.@pascalCaseName@Filter
import @codegenPackage@.types.@pascalCaseName@Queries
import @codegenPackage@.types.@pascalCaseName@Sort
import java.util.UUID

private val DUMMY_@screamingSnakeCaseName@_QUERIES: @pascalCaseName@Queries = @pascalCaseName@Queries()

@DgsComponent
class @pascalCaseName@Queries(
    private val @camelCaseName@Service: @pascalCaseName@Service,
) {

    @DgsQuery
    fun @camelCaseNamePlural@(): @pascalCaseName@Queries = DUMMY_@screamingSnakeCaseName@_QUERIES

    @DgsData(parentType = DgsConstants.@screamingSnakeCaseName@_QUERIES.TYPE_NAME)
    fun byId(id: UUID): @pascalCaseName@ = @camelCaseName@Service.getById(id)

    @DgsData(parentType = DgsConstants.@screamingSnakeCaseName@_QUERIES.TYPE_NAME)
    fun all(
        first: Int = 20,
        after: String?,
        sort: @pascalCaseName@Sort = @pascalCaseName@Sort.CREATED_AT_DESC,
        filter: @pascalCaseName@Filter?,
    ): Connection<@pascalCaseName@> {
        val relayPageable = RelayPageable(first = first, after = after, sortingKey = sort)
        return @camelCaseName@Service.getAll(relayPageable, filter)
    }
}
