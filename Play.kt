package com.example.mastermind

//import android.annotation.SuppressLint
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.RectangleShape
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.unit.Dp
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavHostController
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.launch
//
//// Constants
//val colorPool = listOf(Color.Red, Color.Blue, Color.Green, Color.Yellow, Color.Magenta, Color.Cyan)
//val answer = List(4) { colorPool.random() }
//
//data class AttemptScore(val blacks: Int, val whites: Int)
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun Play(navController: NavHostController) {
//    val context = LocalContext.current
//    val numAttempts = SettingsManager.getNumAttempts(context)
//
//    val attempts = remember {
//        List(numAttempts) { mutableStateListOf<Color?>(null, null, null, null) }
//    }
//    val scores = remember { MutableList(numAttempts) { AttemptScore(0, 0) } }
//    var attemptCount by remember { mutableStateOf(0) }
//
//    val snackbarHostState = remember { SnackbarHostState() }
//    val scope = rememberCoroutineScope()
//
//    Scaffold(
//        snackbarHost = { SnackbarHost(snackbarHostState) },
//        topBar = { TopBar(navController, snackbarHostState, scope) },
//        bottomBar = { BottomBar(attempts, attemptCount, navController, scores) { attemptCount = it } }
//    ) { paddingValues ->
//        GameBoard(attempts, scores, Modifier.padding(paddingValues))
//    }
//}
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun TopBar(navController: NavHostController, snackbarHostState: SnackbarHostState, scope: CoroutineScope) {
//    TopAppBar(
//        colors = TopAppBarDefaults.topAppBarColors(
//            containerColor = MaterialTheme.colorScheme.primaryContainer,
//            titleContentColor = MaterialTheme.colorScheme.primary
//        ),
//        navigationIcon = {
//            Button(onClick = { navController.navigateUp() }) { Text("Back") }
//        },
//        title = {
//            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
//                Text("SCORE")
//            }
//        },
//        actions = {
//            Button(onClick = {
//                scope.launch {
//                    snackbarHostState.showSnackbar("Answer: ${getAnswerString(answer)}")
//                }
//            }) { Text("Stats") }
//        }
//    )
//}
//
//@Composable
//fun BottomBar(
//    attempts: List<MutableList<Color?>>,
//    attemptCount: Int,
//    navController: NavHostController,
//    scores: MutableList<AttemptScore>,
//    onAttemptCountChange: (Int) -> Unit
//) {
//    BottomAppBar {
//        Row(
//            modifier = Modifier.fillMaxWidth().padding(8.dp),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            ColorPicker(attempts[attemptCount])
//
//            Button(
//                onClick = {
//                    val score = calculateScore(attempts[attemptCount], answer)
//                    scores[attemptCount] = score
//
//                    if (score.blacks == 4) {
//                        navController.navigate("Win")
//                    } else if (attemptCount < attempts.size - 1) {
//                        onAttemptCountChange(attemptCount + 1)
//                    }
//                }
//            ) {
//                Text("Enter")
//            }
//        }
//    }
//}
//
//@Composable
//fun ColorPicker(attempt: MutableList<Color?>) {
//    var currentSpot by remember { mutableStateOf(0) }
//
//    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
//        colorPool.forEach { color ->
//            ColorCircle(color) {
//                attempt[currentSpot] = color
//                if (currentSpot < 3) currentSpot++
//            }
//        }
//    }
//}
//
//@Composable
//fun GameBoard(attempts: List<List<Color?>>, scores: List<AttemptScore>, modifier: Modifier = Modifier) {
//    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
//        val rowHeight = maxHeight / attempts.size
//
//        LazyColumn(modifier = Modifier.fillMaxSize()) {
//            items(attempts.size) { index ->
//                AttemptRow(
//                    colors = attempts[index].toTypedArray(),
//                    rowHeight = rowHeight,
//                    score = scores[index]
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun AttemptRow(colors: Array<Color?>, rowHeight: Dp, score: AttemptScore) {
//    Card(
//        modifier = Modifier.fillMaxWidth().height(rowHeight).padding(vertical = 4.dp),
//        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
//    ) {
//        Row(
//            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
//            horizontalArrangement = Arrangement.SpaceBetween,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
//                colors.forEach { color ->
//                    ColorSquare(color, Modifier.size(rowHeight - 8.dp))
//                }
//            }
//            ScoreDisplay(score)
//        }
//    }
//}
//
//@Composable
//fun ScoreDisplay(score: AttemptScore) {
//    val pegs = buildList {
//        repeat(score.blacks) { add(Color.Black) }
//        repeat(score.whites) { add(Color.White) }
//        repeat(4 - score.blacks - score.whites) { add(Color.LightGray) }
//    }
//
//    Row(
//        horizontalArrangement = Arrangement.spacedBy(4.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        pegs.forEach { pegColor ->
//            Box(modifier = Modifier.size(14.dp).background(pegColor, CircleShape))
//        }
//    }
//}
//
//@Composable
//fun ColorSquare(color: Color?, modifier: Modifier = Modifier) {
//    Box(modifier = modifier.background(color ?: Color.Gray, RectangleShape))
//}
//
//@Composable
//fun ColorCircle(color: Color, onClick: () -> Unit) {
//    Box(
//        modifier = Modifier
//            .size(40.dp)
//            .background(color, CircleShape)
//            .clickable { onClick() }
//    )
//}
//
//fun calculateScore(attempt: List<Color?>, answer: List<Color>): AttemptScore {
//    if (attempt.any { it == null }) return AttemptScore(0, 0)
//
//    val attemptColors = attempt.map { it!! }
//    var blacks = 0
//    val unmatchedAttempt = mutableListOf<Color>()
//    val unmatchedAnswer = mutableListOf<Color>()
//
//    for (i in 0..3) {
//        if (attemptColors[i] == answer[i]) {
//            blacks++
//        } else {
//            unmatchedAttempt += attemptColors[i]
//            unmatchedAnswer += answer[i]
//        }
//    }
//
//    var whites = 0
//    val tempAnswer = unmatchedAnswer.toMutableList()
//
//    for (color in unmatchedAttempt) {
//        if (tempAnswer.contains(color)) {
//            whites++
//            tempAnswer.remove(color)
//        }
//    }
//
//    return AttemptScore(blacks, whites)
//}
//
//fun getAnswerString(answer: List<Color>): String {
//    return answer.joinToString(", ") { color ->
//        when (color) {
//            Color.Red -> "Red"
//            Color.Blue -> "Blue"
//            Color.Green -> "Green"
//            Color.Yellow -> "Yellow"
//            Color.Magenta -> "Magenta"
//            Color.Cyan -> "Cyan"
//            else -> "Unknown"
//        }
//    }
//}


import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Divider
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit

//
//
//data class GameState(
//    val secret: List<Color>,
//    val guesses: List<Guess>,
//    val currentGuess: List<Color>,
//    val isWon: Boolean,
//    val isLost: Boolean
//)
//
//data class Guess(
//    val colors: List<Color>,
//    val feedback: Feedback
//)
//
//data class Feedback(
//    val exactMatches: Int,
//    val colorMatches: Int
//)
//
//@Composable
//fun Play(navController: NavHostController) {
//    val colors = listOf(
//        Color.Red,
//        Color.Yellow,
//        Color.Green,
//        Color.Blue,
//        Color(0xFFFF9800), // Orange
//        Color.Magenta
//    )
//
//    var gameState by remember { mutableStateOf(startNewGame(colors)) }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFFF5F5F5))
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        // Header
//        Text(
//            "MASTERMIND",
//            fontSize = 28.sp,
//            fontWeight = FontWeight.Bold,
//            color = Color(0xFF333333),
//            modifier = Modifier.padding(vertical = 8.dp)
//        )
//
//        // Score and attempts
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 8.dp),
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            Text(
//                "Score",
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Medium,
//                color = Color(0xFF666666)
//            )
//            Text(
//                "Attempts: ${gameState.guesses.size} / 10",
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Bold,
//                color = if (gameState.guesses.size >= 8) Color(0xFFFF5252) else Color(0xFF4CAF50)
//            )
//        }
//
//        Divider(modifier = Modifier.padding(vertical = 8.dp))
//
//        // How to Play
//        Card(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 8.dp)
//                .background(Color.White)
//        ) {
//            Column(modifier = Modifier.padding(12.dp)) {
//                Text(
//                    "How to Play",
//                    fontSize = 14.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color(0xFF333333)
//                )
//                Text(
//                    "Pick 4 colors and hit enter.",
//                    fontSize = 12.sp,
//                    color = Color(0xFF666666),
//                    modifier = Modifier.padding(top = 4.dp)
//                )
//            }
//        }
//
//        // Game board - all 10 rows
//        Card(
//            modifier = Modifier
//                .fillMaxWidth()
//                .weight(1f)
//                .background(Color.White)
//        ) {
//            LazyColumn(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(16.dp),
//                verticalArrangement = Arrangement.spacedBy(8.dp)
//            ) {
//                // Show all 10 rows
//                itemsIndexed(List(10) { it }) { index, _ ->
//                    if (index < gameState.guesses.size) {
//                        // Completed guess
//                        GameRow(
//                            colors = gameState.guesses[index].colors,
//                            feedback = gameState.guesses[index].feedback,
//                            isActive = false,
//                            onClick = {}
//                        )
//                    } else if (index == gameState.guesses.size && !gameState.isWon && !gameState.isLost) {
//                        // Current guess row
//                        GameRow(
//                            colors = gameState.currentGuess,
//                            feedback = null,
//                            isActive = true,
//                            onClick = { slotIndex ->
//                                val newGuess = gameState.currentGuess.toMutableList()
//                                newGuess[slotIndex] = Color.Transparent
//                                gameState = gameState.copy(currentGuess = newGuess)
//                            }
//                        )
//                    } else {
//                        // Empty row
//                        GameRow(
//                            colors = List(4) { Color.Transparent },
//                            feedback = null,
//                            isActive = false,
//                            onClick = {}
//                        )
//                    }
//                }
//            }
//        }
//
//        // Submit button
//        if (!gameState.isWon && !gameState.isLost) {
//            Button(
//                onClick = {
//                    if (gameState.currentGuess.all { it != Color.Transparent }) {
//                        gameState = submitGuess(gameState)
//                    }
//                },
//                enabled = gameState.currentGuess.all { it != Color.Transparent },
//                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(vertical = 8.dp)
//            ) {
//                Text("ENTER", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
//            }
//        }
//
//        // Color palette
//        ColorPaletteGrid(
//            colors = colors,
//            onColorSelect = { color ->
//                if (!gameState.isWon && !gameState.isLost) {
//                    val emptyIndex = gameState.currentGuess.indexOfFirst { it == Color.Transparent }
//                    if (emptyIndex != -1) {
//                        val newGuess = gameState.currentGuess.toMutableList()
//                        newGuess[emptyIndex] = color
//                        gameState = gameState.copy(currentGuess = newGuess)
//                    }
//                }
//            }
//        )
//
//        // Win/Lose dialog
//        if (gameState.isWon || gameState.isLost) {
//            AlertDialog(
//                onDismissRequest = {},
//                title = {
//                    Text(
//                        if (gameState.isWon) "YOU WON" else "GAME OVER",
//                        textAlign = TextAlign.Center,
//                        modifier = Modifier.fillMaxWidth()
//                    )
//                },
//                text = {
//                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//                        Text(
//                            if (gameState.isWon)
//                                "You guessed the correct pattern"
//                            else
//                                "Better luck next time!",
//                            textAlign = TextAlign.Center
//                        )
//                        Spacer(modifier = Modifier.height(16.dp))
//                        Text("The secret was:", fontWeight = FontWeight.Bold)
//                        Row(
//                            horizontalArrangement = Arrangement.spacedBy(8.dp),
//                            modifier = Modifier.padding(vertical = 8.dp)
//                        ) {
//                            gameState.secret.forEach { color ->
//                                Box(
//                                    modifier = Modifier
//                                        .size(40.dp)
//                                        .clip(CircleShape)
//                                        .background(color)
//                                        .border(2.dp, Color.Black, CircleShape)
//                                )
//                            }
//                        }
//                    }
//                },
//                confirmButton = {
//                    Button(
//                        onClick = { gameState = startNewGame(colors) },
//                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
//                    ) {
//                        Text("NEW GAME")
//                    }
//                }
//            )
//        }
//    }
//}
//
//@Composable
//fun AlertDialog(
//    onDismissRequest: () -> Unit,
//    title: @Composable () -> Unit,
//    text: @Composable () -> Unit,
//    confirmButton: @Composable () -> Unit
//) {
//    TODO("Not yet implemented")
//}
//
//@Composable
//fun GameRow(
//    colors: List<Color>,
//    feedback: Feedback?,
//    isActive: Boolean,
//    onClick: (Int) -> Unit
//) {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .background(if (isActive) Color(0xFFE3F2FD) else Color.Transparent)
//            .padding(8.dp),
//        horizontalArrangement = Arrangement.SpaceBetween,
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        // Color slots
//        Row(
//            horizontalArrangement = Arrangement.spacedBy(12.dp),
//            modifier = Modifier.weight(1f)
//        ) {
//            colors.forEachIndexed { index, color ->
//                Box(
//                    modifier = Modifier
//                        .size(45.dp)
//                        .clip(CircleShape)
//                        .background(
//                            if (color == Color.Transparent) Color.White else color
//                        )
//                        .border(
//                            2.dp,
//                            if (color == Color.Transparent) Color.LightGray else Color.Black,
//                            CircleShape
//                        )
//                        .clickable(enabled = isActive) { onClick(index) }
//                )
//            }
//        }
//
//        // Feedback pegs (2x2 grid)
//        Box(
//            modifier = Modifier
//                .size(50.dp)
//                .background(Color(0xFFF0F0F0))
//                .border(1.dp, Color.LightGray)
//        ) {
//            if (feedback != null) {
//                Column(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.SpaceEvenly,
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Row(
//                        horizontalArrangement = Arrangement.SpaceEvenly,
//                        modifier = Modifier.fillMaxWidth()
//                    ) {
//                        FeedbackPeg(if (feedback.exactMatches > 0) Color.Black else null)
//                        FeedbackPeg(if (feedback.exactMatches > 1) Color.Black else if (feedback.colorMatches > 0) Color.White else null)
//                    }
//                    Row(
//                        horizontalArrangement = Arrangement.SpaceEvenly,
//                        modifier = Modifier.fillMaxWidth()
//                    ) {
//                        FeedbackPeg(if (feedback.exactMatches > 2) Color.Black else if (feedback.colorMatches > 1) Color.White else null)
//                        FeedbackPeg(if (feedback.exactMatches > 3) Color.Black else if (feedback.colorMatches > 2) Color.White else null)
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun FeedbackPeg(color: Color?) {
//    Box(
//        modifier = Modifier
//            .size(10.dp)
//            .clip(CircleShape)
//            .background(color ?: Color.Transparent)
//            .then(
//                if (color == Color.White) Modifier.border(1.dp, Color.Gray, CircleShape)
//                else Modifier
//            )
//    )
//}
//
//@Composable
//fun ColorPaletteGrid(colors: List<Color>, onColorSelect: (Color) -> Unit) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .background(Color.White)
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            // First row - 3 colors
//            Row(
//                horizontalArrangement = Arrangement.SpaceEvenly,
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                colors.take(3).forEach { color ->
//                    Box(
//                        modifier = Modifier
//                            .size(60.dp)
//                            .clip(CircleShape)
//                            .background(color)
//                            .border(3.dp, Color.Black, CircleShape)
//                            .clickable { onColorSelect(color) }
//                    )
//                }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Second row - 3 colors
//            Row(
//                horizontalArrangement = Arrangement.SpaceEvenly,
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                colors.drop(3).forEach { color ->
//                    Box(
//                        modifier = Modifier
//                            .size(60.dp)
//                            .clip(CircleShape)
//                            .background(color)
//                            .border(3.dp, Color.Black, CircleShape)
//                            .clickable { onColorSelect(color) }
//                    )
//                }
//            }
//        }
//    }
//}
//
//fun startNewGame(colors: List<Color>): GameState {
//    return GameState(
//        secret = List(4) { colors.random() },
//        guesses = emptyList(),
//        currentGuess = List(4) { Color.Transparent },
//        isWon = false,
//        isLost = false
//    )
//}
//
//fun submitGuess(gameState: GameState): GameState {
//    val feedback = calculateFeedback(gameState.currentGuess, gameState.secret)
//    val newGuess = Guess(gameState.currentGuess, feedback)
//    val newGuesses = gameState.guesses + newGuess
//
//    val isWon = feedback.exactMatches == 4
//    val isLost = newGuesses.size >= 10 && !isWon
//
//    return gameState.copy(
//        guesses = newGuesses,
//        currentGuess = List(4) { Color.Transparent },
//        isWon = isWon,
//        isLost = isLost
//    )
//}
//
//fun calculateFeedback(guess: List<Color>, secret: List<Color>): Feedback {
//    val exactMatches = guess.zip(secret).count { (g, s) -> g == s }
//
//    val guessCounts = guess.groupingBy { it }.eachCount().toMutableMap()
//    val secretCounts = secret.groupingBy { it }.eachCount().toMutableMap()
//
//    var totalMatches = 0
//    guessCounts.keys.forEach { color ->
//        totalMatches += minOf(guessCounts[color] ?: 0, secretCounts[color] ?: 0)
//    }
//
//    val colorMatches = totalMatches - exactMatches
//
//    return Feedback(exactMatches, colorMatches)
//}

data class GameState(
    val secret: List<Color>,
    val guesses: List<Guess>,
    val currentGuess: List<Color>,
    val isWon: Boolean,
    val isLost: Boolean
)

data class Guess(
    val colors: List<Color>,
    val feedback: Feedback
)

data class Feedback(
    val exactMatches: Int,
    val colorMatches: Int
)

@Composable
fun Play(navController: NavHostController) {
    val colors = listOf(
        Color.Red,
        Color.Yellow,
        Color.Green,
        Color.Blue,
        Color(0xFFFF9800), // Orange
        Color.Magenta
    )

    var gameState by remember { mutableStateOf(startNewGame(colors)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            "MASTERMIND",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF333333),
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // Score and attempts
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Score",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF666666)
            )
            Text(
                "Attempts: ${gameState.guesses.size} / 10",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (gameState.guesses.size >= 8) Color(0xFFFF5252) else Color(0xFF4CAF50)
            )
        }

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        // How to Play
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .background(Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    "How to Play",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Text(
                    "Pick 4 colors and hit enter.",
                    fontSize = 12.sp,
                    color = Color(0xFF666666),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Game board - all 10 rows
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.White)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Show all 10 rows
                itemsIndexed(List(10) { it }) { index, _ ->
                    if (index < gameState.guesses.size) {
                        // Completed guess
                        GameRow(
                            colors = gameState.guesses[index].colors,
                            feedback = gameState.guesses[index].feedback,
                            isActive = false,
                            onClick = {}
                        )
                    } else if (index == gameState.guesses.size && !gameState.isWon && !gameState.isLost) {
                        // Current guess row
                        GameRow(
                            colors = gameState.currentGuess,
                            feedback = null,
                            isActive = true,
                            onClick = { slotIndex ->
                                val newGuess = gameState.currentGuess.toMutableList()
                                newGuess[slotIndex] = Color.Transparent
                                gameState = gameState.copy(currentGuess = newGuess)
                            }
                        )
                    } else {
                        // Empty row
                        GameRow(
                            colors = List(4) { Color.Transparent },
                            feedback = null,
                            isActive = false,
                            onClick = {}
                        )
                    }
                }
            }
        }

        // Submit button
        if (!gameState.isWon && !gameState.isLost) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val lastFilledIndex = gameState.currentGuess.indexOfLast { it != Color.Transparent }
                        if (lastFilledIndex != -1) {
                            val newGuess = gameState.currentGuess.toMutableList()
                            newGuess[lastFilledIndex] = Color.Transparent
                            gameState = gameState.copy(currentGuess = newGuess)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5722)),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("BACKSPACE", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        if (gameState.currentGuess.all { it != Color.Transparent }) {
                            gameState = submitGuess(gameState)
                        }
                    },
                    enabled = gameState.currentGuess.all { it != Color.Transparent },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("ENTER", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Color palette
        ColorPaletteGrid(
            colors = colors,
            onColorSelect = { color ->
                if (!gameState.isWon && !gameState.isLost) {
                    val emptyIndex = gameState.currentGuess.indexOfFirst { it == Color.Transparent }
                    if (emptyIndex != -1) {
                        val newGuess = gameState.currentGuess.toMutableList()
                        newGuess[emptyIndex] = color
                        gameState = gameState.copy(currentGuess = newGuess)
                    }
                }
            }
        )

        // Win/Lose dialog
        if (gameState.isWon || gameState.isLost) {
            AlertDialog(
                onDismissRequest = {},
                title = {
                    Text(
                        if (gameState.isWon) "YOU WON" else "GAME OVER",
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                text = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            if (gameState.isWon)
                                "You guessed the correct pattern"
                            else
                                "Better luck next time!",
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("The secret was:", fontWeight = FontWeight.Bold)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            gameState.secret.forEach { color ->
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .border(2.dp, Color.Black, CircleShape)
                                )
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { gameState = startNewGame(colors) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                    ) {
                        Text("NEW GAME")
                    }
                }
            )
        }
    }
}

@Composable
fun AlertDialog(
    onDismissRequest: () -> Unit,
    title: @Composable () -> Unit,
    text: @Composable () -> Unit,
    confirmButton: @Composable () -> Unit
) {
    TODO("Not yet implemented")
}

@Composable
fun Text(x0: String, fontSize: TextUnit, fontWeight: FontWeight, color: Color, modifier: Modifier) {
    TODO("Not yet implemented")
}

@Composable
fun GameRow(
    colors: List<Color>,
    feedback: Feedback?,
    isActive: Boolean,
    onClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isActive) Color(0xFFE3F2FD) else Color.Transparent)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Color slots
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            colors.forEachIndexed { index, color ->
                Box(
                    modifier = Modifier
                        .size(45.dp)
                        .clip(CircleShape)
                        .background(
                            if (color == Color.Transparent) Color.White else color
                        )
                        .border(
                            2.dp,
                            if (color == Color.Transparent) Color.LightGray else Color.Black,
                            CircleShape
                        )
                        .clickable(enabled = isActive) { onClick(index) }
                )
            }
        }

        // Feedback pegs (2x2 grid)
        Box(
            modifier = Modifier
                .size(50.dp)
                .background(Color(0xFFF0F0F0))
                .border(1.dp, Color.LightGray)
        ) {
            if (feedback != null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        FeedbackPeg(if (feedback.exactMatches > 0) Color.Black else null)
                        FeedbackPeg(if (feedback.exactMatches > 1) Color.Black else if (feedback.colorMatches > 0) Color.White else null)
                    }
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        FeedbackPeg(if (feedback.exactMatches > 2) Color.Black else if (feedback.colorMatches > 1) Color.White else null)
                        FeedbackPeg(if (feedback.exactMatches > 3) Color.Black else if (feedback.colorMatches > 2) Color.White else null)
                    }
                }
            }
        }
    }
}

@Composable
fun FeedbackPeg(color: Color?) {
    Box(
        modifier = Modifier
            .size(10.dp)
            .clip(CircleShape)
            .background(color ?: Color.Transparent)
            .then(
                if (color == Color.White) Modifier.border(1.dp, Color.Gray, CircleShape)
                else Modifier
            )
    )
}

@Composable
fun ColorPaletteGrid(colors: List<Color>, onColorSelect: (Color) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // First row - 3 colors
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                colors.take(3).forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(3.dp, Color.Black, CircleShape)
                            .clickable { onColorSelect(color) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Second row - 3 colors
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                colors.drop(3).forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(3.dp, Color.Black, CircleShape)
                            .clickable { onColorSelect(color) }
                    )
                }
            }
        }
    }
}

fun startNewGame(colors: List<Color>): GameState {
    return GameState(
        secret = List(4) { colors.random() },
        guesses = emptyList(),
        currentGuess = List(4) { Color.Transparent },
        isWon = false,
        isLost = false
    )
}

fun submitGuess(gameState: GameState): GameState {
    val feedback = calculateFeedback(gameState.currentGuess, gameState.secret)
    val newGuess = Guess(gameState.currentGuess, feedback)
    val newGuesses = gameState.guesses + newGuess

    val isWon = feedback.exactMatches == 4
    val isLost = newGuesses.size >= 10 && !isWon

    return gameState.copy(
        guesses = newGuesses,
        currentGuess = List(4) { Color.Transparent },
        isWon = isWon,
        isLost = isLost
    )
}

fun calculateFeedback(guess: List<Color>, secret: List<Color>): Feedback {
    val exactMatches = guess.zip(secret).count { (g, s) -> g == s }

    val guessCounts = guess.groupingBy { it }.eachCount().toMutableMap()
    val secretCounts = secret.groupingBy { it }.eachCount().toMutableMap()

    var totalMatches = 0
    guessCounts.keys.forEach { color ->
        totalMatches += minOf(guessCounts[color] ?: 0, secretCounts[color] ?: 0)
    }

    val colorMatches = totalMatches - exactMatches

    return Feedback(exactMatches, colorMatches)
}