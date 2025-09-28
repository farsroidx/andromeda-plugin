package ir.farsroidx.m31.template

import com.android.tools.idea.wizard.template.*
import com.android.tools.idea.wizard.template.impl.defaultPackageNameParameter
import ir.farsroidx.m31.extensions.getTemplateImage
import ir.farsroidx.m31.template.enums.*
import ir.farsroidx.m31.template.enums.JavaVersion
import kotlinx.coroutines.runBlocking

val separatorWidget by lazy { LabelWidget(text = " ") }

val andromedaTemplate = template {

    name        = "Andromeda Project"
    description = "Spin up a fresh project with your preferred libraries, utilities, and ready-made screens."
    constraints = listOf(TemplateConstraint.AndroidX, TemplateConstraint.Kotlin)
    formFactor  = FormFactor.Mobile
    category    = Category.Application
    screens     = listOf(WizardUiContext.NewProject, WizardUiContext.NewProjectExtraDetail)
    minApi      = 21
    thumb       = { getTemplateImage(AndroidTemplate.Andromeda) }

    runBlocking {
        try {
            // getVersions()
        } catch (e: Exception) {
            println("Failed to fetch versions: ${e.message}")
        }
    }

    // -----------------------------------------------------------------------------------------------------------------

    val uiType = enumParameter<UserInterfaceType> {
        name    = "User Interface:"
        help    = "Please select the UI type for your project (e.g., Compose, Xml)"
        default = UserInterfaceType.Compose
    }

    val isSeparatingModules = booleanParameter {
        name    = "Separating each section into different modules"
        help    = "When modularized, several modules named Kernel, Domain, and Data are created. Otherwise, all the code is implemented in the app module (suitable for small projects)."
        default = true
    }

    val isNamespaceAsPackageName = booleanParameter {
        name    = "Using package name as a namespace"
        default = true
    }

    val namespace = stringParameter {
        name    = "Namespace:"
        default = defaultPackageNameParameter.value
        help    = "Enter the namespace for your project (e.g., com.example.app)"
        visible = { !isNamespaceAsPackageName.value }
        suggest = { defaultPackageNameParameter.value }
    }

    val diType = enumParameter<InjectionType> {
        name    = "Dependency Injection:"
        help    = "Please select the Dependency Injection framework for your project (e.g., Hilt, Koin, or None)"
        default = InjectionType.None
    }

    val networking = enumParameter<NetworkType> {
        name    = "Networking:"
        help    = "Please select the networking framework for your project (e.g., Retrofit, Ktor, OKHttp, or None)"
        default = NetworkType.None
    }

    val database = enumParameter<DatabaseType> {
        name    = "Database:"
        help    = "Please select the database for your project (e.g., SQLite, Room, Realm, ObjectBox, or None)"
        default = DatabaseType.None
    }

    val preference = enumParameter<PrefsStorageType> {
        name    = "Preferences:"
        help    = "Please select the storage for preferences for your project (e.g., DataStore, SharedPreferences, or None)"
        default = PrefsStorageType.None
    }

    val memory = enumParameter<MemoryType> {
        name    = "Memory:"
        help    = "Please select the caching mechanism for your project (e.g., LruCache, DiskLruCache, Caffeine, or None)"
        default = MemoryType.None
    }

    // -----------------------------------------------------------------------------------------------------------------

    val appWidgets = listOf(
        separatorWidget,
        EnumWidget(uiType),
        CheckBoxWidget(isSeparatingModules),
        TextFieldWidget(namespace),
        CheckBoxWidget(isNamespaceAsPackageName),
        EnumWidget(diType),
        EnumWidget(networking),
        EnumWidget(database),
        EnumWidget(preference),
        EnumWidget(memory)
    )

    // -----------------------------------------------------------------------------------------------------------------

//    val selectedImageLibrary = enumParameter<ImageLibrary> {
//        name = "Image Library"
//        default = ImageLibrary.None
//    }
//
//    val isKtLintEnable = booleanParameter {
//        name = "KtLint"
//        default = false
//    }
//
//    val isDetektEnable = booleanParameter {
//        name = "Detekt"
//        default = false
//    }
//
//    val isFirebaseEnable = booleanParameter {
//        name = "Firebase"
//        default = false
//    }
//
//    val isWorkManagerEnable = booleanParameter {
//        name = "WorkManager"
//        default = false
//    }

    // -----------------------------------------------------------------------------------------------------------------

    val font = enumParameter<FontType> {
        name    = "Font:"
        help    = "Please select the default font group for your project (e.g., Vazirmatn, or None)"
        default = FontType.None
    }

    val isUiColorsFeatureEnable = booleanParameter {
        name    = "Enable UI Colors Feature"
        help    = "Adds an extension on the Material ColorScheme to let you define and customize your own color set for the app theme."
        default = true
    }

    // -----------------------------------------------------------------------------------------------------------------

    val isNavigationEnable = booleanParameter {
        name    = "Using the Jetpack Navigation Component"
        help    = "Enable the Navigation Component to manage navigation between screens or fragments in your app (recommended for most projects)."
        default = true
    }

    val composeScreens = stringParameter {
        name    = "Screens:"
        default = ""
        help    = "Enter additional screens for your Compose-based project, separated by commas (e.g., Home, Detail, Profile). MainActivity is included by default."
        enabled = { uiType.value == UserInterfaceType.Compose }
    }

    val fragmentScreens = stringParameter {
        name    = "Fragments:"
        default = ""
        help    = "Enter additional fragments for your project, separated by commas (e.g., Home, Detail, Profile). MainActivity is included by default."
        enabled = { uiType.value == UserInterfaceType.Xml && isNavigationEnable.value }
    }

    val activityScreens = stringParameter {
        name    = "Activities:"
        default = ""
        help    = "Enter additional activities for your project, separated by commas (e.g., Home, Detail, Profile). MainActivity is included by default."
        enabled = { uiType.value == UserInterfaceType.Xml && !isNavigationEnable.value }
    }

    // -----------------------------------------------------------------------------------------------------------------

    val javaVersion = enumParameter<JavaVersion> {
        name    = "Java Version:"
        default = JavaVersion.JAVA_17
        help    = "Please select your java version for your project (e.g. JAVA_17, JAVA_11, JAVA_8)"
    }

    // -----------------------------------------------------------------------------------------------------------------

    val otherWidgets = listOf(
        LabelWidget("<hr>"),
        separatorWidget,
        EnumWidget(font),
        CheckBoxWidget(isUiColorsFeatureEnable),
        TextFieldWidget(composeScreens),
        TextFieldWidget(fragmentScreens),
        TextFieldWidget(activityScreens),
        CheckBoxWidget(isNavigationEnable),


        separatorWidget,
        EnumWidget(javaVersion),
        separatorWidget,
        UrlLinkWidget("Created by Mohammad ali Riazati", "https://github.com/farsroidx")
    )

    // -----------------------------------------------------------------------------------------------------------------

    widgets(
        *(appWidgets + otherWidgets).toTypedArray()
    )

    // -----------------------------------------------------------------------------------------------------------------

    recipe = { data: TemplateData ->

        val moduleData = (data as ModuleTemplateData)

        val seen = mutableSetOf<String>()

        val screenRequirements = if (uiType.value == UserInterfaceType.Compose) composeScreens.value else {
            if (isNavigationEnable.value) fragmentScreens.value else activityScreens.value
        }

        val screens = screenRequirements.replace(" ", "").trim().split(",")
            .mapNotNull { raw ->
                var filtered = raw.dropWhile { !it.isLetter() }.filter { it.isLetterOrDigit() || it == '_' }
                if (filtered.isEmpty()) return@mapNotNull null
                filtered = filtered.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
                if (!seen.add(filtered)) return@mapNotNull null
                filtered
            }

        println(moduleData)

        andromedaProjectRecipe(
            moduleData               = moduleData,
            packageName              = moduleData.packageName,
            userInterfaceType        = uiType.value,
            isSeparatingModules      = isSeparatingModules.value,
            isNamespaceAsPackageName = isNamespaceAsPackageName.value,
            namespace                = namespace.value,
            injectionType            = diType.value,
            networkingType           = networking.value,
            databaseType             = database.value,
            prefsStorageType         = preference.value,
            memoryType               = memory.value,
            fontType                 = font.value,
            isUiColorsFeatureEnable  = isUiColorsFeatureEnable.value,
            isNavigationEnable       = isNavigationEnable.value,
            screens                  = screens,
            javaVersion              = javaVersion.value,
        )
    }
}

private fun RecipeExecutor.andromedaProjectRecipe(
    moduleData: ModuleTemplateData,
    packageName: PackageName,
    userInterfaceType: UserInterfaceType,
    isSeparatingModules: Boolean,
    isNamespaceAsPackageName: Boolean,
    namespace: String,
    injectionType: InjectionType,
    networkingType: NetworkType,
    databaseType: DatabaseType,
    prefsStorageType: PrefsStorageType,
    memoryType: MemoryType,
    fontType: FontType,
    isUiColorsFeatureEnable: Boolean,
    isNavigationEnable: Boolean,
    screens: List<String>,
    javaVersion: JavaVersion,
) {






}