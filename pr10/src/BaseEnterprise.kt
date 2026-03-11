open class BaseEnterprise(override var name: String, override var planned: Double, override var actual: Double) :Enterprise(), inter
{
    constructor(name: String, planned: Int, actual: Int) : this(name, planned.toDouble(), actual.toDouble())

    override fun quality(): Double {
        return  if(planned !=0.0) actual/planned else 0.0
    }

    override fun printReport() {
        println("предприятие: $name")
        println("плановый объём: $planned")
        println("фактический объём: $actual")
        println("качество Q: ${"%.3f".format(quality())}")
    }
}