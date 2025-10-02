package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.em
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import maplibre.composeapp.generated.resources.Res
import maplibre.composeapp.generated.resources.compose_multiplatform

import maplibre.composeapp.generated.resources.marker
import org.maplibre.compose.expressions.dsl.asString
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.feature
import org.maplibre.compose.expressions.dsl.format
import org.maplibre.compose.expressions.dsl.image
import org.maplibre.compose.expressions.dsl.offset
import org.maplibre.compose.expressions.dsl.span
import org.maplibre.compose.layers.SymbolLayer
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.style.BaseStyle
import org.maplibre.compose.util.ClickResult

@Composable
@Preview
fun App() {
    MaterialTheme {
        Map()
    }
}

@Composable
fun Map(){
    Text(
        "FUCK KMP"
    )
    MaplibreMap(baseStyle = BaseStyle.Uri("https://tiles.openfreemap.org/styles/liberty")) {
        val marker = painterResource(Res.drawable.marker)

        val amtrakStations =
            rememberGeoJsonSource(
                data =
                    GeoJsonData.Uri(
                        "https://raw.githubusercontent.com/datanews/amtrak-geojson/refs/heads/master/amtrak-stations.geojson"
                    )
            )

        SymbolLayer(
            id = "amtrak-stations",
            source = amtrakStations,
            onClick = { features ->
                ClickResult.Consume
            },
            iconImage = image(marker),
            textField =
                format(
                    span(image("railway")),
                    span(" "),
                    span(feature["STNCODE"].asString(), textSize = const(1.2f.em)),
                ),
            textFont = const(listOf("Noto Sans Regular")),
            textColor = const(MaterialTheme.colorScheme.onBackground),
            textOffset = offset(0.em, 0.6.em),
        )
    }
}