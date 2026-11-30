package net.dongliu.apk.parser.bean

/**
 * Icon path, and density
 */
class IconPath @JvmOverloads constructor(
    /**
     * The icon path in apk file
     */
    @JvmField
    val path: String?,
    /**
     * Return the density this icon for. 0 means default icon.
     * see [net.dongliu.apk.parser.struct.resource.Densities] for more density values.
     */
    @JvmField
    val density: Int,
    /**
     * The attribute name from which this icon was extracted (e.g. "icon", "roundIcon", "activity-icon")
     */
    @JvmField
    val attrName: String? = null
) {
    override fun toString(): String {
        return "IconPath{" +
                "path='" + path + '\'' +
                ", density=" + density +
                ", attrName='" + attrName + '\'' +
                '}'
    }
}
