package id.ac.polbeng.zikri.test_kelas

//import java.text.NumberFormat
import java.util.*
import java.text.NumberFormat
import java.util.*

open class EmployeeD {
    // Properti ditandai 'open' agar bisa diganti nilainya (override) oleh kelas turunan
    open val baseSalary: Int = 3000000
}

class Programmer : EmployeeD() {
    // Mengganti nilai properti baseSalary dari induk
    override val baseSalary: Int = 5000000
}

class SoftwareEngineer : EmployeeD() {
    // Mengganti nilai properti baseSalary dari induk
    override val baseSalary: Int = 6000000
}

class ProjectManager : EmployeeD() {
    // Mengganti nilai properti baseSalary dari induk
    override val baseSalary: Int = 8000000
}

// Fungsi untuk memformat integer gaji menjadi format Rupiah
fun toRupiahFormat(baseSalary: Int) : String{
    val localeID =  Locale("in", "ID")
    val numberFormat = NumberFormat.getCurrencyInstance(localeID)
    return numberFormat.format(baseSalary).toString()
}

fun main() {
    val employee = EmployeeD()
    // Baris ini DIPERBAIKI (satu baris penuh)
    println("Rata-rata gaji ${employee.javaClass.simpleName} = ${toRupiahFormat(employee.baseSalary)}")

    val programmer = Programmer()
    // Baris ini DIPERBAIKI
    println("Rata-rata gaji ${programmer.javaClass.simpleName} = ${toRupiahFormat(programmer.baseSalary)}")

    val softwareEngineer = SoftwareEngineer()
    // Baris ini DIPERBAIKI
    println("Rata-rata gaji ${softwareEngineer.javaClass.simpleName} = ${toRupiahFormat(softwareEngineer.baseSalary)}")

    val projectManager = ProjectManager()
    // Baris ini DIPERBAIKI
    println("Rata-rata gaji ${projectManager.javaClass.simpleName} = ${toRupiahFormat(projectManager.baseSalary)}")
}