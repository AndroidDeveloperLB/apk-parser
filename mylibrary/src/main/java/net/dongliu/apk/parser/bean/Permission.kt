package net.dongliu.apk.parser.bean

/**
 * permission provided by the app
 *
 * @author Liu Dong
 */
class Permission(
    @JvmField val name: String?,
    @JvmField val label: String?,
    @JvmField val icon: String?,
    @JvmField val description: String?,
    @JvmField val group: String?,
    @JvmField val protectionLevel: String?
)
