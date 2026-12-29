package di

import edu.gvsu.cis.kmp_roomdb.AppViewModel
import edu.gvsu.cis.kmp_roomdb.db.getDaoInstance
import edu.gvsu.cis.kmp_roomdb.db.getDatabaseInstance
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

expect fun platformDBModule(): Module

val appModule = module {
    singleOf(::getDatabaseInstance)
    singleOf(::getDaoInstance)
    viewModelOf(::AppViewModel)
}

fun initKoin(config: KoinAppDeclaration? = null) = startKoin {
    config?.invoke(this)
    modules(platformDBModule(), appModule)
}

