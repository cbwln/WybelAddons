package com.cbwln.wybeladdons

import net.fabricmc.api.ClientModInitializer
import org.slf4j.LoggerFactory

object WybelAddons : ClientModInitializer {
	const val MOD_ID: String = "wybeladdons"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitializeClient() {}
}
