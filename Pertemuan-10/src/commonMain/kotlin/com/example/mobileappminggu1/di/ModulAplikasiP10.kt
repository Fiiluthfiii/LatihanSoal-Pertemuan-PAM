package com.example.mobileappminggu1.di

import com.example.mobileappminggu1.ai.AsistenLaporan
import com.example.mobileappminggu1.ai.AsistenPalsu
import com.example.mobileappminggu1.ui.asisten.AsistenViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun dataModule(): Module = module {
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule: Module = module {
    viewModelOf(::AsistenViewModel)
}

val semuaModule: List<Module> = listOf(dataModule(), uiModule)
