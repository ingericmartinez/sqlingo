package com.sqlingo.presentation.ui.engines

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sqlingo.domain.model.Engine
import com.sqlingo.domain.model.EngineTool

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnginesScreen() {
    val engines = remember { buildEngineList() }

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Column {
                    Text("Elige tu arma", fontWeight = FontWeight.SemiBold)
                    Text(
                        "Motores mas usados y sus herramientas",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            items(engines, key = { it.name }) { engine ->
                EngineSection(engine)
                if (engine != engines.last()) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 16.dp),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                    )
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun EngineSection(engine: Engine) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Text(engine.abbr, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(engine.name, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.tertiaryContainer)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(engine.badgeLabel, fontSize = 10.sp, fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer)
                }
            }
            Text(engine.subtitle, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
    Spacer(Modifier.height(8.dp))
    Text(
        engine.description,
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 52.dp)
    )
    Spacer(Modifier.height(10.dp))
    Column(
        modifier = Modifier.padding(start = 52.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        engine.tools.forEach { tool ->
            ToolCard(tool)
        }
    }
}

@Composable
private fun ToolCard(tool: EngineTool) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(tool.name, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(horizontal = 7.dp, vertical = 1.dp)
            ) {
                Text(
                    tool.type,
                    fontSize = 9.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(2.dp))
        Text(tool.description, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun buildEngineList() = listOf(
    Engine(
        abbr = "My", name = "MySQL", subtitle = "El mas popular del planeta",
        description = "Si no sabes por donde empezar, empieza aqui.",
        badgeLabel = "Para empezar",
        tools = listOf(
            EngineTool("MySQL Workbench", "oficial", "Gratis · Diseno ER visual · Windows/Mac/Linux"),
            EngineTool("SQLyog (Webyog)", "recomendado", "Freemium · La interfaz mas amigable del ecosistema"),
            EngineTool("DBeaver", "universal", "Gratis · Open Source · Soporta casi cualquier BD")
        )
    ),
    Engine(
        abbr = "Pg", name = "PostgreSQL", subtitle = "El SQL mas completo",
        description = "Mas potente. Si vas a trabajar en startups o proyectos serios, lo vas a ver mucho.",
        badgeLabel = "El pro-choice",
        tools = listOf(
            EngineTool("pgAdmin 4", "oficial", "Gratis · Corre en el navegador · Facil de instalar"),
            EngineTool("TablePlus", "moderno", "Freemium · Muy rapido · Favorito en macOS"),
            EngineTool("DBeaver", "universal", "Gratis · Tambien sirve para MySQL y SQLite")
        )
    ),
    Engine(
        abbr = "SL", name = "SQLite", subtitle = "Sin instalar nada",
        description = "Cero configuracion. El mejor aliado para practicar sin dramas.",
        badgeLabel = "Mas facil",
        tools = listOf(
            EngineTool("DB Browser for SQLite", "oficial", "Gratis · Abre un archivo y ya · Super ligero"),
            EngineTool("SQLiteOnline.com", "web", "Sin instalar nada · Ideal para el primer dia")
        )
    )
)
