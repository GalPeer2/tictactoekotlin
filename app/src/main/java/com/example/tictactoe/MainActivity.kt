package com.example.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TicTacToeTheme {
                TicTacToeScreen()
            }
        }
    }
}

@Composable
fun TicTacToeScreen(viewModel: TicTacToeViewModel = viewModel()) {
    val state = viewModel.state
    Scaffold(
        topBar = { TicTacToeTopBar() }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF5F5F5)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            GameBoard(
                board = state.board,
                onCellClick = { index -> viewModel.onCellClick(index) }
            )

            Spacer(modifier = Modifier.weight(1f))

            GameControls(
                isXTurn = state.isXTurn,
                winner = state.winner,
                isDraw = state.isDraw,
                onReset = { viewModel.resetGame() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicTacToeTopBar() {
    CenterAlignedTopAppBar(
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "TicTacToe",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
                Text(
                    text = stringResource(R.string.subtitle),
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications")
            }
        }
    )
}

@Composable
fun GameBoard(
    board: Array<String>,
    onCellClick: (Int) -> Unit
) {
    Box(
        modifier = Modifier
            .size(320.dp)
            .padding(16.dp)
            .background(Color.White, RoundedCornerShape(8.dp))
            .padding(8.dp)
    ) {
        Column {
            repeat(3) { row ->
                Row {
                    repeat(3) { col ->
                        val index = row * 3 + col
                        GameCell(
                            value = board[index],
                            onClick = { onCellClick(index) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GameCell(
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .background(Color(0xFFF0F0F0), RoundedCornerShape(4.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (value != "") {
            Text(
                text = value,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = if (value == "X") Color.Red else Color.Blue
            )
        }
    }
}

@Composable
fun GameControls(
    isXTurn: Boolean,
    winner: String?,
    isDraw: Boolean,
    onReset: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TurnSection(isXTurn, winner, isDraw)

            Spacer(modifier = Modifier.height(16.dp))

            StatusSection(winner, isDraw)

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onReset,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF004DFF))
            ) {
                Text(
                    text = stringResource(R.string.new_game),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TurnSection(isXTurn: Boolean, winner: String?, isDraw: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        TurnIndicator(
            label = stringResource(R.string.x_turn),
            isActive = isXTurn && winner == null && !isDraw,
            activeColor = Color.Red
        )
        TurnIndicator(
            label = stringResource(R.string.o_turn),
            isActive = !isXTurn && winner == null && !isDraw,
            activeColor = Color.Blue
        )
    }
}

@Composable
fun StatusSection(winner: String?, isDraw: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StatusText(
            text = stringResource(R.string.x_wins),
            isHighlighted = winner == "X",
            highlightColor = Color.Red
        )
        StatusText(
            text = stringResource(R.string.o_wins),
            isHighlighted = winner == "O",
            highlightColor = Color.Blue
        )
        StatusText(
            text = stringResource(R.string.draw),
            isHighlighted = isDraw,
            highlightColor = Color.Gray
        )
    }
}

@Composable
fun StatusText(text: String, isHighlighted: Boolean, highlightColor: Color = Color.Blue) {
    Text(
        text = text,
        color = if (isHighlighted) highlightColor else Color.Gray,
        fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}

@Composable
fun TurnIndicator(label: String, isActive: Boolean, activeColor: Color = Color.Black) {
    Text(
        text = label,
        fontSize = 18.sp,
        fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
        color = if (isActive) activeColor else Color.Gray
    )
}
