package @packageName@.repo

import org.demalab.jooq.AbstractRepository
import org.springframework.stereotype.Component
import @codegenPackage@.Tables.@screamingSnakeCaseNamePlural@
import @codegenPackage@.tables.@pascalCaseNamePlural@
import @codegenPackage@.tables.records.@pascalCaseNamePlural@Record

@Component
class @pascalCaseName@Repo :
    AbstractRepository<@pascalCaseNamePlural@, @pascalCaseNamePlural@Record>(
    table = @screamingSnakeCaseNamePlural@,
    baseCondition = @screamingSnakeCaseNamePlural@.DELETED_AT.isNull.and(@screamingSnakeCaseNamePlural@.ARCHIVED_AT.isNull),
)
