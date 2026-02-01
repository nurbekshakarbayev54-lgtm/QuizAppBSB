package com.example.quizapp.data

import com.example.quizapp.domain.Question
import com.example.quizapp.domain.Subject

object QuestionBank {

    val subjects: List<Subject> = listOf(
        Subject("chem", "Kimyo"),
        Subject("bio", "Biologiya"),
        Subject("phys", "Fizika"),
        Subject("math", "Matematika"),
        Subject("geo", "Geografiya"),
        Subject("it", "Informatika")
    )

    private val chemQuestions = listOf(
        Question("Suvning kimyoviy formulasi qaysi?", listOf("H2O", "CO2", "NaCl", "H2SO4"), 0),
        Question("pH < 7 bo'lsa modda qanday muhitga ega?", listOf("Neytral", "Ishqoriy", "Kislotali", "Tuziy"), 2),
        Question("1-guruh elementlari umumiy nomi?", listOf("Galogenlar", "Ishqoriy metallar", "Inert gazlar", "Aktiv metallar"), 1)
    )

    private val bioQuestions = listOf(
        Question("Odam yuragi nechta bo'limdan iborat?", listOf("2", "3", "4", "5"), 2),
        Question("Fotosintez asosan qaysi organoidda kechadi?", listOf("Mitoxondriya", "Ribosoma", "Xloroplast", "Yadro"), 2),
        Question("DNK ning asosiy vazifasi?", listOf("Energiya ishlab chiqarish", "Irsiy axborotni saqlash", "Oqsil parchalanishi", "Nafas olish"), 1)
    )

    private val physQuestions = listOf(
        Question("Tezlikning SI birlik birligi?", listOf("m/s", "m", "N", "kg"), 0),
        Question("Nyutonning 2-qonuni formulasi?", listOf("F = ma", "E = mc^2", "p = mv", "U = IR"), 0),
        Question("Elektr kuchlanishi qaysi birlikda o'lchanadi?", listOf("Amper", "Vatt", "Volt", "Om"), 2)
    )

    private val mathQuestions = listOf(
        Question("2x = 10 bo'lsa x nechaga teng?", listOf("2", "5", "10", "20"), 1),
        Question("3^2 nechiga teng?", listOf("6", "8", "9", "12"), 2),
        Question("Doiraning uzunligi formulasi?", listOf("S=ab", "S=Пr^2", "L=2Пr", "V=abc"), 2)
    )

    private val geoQuestions = listOf(
        Question("Yerning eng katta okeani?", listOf("Hind", "Tinch", "Atlantika", "Shimoliy Muz"), 1),
        Question("O'zbekiston poytaxti?", listOf("Samarqand", "Buxoro", "Toshkent", "Xiva"), 2),
        Question("Ekvator nimani bildiradi?", listOf("0В° kenglik", "0В° uzunlik", "90В° kenglik", "90В° uzunlik"), 0)
    )

    private val itQuestions = listOf(
        Question("CPU nimani anglatadi?", listOf("Central Process Unit", "Central Processing Unit", "Computer Personal Unit", "Control Processing Unit"), 1),
        Question("RAM nima uchun kerak?", listOf("Doimiy saqlash", "Vaqtinchalik xotira", "Internet", "Grafika chizish"), 1),
        Question("HTML nimaga ishlatiladi?", listOf("Ma'lumotlar bazasi", "Veb sahifa tuzilishi", "Operatsion tizim", "Antivirus"), 1)
    )

    fun questionsBySubject(subjectId: String): List<Question> = when (subjectId) {
        "chem" -> chemQuestions
        "bio" -> bioQuestions
        "phys" -> physQuestions
        "math" -> mathQuestions
        "geo" -> geoQuestions
        "it" -> itQuestions
        else -> emptyList()
    }

    fun subjectTitle(subjectId: String): String =
        subjects.firstOrNull { it.id == subjectId }?.title ?: "Unknown"
}

