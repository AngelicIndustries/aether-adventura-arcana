plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

// Writes META-INF/depensurer.json from the depensurer.* properties. -PdepEnsurerDir=../DepEnsurer uses a local
// checkout of Dep Ensurer instead of the published one.
val depEnsurerDir = providers.gradleProperty("depEnsurerDir").orNull
apply(
    from = depEnsurerDir?.let { "$it/depensurer.gradle.kts" }
        ?: "https://raw.githubusercontent.com/AngelicIndustries/DepEnsurer/${property("depensurer.version")}/depensurer.gradle.kts",
)
