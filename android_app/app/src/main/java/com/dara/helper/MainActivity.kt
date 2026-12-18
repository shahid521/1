package com.dara.helper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dara.helper.terminal.TermuxTerminalManager
import com.dara.helper.ui.PackageList
import com.dara.helper.ui.TermuxConsoleDrawer

class MainActivity : ComponentActivity() {

    private lateinit var terminalManager: TermuxTerminalManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val workingDir = filesDir.absolutePath
        terminalManager = TermuxTerminalManager(workingDir)

        setContent {
            var terminalOutput by remember { mutableStateOf("") }

            LaunchedEffect(Unit) {
                terminalManager.initializeSession { line ->
                    terminalOutput = (terminalOutput + "\n" + line).trimStart()
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
                    .padding(16.dp)
            ) {
                Text(
                    text = "DARA HELPER TOOL",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Box(modifier = Modifier.weight(1f)) {
                    PackageList(onPushClicked = { pkgName ->
                        terminalManager.sendCommand("echo '[EXEC] Merging $pkgName.ba and $pkgName.lm...'")
                        terminalManager.sendCommand("cat $workingDir/$pkgName.ba $workingDir/$pkgName.lm > $workingDir/$pkgName.tar.gz")
                        terminalManager.sendCommand("echo '[EXTR] Unpacking payload archive...'")
                        terminalManager.sendCommand("tar -xzf $workingDir/$pkgName.tar.gz -C $workingDir/")
                        terminalManager.sendCommand("rm $workingDir/$pkgName.tar.gz")
                        terminalManager.sendCommand("echo '[OK] Operation complete.'")
                    })
                }

                TermuxConsoleDrawer(terminalOutput = terminalOutput)
            }
        }
    }
}
