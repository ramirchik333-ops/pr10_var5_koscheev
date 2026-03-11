class TaxedEnterprise(name:String, planned: Double, actual:Double, var taxPercent:Double) : BaseEnterprise(name,planned,actual)
{
    constructor(name:String, planned: Int, actual: Int, taxPercent: Double): this(name, planned.toDouble(), actual.toDouble(), taxPercent)

    override fun quality(): Double {
        var q = super.quality()
        return if (taxPercent <= 6.0) {
            q - (q * taxPercent / 100)
        } else {
            q-0.2*q
        }
    }
    fun getProfitStatus() : String{
        var qp = quality()
        return when {
            qp>1 -> "прибыльное"
            qp in 0.95..1.0 -> "не приносит прибыли"
            else -> "убыточное"
        }
    }

    override fun printReport() {
        super.printReport()
        println("процент налогов: ${"%.2f".format(taxPercent)}")
        println("качество qp: ${"%.3f".format(quality())}")
        println("статус: ${getProfitStatus()}")
        println("-----------------------------")
    }
}