package com.mindmatrix.kashtakala.utils

import com.mindmatrix.kashtakala.data.model.FurnitureDesign

object FurnitureData {

    val allDesigns: List<FurnitureDesign> = listOf(

        // SOFAS
        FurnitureDesign(
            id = 1, name = "Modern L-Shape Sofa", category = "Sofa",
            style = "Contemporary",
            description = "An elegant L-shaped sofa perfect for large living rooms. Features deep seating, firm cushions, and clean lines. Ideal for joint families who value style and comfort together.",
            priceRange = "₹28,000 – ₹45,000", buildTimeDays = 10,
            recommendedWood = "Sheesham / Teak", difficulty = "Medium",
            dimensions = "L: 8–10 ft  •  W: 5–6 ft  •  H: 2.5–3 ft",
            bgColorHex = "#6B3A2A",
            imageUrl = "https://images.unsplash.com/photo-1759722665935-0967b4e0da93?q=80&w=754&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),
        FurnitureDesign(
            id = 2, name = "3-Seater Classic Sofa", category = "Sofa",
            style = "Traditional",
            description = "A timeless 3-seater sofa with carved wooden frame detailing. Combines traditional craftsmanship with comfortable seating. Great for formal living rooms.",
            priceRange = "₹18,000 – ₹28,000", buildTimeDays = 7,
            recommendedWood = "Teak / Rosewood", difficulty = "Easy",
            dimensions = "L: 6–7 ft  •  W: 3 ft  •  H: 3 ft",
            bgColorHex = "#8B4513",
            imageUrl = "https://media.istockphoto.com/id/812300522/photo/brown-leather-sofa.jpg?s=1024x1024&w=is&k=20&c=6YAVTm7UaFcvJEONMco0xe4lfQof1teINk73c53ECos=",
        ),
        FurnitureDesign(
            id = 3, name = "Compact 2-Seater Loveseat", category = "Sofa",
            style = "Minimalist",
            description = "A space-efficient 2-seater perfect for small apartments and studios. Clean geometric design with hidden storage under the seats.",
            priceRange = "₹12,000 – ₹18,000", buildTimeDays = 5,
            recommendedWood = "Mango / Pine", difficulty = "Easy",
            dimensions = "L: 4.5 ft  •  W: 2.8 ft  •  H: 2.8 ft",
            bgColorHex = "#A0522D",
            imageUrl = "https://images.pexels.com/photos/11112731/pexels-photo-11112731.jpeg",
        ),

        // BEDS
        FurnitureDesign(
            id = 4, name = "King Size Panel Bed", category = "Bed",
            style = "Royal",
            description = "A majestic king-size bed with a tall, paneled headboard. Features side storage drawers and a hydraulic lift for under-bed storage. The crown jewel of any bedroom.",
            priceRange = "₹35,000 – ₹65,000", buildTimeDays = 14,
            recommendedWood = "Teak", difficulty = "Hard",
            dimensions = "L: 7 ft  •  W: 6.5 ft  •  H (headboard): 5 ft",
            bgColorHex = "#5C2D0A",
            imageUrl = "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?w=800",
        ),
        FurnitureDesign(
            id = 5, name = "Double Bed with Storage", category = "Bed",
            style = "Modern",
            description = "Smart double bed with hydraulic gas lift storage underneath. Perfect for space-constrained Indian homes. Clean lines, no fuss.",
            priceRange = "₹22,000 – ₹38,000", buildTimeDays = 10,
            recommendedWood = "Sheesham / Plywood", difficulty = "Medium",
            dimensions = "L: 6.5 ft  •  W: 5 ft  •  H (headboard): 3.5 ft",
            bgColorHex = "#7A4030",
            imageUrl = "https://studiokook.com/cdn/shop/files/JWRR-min.jpg?v=1718704527&width=800",
        ),
        FurnitureDesign(
            id = 6, name = "Single Study Bed (Loft)", category = "Bed",
            style = "Contemporary",
            description = "A loft-style single bed with integrated study table and shelves below. Perfect for students and teenage rooms. Maximises vertical space.",
            priceRange = "₹18,000 – ₹28,000", buildTimeDays = 8,
            recommendedWood = "Pine / Plywood", difficulty = "Medium",
            dimensions = "L: 6.5 ft  •  W: 3.5 ft  •  H: 6 ft",
            bgColorHex = "#8B5E3C",
            imageUrl = "https://sognoofficefurniture.com/wp-content/uploads/2022/06/home-furniture-SB-04.png",
        ),

        // CABINETS & WARDROBES
        FurnitureDesign(
            id = 7, name = "4-Door Sliding Wardrobe", category = "Cabinet",
            style = "Contemporary",
            description = "A sleek full-wall wardrobe with 4 sliding doors fitted with mirrors. Internal layout includes hanging space, shelves, and small drawers. Mirror doors make the room look larger.",
            priceRange = "₹45,000 – ₹80,000", buildTimeDays = 18,
            recommendedWood = "Plywood (BWR) + Laminate", difficulty = "Hard",
            dimensions = "L: 8–10 ft  •  D: 2 ft  •  H: 8–9 ft",
            bgColorHex = "#6B5344",
            imageUrl = "https://www.myslidingwardrobe.co.uk/wp-content/uploads/2025/08/IMG_20240907_154509_065-1-1.jpg",
        ),
        FurnitureDesign(
            id = 8, name = "2-Door Wooden Almirah", category = "Cabinet",
            style = "Traditional",
            description = "A classic wooden almirah with two paneled doors, a lock, and full-length mirror on one door. Versatile, durable, and timeless. Suitable for any Indian home.",
            priceRange = "₹20,000 – ₹35,000", buildTimeDays = 10,
            recommendedWood = "Teak / Sheesham", difficulty = "Medium",
            dimensions = "L: 4 ft  •  D: 2 ft  •  H: 7 ft",
            bgColorHex = "#7A5C3A",
            imageUrl = "https://thumbs.dreamstime.com/b/realistic-wooden-two-door-almirah-transparent-background-additional-png-file-attached-download-high-quality-image-369822418.jpg?w=768",
        ),
        FurnitureDesign(
            id = 9, name = "Kitchen Modular Cabinet", category = "Cabinet",
            style = "Modular",
            description = "A full kitchen cabinet set with overhead units, base units, and a chimney panel. Laminate finish for easy cleaning. Custom-fitted to your kitchen dimensions.",
            priceRange = "₹60,000 – ₹1,20,000", buildTimeDays = 21,
            recommendedWood = "Marine Plywood + PVC Laminate", difficulty = "Hard",
            dimensions = "As per kitchen measurement",
            bgColorHex = "#9B6B2A",
            imageUrl = "https://images.unsplash.com/photo-1722605090433-41d1183a792d?q=80&w=1330&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),

        // TABLES
        FurnitureDesign(
            id = 10, name = "6-Seater Dining Table", category = "Table",
            style = "Classic",
            description = "A solid wood 6-seater dining table with matching chairs. Heavy-duty construction with mortise-tenon joints. The centrepiece of your dining room.",
            priceRange = "₹25,000 – ₹50,000", buildTimeDays = 12,
            recommendedWood = "Teak / Sheesham", difficulty = "Hard",
            dimensions = "L: 5 ft  •  W: 3 ft  •  H: 2.5 ft",
            bgColorHex = "#8B6914",
            imageUrl = "https://images.unsplash.com/photo-1758977403341-0104135995af?q=80&w=687&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),
        FurnitureDesign(
            id = 11, name = "Computer Study Table", category = "Table",
            style = "Ergonomic",
            description = "An ergonomic study/computer table with CPU stand, keyboard tray, monitor shelf, and side bookrack. Designed for long working hours and student use.",
            priceRange = "₹8,000 – ₹15,000", buildTimeDays = 4,
            recommendedWood = "MDF / Plywood", difficulty = "Easy",
            dimensions = "L: 4 ft  •  D: 2 ft  •  H: 2.5 ft",
            bgColorHex = "#9B7B3A",
            imageUrl = "https://plus.unsplash.com/premium_photo-1732721752360-f352e6e15f1d?q=80&w=687&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),
        FurnitureDesign(
            id = 12, name = "Center Coffee Table", category = "Table",
            style = "Modern",
            description = "A stylish center table with glass top, wooden legs, and lower shelf for storage. Adds sophistication to any living room.",
            priceRange = "₹6,000 – ₹14,000", buildTimeDays = 3,
            recommendedWood = "Mango / Sheesham", difficulty = "Easy",
            dimensions = "L: 3.5 ft  •  W: 2 ft  •  H: 1.5 ft",
            bgColorHex = "#C8845A",
            imageUrl = "https://images.unsplash.com/photo-1587136372225-82396eeb0d95?q=80&w=1171&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),

        // DOORS
        FurnitureDesign(
            id = 13, name = "Carved Main Door", category = "Door",
            style = "Traditional",
            description = "A beautifully hand-carved solid wood main door with traditional Indian motifs. Adds a grand entrance to your home. Treated for weather resistance.",
            priceRange = "₹20,000 – ₹45,000", buildTimeDays = 15,
            recommendedWood = "Teak (Grade A)", difficulty = "Hard",
            dimensions = "H: 7–8 ft  •  W: 3.5–4 ft  •  Thickness: 2 in",
            bgColorHex = "#8B5E3C",
            imageUrl = "https://images.unsplash.com/photo-1623817465947-349ff92a1065?q=80&w=735&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),
        FurnitureDesign(
            id = 14, name = "Flush Interior Door", category = "Door",
            style = "Minimalist",
            description = "A smooth flush interior door with a laminate finish. Affordable, durable, and available in any color. Standard construction for all interior rooms.",
            priceRange = "₹4,000 – ₹9,000", buildTimeDays = 2,
            recommendedWood = "Plywood + Solid Core", difficulty = "Easy",
            dimensions = "H: 7 ft  •  W: 3 ft  •  Thickness: 1.5 in",
            bgColorHex = "#B8916A",
            imageUrl = "https://plus.unsplash.com/premium_photo-1678111481263-7ec5934350ee?q=80&w=687&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        ),

        // TV UNIT
        FurnitureDesign(
            id = 15, name = "Wall-Mounted TV Unit", category = "Cabinet",
            style = "Modern",
            description = "A floating wall-mounted TV unit with open shelves, closed cabinets, and LED light slots. Makes the living room look ultra-modern and organised.",
            priceRange = "₹15,000 – ₹30,000", buildTimeDays = 7,
            recommendedWood = "MDF / Plywood + Laminate", difficulty = "Medium",
            dimensions = "L: 6–8 ft  •  D: 1.5 ft  •  H: 2.5 ft",
            bgColorHex = "#7A5C3A",
            imageUrl = "https://images.unsplash.com/photo-1665827488605-7717598fdf78?q=80&w=2052&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
        )
    )

    val categories: List<String> = listOf("All", "Sofa", "Bed", "Cabinet", "Table", "Door")

    fun getByCategory(category: String): List<FurnitureDesign> {
        return if (category == "All") allDesigns
        else allDesigns.filter { it.category == category }
    }

    fun search(query: String): List<FurnitureDesign> {
        val q = query.lowercase()
        return allDesigns.filter {
            it.name.lowercase().contains(q) ||
            it.category.lowercase().contains(q) ||
            it.style.lowercase().contains(q)
        }
    }

    fun getFeatured(): List<FurnitureDesign> = allDesigns.take(6)

    fun getById(id: Int): FurnitureDesign? = allDesigns.find { it.id == id }
}
