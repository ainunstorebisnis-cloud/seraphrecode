package com.seraphrecode.modules

object ModuleManager {
    private val modules = mutableListOf<Module>()
    init {
        modules.add(AutoTotem())
        modules.add(Velocity())
        modules.add(AntiCheatBypass())
    }
    fun getModules() = modules
    fun tick() = modules.filter { it.isEnabled }.forEach { it.onTick() }
}

abstract class Module(val name: String) {
    var isEnabled = false
    open fun onEnable() {}
    open fun onDisable() {}
    open fun onTick() {}
    fun toggle() {
        isEnabled = !isEnabled
        if (isEnabled) onEnable() else onDisable()
    }
}
