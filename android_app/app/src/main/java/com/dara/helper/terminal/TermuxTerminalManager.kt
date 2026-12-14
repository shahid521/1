package com.dara.helper.terminal

import java.io.File
import kotlin.concurrent.thread

class TermuxTerminalManager(private val workingDir: String) {

    private var shell: Process? = null
    private var input: java.io.BufferedWriter? = null

    fun initializeSession(onLogUpdate: (String) -> Unit) {
        shell = ProcessBuilder("/system/bin/sh", "-l")
            .directory(File(workingDir))
            .redirectErrorStream(true)
            .start()
        input = shell?.outputStream?.bufferedWriter()

        thread(name = "dara-terminal-output", isDaemon = true) {
            shell?.inputStream?.bufferedReader()?.forEachLine(onLogUpdate)
        }
    }

    fun sendCommand(command: String) {
        try {
            input?.apply {
                write("$command\n")
                flush()
            }
        } catch (_: Exception) {
            // The shell process can close while the app is in the background.
        }
    }
}
