multiloader {
    setMREnvironment(mrEnvs.serverOnly)
    setCFEnvironment(cfEnvs.server)

    configureLoaders {
        addDependency(
            dependency = getSimpleConfigLibDep(),
            isPublishDepEnabled = true,
            isPublishDepRequired = true
        )

        if (isFabric || isNeoForge) {
            addOptionalDependency("rrls")
        }

        if (isFabric) {
            addDependency(
                dependency = getFabricApiDep(),
                isPublishDepEnabled = true,
                isPublishDepRequired = true
            )
            addDependency(
                dependency = getModMenuDep(),
                isPublishDepEnabled = true
            )
        }
    }
}
