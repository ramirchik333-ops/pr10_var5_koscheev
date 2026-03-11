import kotlin.system.exitProcess
fun main()
{
    println("анализ предприятий торговли")
    var enterprises = mutableListOf<BaseEnterprise>()
    var enterpriss = mutableListOf<TaxedEnterprise>()
    while(true)
    {
        println("\n--- меню ---")
        println("1. добавить обычное предприятие (без налогов)")
        println("2. добавить предприятие с налогом")
        println("3. показать все отчеты")
        println("4. выход")
        print("выберите действие (1-4): ")
        when(readlnOrNull()?.trim())
        {
            "1" ->
            {
                println("\n--- добавление обычного предприятия ---")
                print("введите название: ")
                var name = readlnOrNull()?.trim() ?: "неизвестно"
                print("введите плановый объём: ")
                var planned = readln()!!.toDouble()
                print("введите фактический объём: ")
                var actual = readln()!!.toDouble()
                enterprises.add(BaseEnterprise(name, planned, actual))
                println("предприятие добвалено")
            }
            "2" ->             {
                println("\n--- добавление предприятия с налогом ---")
                print("введите название: ")
                var name = readlnOrNull()?.trim() ?: "неизвестно"
                print("введите плановый объём: ")
                var planned = readln()!!.toDouble()
                print("введите фактический объём: ")
                var actual = readln()!!.toDouble()
                print("введите процент налогов: ")
                var tax = readln()!!.toDouble()
                enterpriss.add(TaxedEnterprise(name,planned,actual,tax))
                println("предприятие добвалено")
            }
            "3" ->
            {
                println("выберите по каким предприятиям вам нудны отчеты: 1- без налогов , 2 - с налогами")
                when(readlnOrNull()?.trim())
                {
                    "1" ->
                    {
                        if(enterprises.isEmpty())
                        {
                            println("список предприятий пуст")
                        }
                        else
                        {
                            println("\n все отчеты(${enterprises.size} предприятий)")
                            enterprises.forEachIndexed {index, enterprise ->
                                println("\n------- предприятие ${index +1} --------")
                                when(enterprise)
                                {
                                    is TaxedEnterprise -> {
                                        ReportPrinter(enterprise).print()
                                    }
                                    else ->{
                                        enterprise.printReport()
                                        println("-----------------")
                                    }
                                }
                            }
                        }
                    }
                    "2" ->
                    {
                        if(enterpriss.isEmpty())
                        {
                            println("список предприятий пуст")
                        }
                        else
                        {
                            println("\n все отчеты(${enterpriss.size} предприятий)")
                            enterpriss.forEachIndexed {index, enterprise ->
                                println("\n------- предприятие ${index +1} --------")
                                when(enterprise)
                                {
                                    is TaxedEnterprise -> {
                                        ReportPrinter(enterprise).print()
                                    }
                                    else ->{
                                        enterprise.printReport()
                                        println("-----------------")
                                    }
                                }
                            }
                        }
                    }
                    else -> println("неверный выбор")
                }

            }
            "4" -> {
                println("\n программа завершена")
                exitProcess(0)
            }
            else -> println("неверный выбор")
        }
    }
}