package com.adammcneilly.mclauncher

import app.cash.paparazzi.HtmlReportWriter
import app.cash.paparazzi.Paparazzi
import app.cash.paparazzi.Snapshot
import app.cash.paparazzi.SnapshotHandler
import app.cash.paparazzi.SnapshotVerifier
import app.cash.paparazzi.TestName
import app.cash.paparazzi.detectEnvironment
import app.cash.paparazzi.detectMaxPercentDifferenceDefault
import com.android.ide.common.rendering.api.SessionParams
import sergio.sastre.composable.preview.scanner.android.AndroidPreviewInfo
import sergio.sastre.composable.preview.scanner.core.preview.ComposablePreview

object PaparazziPreviewRule {
    const val UNDEFINED_API_LEVEL = -1
    const val MAX_API_LEVEL = 34

    fun createFor(
        preview: ComposablePreview<AndroidPreviewInfo>,
    ): Paparazzi {
        val previewInfo = preview.previewInfo
        val previewApiLevel = when (previewInfo.apiLevel == UNDEFINED_API_LEVEL) {
            true -> MAX_API_LEVEL
            false -> previewInfo.apiLevel
        }
        return Paparazzi(
            environment = detectEnvironment().copy(compileSdkVersion = previewApiLevel),
            supportsRtl = true,
            showSystemUi = previewInfo.showSystemUi,
            renderingMode = when {
                previewInfo.showSystemUi -> SessionParams.RenderingMode.NORMAL
                previewInfo.widthDp > 0 && previewInfo.heightDp > 0 -> SessionParams.RenderingMode.FULL_EXPAND
                else -> SessionParams.RenderingMode.SHRINK
            },
            snapshotHandler = when (System.getProperty("paparazzi.test.verify")?.toBoolean() == true) {
                true -> PreviewSnapshotVerifier(0.0)
                false -> PreviewHtmlReportWriter()
            },
            maxPercentDifference = detectMaxPercentDifferenceDefault(),
        )
    }
}

private val paparazziTestName = TestName(
    packageName = "Paparazzi",
    className = "Preview",
    methodName = "Test",
)

private class PreviewSnapshotVerifier(
    maxPercentDifference: Double,
) : SnapshotHandler {
    private val snapshotHandler = SnapshotVerifier(
        maxPercentDifference = maxPercentDifference,
    )

    override fun newFrameHandler(
        snapshot: Snapshot,
        frameCount: Int,
        fps: Int,
    ): SnapshotHandler.FrameHandler {
        val newSnapshot = Snapshot(
            name = snapshot.name,
            testName = paparazziTestName,
            timestamp = snapshot.timestamp,
            tags = snapshot.tags,
            file = snapshot.file,
        )
        return snapshotHandler.newFrameHandler(
            snapshot = newSnapshot,
            frameCount = frameCount,
            fps = fps,
        )
    }

    override fun close() {
        snapshotHandler.close()
    }
}

private class PreviewHtmlReportWriter : SnapshotHandler {
    private val snapshotHandler = HtmlReportWriter(
        maxPercentDifference = detectMaxPercentDifferenceDefault(),
    )

    override fun newFrameHandler(
        snapshot: Snapshot,
        frameCount: Int,
        fps: Int,
    ): SnapshotHandler.FrameHandler {
        val newSnapshot = Snapshot(
            name = snapshot.name,
            testName = paparazziTestName,
            timestamp = snapshot.timestamp,
            tags = snapshot.tags,
            file = snapshot.file,
        )
        return snapshotHandler.newFrameHandler(
            snapshot = newSnapshot,
            frameCount = frameCount,
            fps = fps,
        )
    }

    override fun close() {
        snapshotHandler.close()
    }
}
