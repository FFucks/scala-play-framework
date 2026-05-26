package services

import javax.inject.Singleton
import scala.concurrent.Future
import scala.concurrent.ExecutionContext

@Singleton
class CustomerService(
                         implicit ec: ExecutionContext
                     ) {

    def findAll(): Future[List[Customer]] = {

        Future {

            Thread.sleep(300)

            List(
                Customer(1, "Fabio", 950),
                Customer(2, "Maria", 700),
                Customer(3, "John", 820)
            )
        }
    }

    def findById(id: Long): Future[Customer] = {

        Future {

            Thread.sleep(200)

            Customer(
                id,
                s"customer-$id",
                scala.util.Random.nextInt(1000)
            )
        }
    }

    def parallelCalls(): Future[List[Customer]] = {

        val futures = (1L to 10L)
            .map(findById)

        Future.sequence(futures).map(_.toList)
    }
}
