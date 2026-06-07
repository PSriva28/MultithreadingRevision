Thread Methods in java-

start() --- running the thread, will make the thread state change from new to Runnable
run() -- kaam karana ho thread se which is overridden, will contain the work that the thread will do. 
sleep() -- current thread ka execution suspend kr diya for specific period 
join() -- if this method is called any thread, so which ever thread is executing that thread(eg main thread), it will wait till the thread is executed and then only execute itself or further once the thread has completed its execution
setPriority() - incase if there are more than one threads, then we can set priorities for which the thread will be executed. 



2- Thread Info Methods - see program GettingThreadInfo2.java under Exploring Thread Methods
getName() -- getting the name of any thread
setName() -- if we create thread, it is created as "Thread-0", "Thread-1",...which we can customize using setName() or new method.
currentThread() -- getting info of the current thread running
isAlive() -- if used with any thread eg t1.isAlive() checks whether t1 thread is terminated or still running. boolean return val
getId()-depreceated/threadId() -- each thread has a unique identified which we can get using this method.