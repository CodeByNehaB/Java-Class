package com.Spring.Aop.TransactionManagement;

public class TheoryDemo {
    /**
     * Database transaction - it is a sequence of actions that are treated as single unit of work. these action should be complete entirely or take no affect at all.
     *  Transaction working on acid Principle -
     *  1. Atomicity - A transaction should be treated as a single unit of operations.
     *  2. Consistency - This represents the consistency of the referential integrity of the database, unique primary keys in tables, etc.
     *  3. Isolation -There may be many transaction processing with the same data set at the same time.
     *  Each transaction should be isolated from others to prevent data corruption.
     *
     * 4. Durability − Once a transaction has completed, the results of this transaction have to be made permanent and cannot be erased
     * from the database due to system failure.


     local and global transaction -Local transactions are specific to a single transactional resource like a JDBC connection,
     whereas global transactions can span multiple transactional resources like transaction in a distributed system.


     Spring supports two types of transaction management −

     1.Programmatic transaction management − This means that you have to manage the transaction with the help of programming.
     That gives you extreme flexibility, but it is difficult to maintain.

     2.Declarative transaction management − This means you separate transaction management from the business code.
     You only use annotations or XML-based configuration to manage the transactions.


     transaction method -
     1.TransactionStatus getTransaction(TransactionDefinition definition)- This method returns a currently active transaction or creates a new one,
     according to the specified propagation behavior.

     2. void commit(TransactionStatus status)- This method commits the given transaction, with regard to its status.

     3. void rollback(TransactionStatus status)- This method performs a rollback of the given transaction.


     @Transactional Annotation
     The @Transactional annotation:

     Automatically starts a transaction when a method is called.
     Commits the transaction if the method completes successfully.
     Rolls back the transaction if a runtime exception occurs.
     Reduces boilerplate transaction-handling code

     */

}
