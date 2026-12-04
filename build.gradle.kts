multiloader {
    setMREnvironment(mrEnvs.serverOnly)
    setCFEnvironment(cfEnvs.server)

    configureLoaders {
        addDependency(
            dependency = getSimpleConfigLibDep("3.0"),
            isPublishDepEnabled = true,
            isPublishDepRequired = true
        )

        if (isFabric || isNeoForge) {
            addOptionalDependency(
                modrinthProject = "rrls",
                configuration = "runtimeOnly"
            )
        }

        if (isFabric) {
            addDependency(
                dependency = "net.fabricmc.fabric-api:fabric-api:${getDep("fabric-api")}",
                isPublishDepEnabled = true,
                isPublishDepRequired = true
            )
            addDependency(
                dependency = "com.terraformersmc:modmenu:${getDep("modmenu")}",
                repository = "maven.terraformersmc.com/releases",
                isPublishDepEnabled = true
            )
        }
    }
}
