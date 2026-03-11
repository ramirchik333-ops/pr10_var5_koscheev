class ReportPrinter(private var reportable: inter) {
    fun print() {
        println("\n=== печать через ReportPrinter ===")
        reportable.printReport()
        println("===================================")
    }
}