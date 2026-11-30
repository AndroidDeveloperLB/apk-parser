package net.dongliu.apk.parser.bean

import java.io.Serializable

/**
 * Android adaptive icon, from android 8.0
 */
class AdaptiveIcon(
    /**
     * The foreground icon
     */
    @JvmField
    val foreground: Icon?,
    /**
     * The background icon
     */
    @JvmField
    val background: Icon?
) : IconFace, Serializable {

    override val isFile: Boolean
        get() = (foreground != null && foreground.isFile)

    override val data: ByteArray?
        get() = foreground?.data

    override val path: String?
        get() = foreground?.path

    override fun toString(): String {
        return "AdaptiveIcon{" +
                "foreground=" + foreground +
                ", background=" + background +
                '}'
    }

    companion object {
        @Suppress("unused")
        private const val serialVersionUID = 4185750290211529320L
    }
}
