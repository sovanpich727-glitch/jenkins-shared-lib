package org.example

class ProjectTypeScanner implements Serializable {
    def script

    ProjectTypeScanner(script) {
        this.script = script
    }

    Map scan() {
        // React / Node project
        if (script.fileExists('package.json')) {
            def isReact = script.readFile('package.json').contains('"react"')
            def tool = script.fileExists('yarn.lock') ? 'yarn' : 'npm'
            return [type: isReact ? 'react' : 'node', buildTool: tool]
        }
        // Spring project with Maven
        if (script.fileExists('pom.xml')) {
            return [type: 'spring', buildTool: 'maven']
        }
        // Spring project with Gradle
        if (script.fileExists('build.gradle') || script.fileExists('build.gradle.kts')) {
            return [type: 'spring', buildTool: 'gradle']
        }
        return [type: 'unknown', buildTool: 'unknown']
    }
}
