package groovy.util

/*
 * Restores the Groovy 3 name of the Ant file finder that Groovy 4 moved to groovy.ant.
 * Plugin com.orctom.archetype 2.0.0, the latest release, still loads it by the old name,
 * so generation fails on Gradle 9 without this alias.
 */
class FileNameFinder extends groovy.ant.FileNameFinder {
}
