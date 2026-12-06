package com.addonmusic.tv

import kotlinx.serialization.Serializable

@Serializable
data class AddonManifest(
    val id: String,
    val name: String,
    val version: String,
    val types: List<String> = emptyList(),
    val catalogs: List<AddonCatalogDef> = emptyList()
)

@Serializable
data class AddonCatalogDef(
    val type: String,
    val id: String,
    val name: String
)

@Serializable
data class CatalogResponse(
    val metas: List<MetaPreview> = emptyList()
)

@Serializable
data class MetaPreview(
    val id: String,
    val type: String,
    val name: String,
    val poster: String? = null
)

@Serializable
data class StreamResponse(
    val streams: List<AudioStream> = emptyList()
)

@Serializable
data class AudioStream(
    val url: String? = null,
    val title: String? = null,
    val name: String? = null
)
