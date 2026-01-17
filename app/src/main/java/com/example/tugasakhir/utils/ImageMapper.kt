package com.example.tugasakhir.utils

object ImageMapper {

    private val sparePartImages = mapOf(
        // Kompresor AC
        "kompresor" to listOf(
            "https://agamacmobil.com/wp-content/uploads/2023/05/photo_2023-05-15_14-08-38.jpg",
            "https://imgx.gridoto.com/crop/0x0:0x0/700x465/filters:watermark(file/2017/gridoto/img/watermark_otomotifnet.png,5,5,60)/photo/2023/08/30/img20230812132250_copy_1600x1199-20230830023050.jpg",
            "https://www.doktermobil.com/wp-content/uploads/2023/05/Pakai-Kompresor-AC-Mobil-Bekas-2048x1536.jpg.webp" +
                    " "
        ),

        // Evaporator
        "evaporator" to listOf(
            "https://auto2000.co.id/berita-dan-tips/_next/image?url=https%3A%2F%2Fastradigitaldigiroomuat.blob.core.windows.net%2Fstorage-uat-001%2FFungsi_Evaporator_AC_Mobil.jpg&w=1024&q=75",
            "https://asset.kompas.com/crops/wTXt-W2VN_0ECUXcTAQasLBjMJE=/37x0:547x340/1200x800/data/photo/2019/07/09/3502346295.jpg",
            "https://i2.wp.com/rotarybintaro.co.id/wp-content/uploads/2016/12/EVAPORATOR-CHEVROLET-ORLANDO-2.jpg?fit=600%2C600"
        ),

        // Condenser / Kondensor
        "condenser" to listOf(
            "https://www.suzuki.co.id/uploads/image/146059564_s.webp",
            "https://imgx.gridoto.com/crop/0x107:1061x1010/700x465/photo/2023/06/20/screenshot_2023-06-20-03-14-32-3-20230620031518.jpg",
            "https://www.hyundai.com/content/dam/hyundai/id/id/images/local/Hyundai_Fungsi_dan_Cara_Merawat_Kondensor_AC_Mobil_yang_Benar_03.jpg"
        ),

        // Filter AC
        "filter" to listOf(
            "https://primaac.co.id/wp-content/uploads/2024/02/DI145520-40103D-CAF-AVANZAXENIA-1.3-1.5-2011-NOWRUSHTERIOS-1.5-2018-NOW-DENSO4-600x600.png",
            "https://bravomotor.id/wp-content/uploads/2025/04/rec60qwKwfiweo267-1024x1024.jpg.webp"
        ),

        // Blower Motor
        "blower" to listOf(
            "https://suzukicdn.com/uploads/news/blower_AC_mobil.webp",
            "https://www.unopart.id/image-product/img37218-1717564932.jpg"
        ),

        "freon" to listOf(
            "https://agamacmobil.com/wp-content/uploads/2023/07/IMG_20230721_092353-768x1024.jpg",
            "https://image.indonetwork.co.id/products/thumbs/350x350/2014/07/16/85e9cd27dd3d945807a16f0c97f10276.jpg"
        ),

        "belt" to listOf(
            "https://imgx.gridoto.com/crop/0x0:0x0/700x465/filters:watermark(file/2017/gridoto/img/watermark.png,5,5,60)/photo/gridoto/2018/01/12/1453204540.jpg",
            "https://ae-pic-a1.aliexpress-media.com/kf/S77747785f7624cdab158788476dfd622Y.jpg"
        ),

        "selang" to listOf(
            "https://imgx.gridoto.com/crop/0x0:0x0/700x465/filters:watermark(file/2017/gridoto/img/watermark_otomotifnet.png,5,5,60)/photo/2024/03/21/pipa-ac-sanden-aftermarket-3-d-20240321092319.jpg",
            "https://s.alicdn.com/@sc04/kf/H1071d7201e874c1488d3540da8f0f32aC.png?avif=close&webp=close"
        ),

        "expansion" to listOf(
            "https://astraotoshop.com/_next/image?url=https%3A%2F%2Fastraotoshop.com%2Fasset%2Farticle-aop%2Fexpansion%20valve_20250623.webp&w=640&q=75",
            "https://imgx.gridoto.com/crop/0x136:2592x1739/700x465/photo/2019/12/10/1818091161.jpg"
        ),

        "magnetic" to listOf(
            "https://nbtechindonesia.com/wp-content/uploads/2023/06/image-1.png",
            "https://p16-images-sign-sg.tokopedia-static.net/tos-alisg-i-aphluv4xwc-sg/img/VqbcmM/2024/4/25/819d6665-8c7d-41ab-90a4-f1e6cb43814c.jpg~tplv-aphluv4xwc-white-pad-v1:1600:1600.jpeg?lk3s=0ccea506&x-expires=1768582215&x-signature=F5DjQKdeVC2kZsz0B9BcRDfImg0%3D&x-signature-webp=mFAgrjb81uHgkRuuKuwrVCWh1Bs%3D"
        ),

        // Default/Umum
        "default" to listOf(
            "https://images.unsplash.com/photo-1486262715619-67b85e0b08d3?w=400&h=400&fit=crop",
            "https://images.unsplash.com/photo-1581092160607-ee67f0e55d6e?w=400&h=400&fit=crop",
            "https://images.unsplash.com/photo-1581092918056-0c4c3acd3789?w=400&h=400&fit=crop",
            "https://images.unsplash.com/photo-1581092162384-8987c1d64718?w=400&h=400&fit=crop"
        )
    )

    /**
     * Get multiple images for carousel based on product name
     */
    fun getImagesForSukuCadang(namaSukuCadang: String): List<String> {
        val lowerName = namaSukuCadang.lowercase()

        return when {
            lowerName.contains("kompresor") || lowerName.contains("compressor") ->
                sparePartImages["kompresor"] ?: sparePartImages["default"]!!

            lowerName.contains("evaporator") ->
                sparePartImages["evaporator"] ?: sparePartImages["default"]!!

            lowerName.contains("condenser") || lowerName.contains("kondensor") ->
                sparePartImages["condenser"] ?: sparePartImages["default"]!!

            lowerName.contains("filter") || lowerName.contains("saringan") ->
                sparePartImages["filter"] ?: sparePartImages["default"]!!

            lowerName.contains("blower") || lowerName.contains("motor") ->
                sparePartImages["blower"] ?: sparePartImages["default"]!!

            lowerName.contains("freon") || lowerName.contains("refrigerant")->
                sparePartImages["freon"] ?: sparePartImages["default"]!!

            lowerName.contains("belt") || lowerName.contains("v-belt") ->
                sparePartImages["belt"] ?: sparePartImages["default"]!!

            lowerName.contains("selang") || lowerName.contains("selang ac") ->
                sparePartImages["selang"] ?: sparePartImages["default"]!!

            lowerName.contains("expansion") || lowerName.contains("expansion valve") ->
                sparePartImages["expansion"] ?: sparePartImages["default"]!!

            lowerName.contains("magnetic clutch") || lowerName.contains("magnet clutch") ->
                sparePartImages["magnetic"] ?: sparePartImages["default"]!!

            else ->
                sparePartImages["default"]!!
        }
    }

    /**
     * Get single thumbnail image for list view
     */
    fun getThumbnail(namaSukuCadang: String): String {
        return getImagesForSukuCadang(namaSukuCadang).first()
    }
}