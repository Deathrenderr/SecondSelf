package com.example.secondself

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay


// ============================================================
// COLORS
// ============================================================

val Void = Color(0xFF07090C)
val Surface = Color(0xFF101318)
val Surface2 = Color(0xFF151920)
val Line = Color(0xFF242A33)
val White = Color(0xFFF3F6F8)
val Muted = Color(0xFF89919D)
val Cyan = Color(0xFF53E6FF)
val Green = Color(0xFF54E39A)


// ============================================================
// ACTIVITY
// ============================================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MainActivityContextHolder.context = this

        setContent {
            SecondSelfApp()
        }
    }
}


object MainActivityContextHolder {
    var context: Context? = null
}


// ============================================================
// APP
// ============================================================

@Composable
fun SecondSelfApp() {

    var screen by remember {
        mutableStateOf("home")
    }

    var insight by remember {
        mutableStateOf<LifeInsight?>(null)
    }

    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Void
        ) {

            when (screen) {

                "home" -> {

                    HomeScreen(
                        onBuild = {
                            screen = "sources"
                        }
                    )
                }


                "sources" -> {

                    DataSourcesScreen(
                        onStart = {
                            screen = "processing"
                        }
                    )
                }


                "processing" -> {

                    ProcessingScreen(
                        onFinished = {

                            val context =
                                MainActivityContextHolder.context

                            if (context != null) {

                                insight =
                                    LifeModelEngine(context)
                                        .buildLifeModel()

                                screen = "model"
                            }
                        }
                    )
                }


                "model" -> {

                    insight?.let {

                        LifeModelScreen(
                            data = it,

                            onDiscovery = {
                                screen = "discovery"
                            },

                            onAsk = {
                                screen = "ask"
                            }
                        )
                    }
                }


                "discovery" -> {

                    insight?.let {

                        DiscoveryScreen(
                            data = it,

                            onBack = {
                                screen = "model"
                            }
                        )
                    }
                }


                "ask" -> {

                    insight?.let {

                        AskSecondSelfScreen(
                            data = it,

                            onBack = {
                                screen = "model"
                            }
                        )
                    }
                }
            }
        }
    }
}


// ============================================================
// HOME
// ============================================================

@Composable
fun HomeScreen(
    onBuild: () -> Unit
) {

    val transition =
        rememberInfiniteTransition(label = "home")

    val pulse by transition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            tween(1800),
            RepeatMode.Reverse
        ),
        label = "pulse"
    )


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
    ) {

        // Ambient glow

        Box(
            modifier = Modifier
                .size(220.dp)
                .scale(pulse)
                .alpha(0.08f)
                .background(
                    Cyan,
                    CircleShape
                )
                .align(Alignment.TopCenter)
        )


        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))


            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(9.dp)
                        .background(
                            Green,
                            CircleShape
                        )
                )

                Spacer(modifier = Modifier.width(9.dp))

                Text(
                    text = "SECOND SELF / LOCAL",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    color = Green
                )
            }


            Spacer(modifier = Modifier.height(70.dp))


            Text(
                text = "YOUR PHONE",
                fontSize = 13.sp,
                letterSpacing = 3.sp,
                color = Muted
            )


            Spacer(modifier = Modifier.height(8.dp))


            Text(
                text = "already knows\npieces of you.",
                fontSize = 39.sp,
                lineHeight = 43.sp,
                fontWeight = FontWeight.Bold,
                color = White
            )


            Spacer(modifier = Modifier.height(20.dp))


            Text(
                text = "Second Self connects them into a private computational model of your life.",
                fontSize = 16.sp,
                lineHeight = 23.sp,
                color = Muted
            )


            Spacer(modifier = Modifier.height(55.dp))


            IntelligenceCore(
                modifier = Modifier.align(
                    Alignment.CenterHorizontally
                )
            )


            Spacer(modifier = Modifier.height(55.dp))


            Button(
                onClick = onBuild,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(17.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Cyan,
                    contentColor = Void
                )
            ) {

                Text(
                    text = "BUILD MY LIFE MODEL",
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }


            Spacer(modifier = Modifier.height(15.dp))


            Text(
                text = "No cloud required • Your data stays local",
                modifier = Modifier.fillMaxWidth(),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                fontSize = 11.sp,
                color = Muted
            )
        }
    }
}


// ============================================================
// INTELLIGENCE CORE
// ============================================================

@Composable
fun IntelligenceCore(
    modifier: Modifier = Modifier
) {

    val transition =
        rememberInfiniteTransition(label = "core")

    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            tween(9000),
            RepeatMode.Restart
        ),
        label = "rotation"
    )

    val pulse by transition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            tween(1400),
            RepeatMode.Reverse
        ),
        label = "corePulse"
    )


    Box(
        modifier = modifier.size(170.dp),
        contentAlignment = Alignment.Center
    ) {

        Canvas(
            modifier = Modifier
                .fillMaxSize()
        ) {

            val center = Offset(
                size.width / 2,
                size.height / 2
            )

            drawCircle(
                color = Cyan.copy(alpha = 0.06f),
                radius = size.minDimension / 2
            )

            drawCircle(
                color = Cyan.copy(alpha = 0.12f),
                radius = size.minDimension / 2.8f
            )

            drawCircle(
                color = Cyan.copy(alpha = 0.35f),
                radius = size.minDimension / 3.5f,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 1.5f
                )
            )

            drawArc(
                color = Cyan,
                startAngle = rotation,
                sweepAngle = 110f,
                useCenter = false,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 2f
                )
            )
        }


        Box(
            modifier = Modifier
                .size(70.dp)
                .scale(pulse)
                .background(
                    Cyan.copy(alpha = 0.15f),
                    CircleShape
                )
                .border(
                    1.dp,
                    Cyan.copy(alpha = 0.8f),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "YOU",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Cyan
            )
        }
    }
}


// ============================================================
// DATA SOURCES
// ============================================================

@Composable
fun DataSourcesScreen(
    onStart: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .padding(24.dp)
    ) {

        Text(
            text = "01 / DATA",
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            color = Cyan
        )


        Spacer(modifier = Modifier.height(18.dp))


        Text(
            text = "What surrounds you",
            fontSize = 31.sp,
            fontWeight = FontWeight.Bold,
            color = White
        )


        Spacer(modifier = Modifier.height(8.dp))


        Text(
            text = "Second Self looks for signals across your existing digital life.",
            fontSize = 14.sp,
            color = Muted
        )


        Spacer(modifier = Modifier.height(30.dp))


        SourceTechCard(
            "DOCUMENTS",
            "Projects • files • information",
            "03"
        )


        SourceTechCard(
            "CALENDAR",
            "Events • deadlines • plans",
            "03"
        )


        SourceTechCard(
            "MESSAGES",
            "People • conversations • commitments",
            "04"
        )


        SourceTechCard(
            "NOTES",
            "Thoughts • tasks • intentions",
            "02"
        )


        Spacer(modifier = Modifier.weight(1f))


        Text(
            text = "LOCAL PROCESSING ENABLED",
            fontSize = 10.sp,
            letterSpacing = 1.5.sp,
            color = Green
        )


        Spacer(modifier = Modifier.height(12.dp))


        Button(
            onClick = onStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(17.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Cyan,
                contentColor = Void
            )
        ) {

            Text(
                text = "START ANALYSIS",
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun SourceTechCard(
    title: String,
    description: String,
    count: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp)
            .border(
                1.dp,
                Line,
                RoundedCornerShape(15.dp)
            )
            .padding(16.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(8.dp)
                .background(
                    Green,
                    CircleShape
                )
        )


        Spacer(modifier = Modifier.width(14.dp))


        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = White
            )

            Text(
                text = description,
                fontSize = 11.sp,
                color = Muted
            )
        }


        Text(
            text = count,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Cyan
        )
    }
}


// ============================================================
// PROCESSING
// ============================================================

@Composable
fun ProcessingScreen(
    onFinished: () -> Unit
) {

    var progress by remember {
        mutableStateOf(0)
    }

    var currentTask by remember {
        mutableStateOf("INITIALIZING PERSONAL CONTEXT")
    }


    LaunchedEffect(Unit) {

        val steps = listOf(

            "READING DOCUMENTS",

            "MAPPING CALENDAR",

            "ANALYSING MESSAGES",

            "READING NOTES",

            "IDENTIFYING PEOPLE",

            "IDENTIFYING PROJECTS",

            "FINDING COMMITMENTS",

            "CONNECTING RELATIONSHIPS",

            "BUILDING PERSONAL CONTEXT",

            "CONSTRUCTING LIFE MODEL"
        )


        for (i in steps.indices) {

            currentTask = steps[i]

            progress =
                ((i + 1) * 100) / steps.size

            delay(430)
        }


        delay(600)

        onFinished()
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .padding(24.dp),

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "02 / COMPUTE",
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            color = Cyan
        )


        Spacer(modifier = Modifier.height(25.dp))


        IntelligenceCore(
            modifier = Modifier.align(
                Alignment.CenterHorizontally
            )
        )


        Spacer(modifier = Modifier.height(35.dp))


        Text(
            text = currentTask,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.2.sp,
            color = White
        )


        Spacer(modifier = Modifier.height(15.dp))


        Text(
            text = "$progress%",
            fontSize = 52.sp,
            fontWeight = FontWeight.Bold,
            color = Cyan
        )


        Spacer(modifier = Modifier.height(18.dp))


        LinearProgressIndicator(
            progress = { progress / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp),
            color = Cyan,
            trackColor = Line
        )


        Spacer(modifier = Modifier.height(22.dp))


        Text(
            text = "EXTRACTING SIGNALS\nCONNECTING RELATIONSHIPS\nBUILDING PERSONAL CONTEXT",
            fontSize = 11.sp,
            lineHeight = 18.sp,
            letterSpacing = 1.sp,
            color = Muted
        )
    }
}


// ============================================================
// LIFE MODEL
// ============================================================

@Composable
fun LifeModelScreen(
    data: LifeInsight,
    onDiscovery: () -> Unit,
    onAsk: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        Text(
            text = "03 / MODEL",
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            color = Cyan
        )


        Spacer(modifier = Modifier.height(14.dp))


        Text(
            text = "I understand\nyou a little better.",
            fontSize = 31.sp,
            lineHeight = 35.sp,
            fontWeight = FontWeight.Bold,
            color = White
        )


        Spacer(modifier = Modifier.height(28.dp))


        ModelTechCard(
            "ACTIVE PROJECT",
            data.project
        )


        ModelTechCard(
            "CONNECTED PEOPLE",
            data.people.joinToString(", ")
        )


        ModelTechCard(
            "UPCOMING",
            data.deadline
        )


        ModelTechCard(
            "POTENTIAL BLOCKER",
            data.blocker
        )


        ModelTechCard(
            "ESTIMATED PROGRESS",
            "${data.progress}%"
        )


        Spacer(modifier = Modifier.height(18.dp))


        Button(
            onClick = onDiscovery,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Cyan,
                contentColor = Void
            )
        ) {

            Text(
                text = "SHOW MY DISCOVERIES",
                fontWeight = FontWeight.Bold
            )
        }


        Spacer(modifier = Modifier.height(10.dp))


        OutlinedButton(
            onClick = onAsk,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Line
            ),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = White
            )
        ) {

            Text(
                text = "ASK SECOND SELF",
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun ModelTechCard(
    label: String,
    value: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),

        shape = RoundedCornerShape(17.dp),

        colors = CardDefaults.cardColors(
            containerColor = Surface
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(17.dp)
        ) {

            Text(
                text = label,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                color = Muted
            )


            Spacer(modifier = Modifier.height(7.dp))


            Text(
                text = value,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = White
            )
        }
    }
}


// ============================================================
// DISCOVERY
// ============================================================

@Composable
fun DiscoveryScreen(
    data: LifeInsight,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        TextButton(
            onClick = onBack
        ) {

            Text(
                text = "← BACK",
                color = Muted
            )
        }


        Spacer(modifier = Modifier.height(15.dp))


        Text(
            text = "04 / REASONING",
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            color = Cyan
        )


        Spacer(modifier = Modifier.height(15.dp))


        Text(
            text = "I found a\nconnection.",
            fontSize = 34.sp,
            lineHeight = 38.sp,
            fontWeight = FontWeight.Bold,
            color = White
        )


        Spacer(modifier = Modifier.height(14.dp))


        Text(
            text = "You're preparing for the ${data.project} presentation.",
            fontSize = 19.sp,
            fontWeight = FontWeight.SemiBold,
            color = Cyan,
            lineHeight = 26.sp
        )


        Spacer(modifier = Modifier.height(12.dp))


        Text(
            text = "You never explicitly told me these pieces of information belonged together.",
            fontSize = 14.sp,
            color = Muted,
            lineHeight = 21.sp
        )


        Spacer(modifier = Modifier.height(30.dp))


        Text(
            text = "EVIDENCE GRAPH",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            color = Muted
        )


        Spacer(modifier = Modifier.height(12.dp))


        data.evidence.forEach {

            EvidenceTechCard(it)

            Spacer(modifier = Modifier.height(9.dp))
        }


        Spacer(modifier = Modifier.height(12.dp))


        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Surface
            )
        ) {

            Column(
                modifier = Modifier.padding(19.dp)
            ) {

                Text(
                    text = "NEXT SIGNAL",
                    fontSize = 10.sp,
                    letterSpacing = 1.5.sp,
                    color = Green
                )


                Spacer(modifier = Modifier.height(9.dp))


                Text(
                    text = "Follow up on ${data.blocker.lowercase()} before the presentation.",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = White
                )
            }
        }
    }
}


@Composable
fun EvidenceTechCard(
    text: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                Line,
                RoundedCornerShape(15.dp)
            )
            .padding(15.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(7.dp)
                .background(
                    Cyan,
                    CircleShape
                )
        )


        Spacer(modifier = Modifier.width(12.dp))


        Text(
            text = text,
            fontSize = 13.sp,
            color = White,
            lineHeight = 19.sp
        )
    }
}


// ============================================================
// ASK SECOND SELF
// ============================================================

@Composable
fun AskSecondSelfScreen(
    data: LifeInsight,
    onBack: () -> Unit
) {

    var answer by remember {

        mutableStateOf(
            "I have built a model from the information available on this device."
        )
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        TextButton(
            onClick = onBack
        ) {

            Text(
                text = "← BACK",
                color = Muted
            )
        }


        Spacer(modifier = Modifier.height(12.dp))


        Text(
            text = "05 / SECOND SELF",
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            color = Cyan
        )


        Spacer(modifier = Modifier.height(15.dp))


        Text(
            text = "Ask me\nanything.",
            fontSize = 35.sp,
            lineHeight = 39.sp,
            fontWeight = FontWeight.Bold,
            color = White
        )


        Spacer(modifier = Modifier.height(25.dp))


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(),

            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(
                containerColor = Surface
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .background(
                                Green,
                                CircleShape
                            )
                    )


                    Spacer(modifier = Modifier.width(9.dp))


                    Text(
                        text = "SECOND SELF",
                        fontSize = 10.sp,
                        letterSpacing = 1.4.sp,
                        color = Green
                    )
                }


                Spacer(modifier = Modifier.height(14.dp))


                Text(
                    text = answer,
                    fontSize = 17.sp,
                    lineHeight = 25.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = White
                )
            }
        }


        Spacer(modifier = Modifier.height(28.dp))


        Text(
            text = "ASK",
            fontSize = 10.sp,
            letterSpacing = 1.5.sp,
            color = Muted
        )


        Spacer(modifier = Modifier.height(12.dp))


        AskButton(
            "What am I working on?"
        ) {

            answer =
                "Your main active focus appears to be ${data.project}."
        }


        AskButton(
            "What's blocking me?"
        ) {

            answer =
                "${data.blocker} appears to be the biggest obstacle connected to your current work."
        }


        AskButton(
            "What's coming up?"
        ) {

            answer =
                "You have an important ${data.project} presentation coming up ${data.deadline}."
        }


        AskButton(
            "How am I progressing?"
        ) {

            answer =
                "Based on the signals I've found, your estimated progress is ${data.progress}%."
        }


        AskButton(
            "Why do you think that?"
        ) {

            answer =
                data.evidence.joinToString(
                    separator = "\n\n• ",
                    prefix = "I connected these signals:\n\n• "
                )
        }


        Spacer(modifier = Modifier.height(20.dp))


        Text(
            text = "Prototype reasoning engine • local context",
            fontSize = 10.sp,
            color = Muted
        )
    }
}


@Composable
fun AskButton(
    text: String,
    onClick: () -> Unit
) {

    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 9.dp),

        shape = RoundedCornerShape(15.dp),

        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Line
        ),

        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = White
        )
    ) {

        Text(
            text = text,
            modifier = Modifier.padding(
                vertical = 5.dp
            ),
            fontSize = 13.sp
        )
    }
}