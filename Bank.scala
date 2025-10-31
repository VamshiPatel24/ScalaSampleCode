package org.Chapter7

case class Customer(name: String, accNo: Long)

trait Bank[T] {
  def login(credentials: T): Boolean
  def depoiste(amount: Double): String

  def withdraw(amount: Double): String
}

object SBI extends Bank[Customer] {
  override def login(customer: Customer): Boolean = true
  override def depoiste(amount: Double): String = s"$amount deposited"

  override def withdraw(amount: Double): String = s"$amount withdrawn"

}

object Banking extends App {
  def transaction[A](cust: A)(implicit bank: Bank[A]): String = {
   val loggedin= bank.login(cust)
    if(!loggedin)  bank.depoiste(1000) else " Not loogedin"
  }

  implicit val sbi = SBI
  val customer = Customer("vamshi", 3351365)
  println(transaction(customer))
}