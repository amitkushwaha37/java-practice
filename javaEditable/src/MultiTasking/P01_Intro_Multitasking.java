package MultiTasking;


//         ------Multitasking-----

// a.Executing multiple task simultaneously is known as multitasking
// b.There are two types of multitasking 
 //   
///  1. Process based multitasking-->
//   	--- Executing multiple task simultaneously where each task is a separate independent process
//          such type of multitasking is called as process based multitasking

//  example -- whenever we write a java code in a text Editor we are able to listen audio song
 //            from the same system. At the same time we can download the file from the Internet
 //            All this task are independent of each other and will be executed simultaneously
//             Hence it is known as Process based multitasking (Multiprocessing).
//             Multiprocessing is suitable for operating system level

//  2.Thread Based Multitasking
//      ---> Executing multiple task simultaneously where each task is a part of a process is 
//           called as Thread based multitasking. Each part of the process is known as thread.
//			 Thread based multitasking (Multithreading) is best suitable for programming level.

//           The main advantage of multithreading are --

//           	1.To develop Animation 
//           	2.To develop games
//           	3.To develop Web And application server And many more

//           When compared with old languages Java provides inbuilt support for multithreading such as
//           providing API likes Thread Class, Thread Group Class, Runnable Interface and many more.

//           Hence developing multithreaded examples in java is easy compared to old languages.

//   Thread Class--
//   	1.It is a class present in java.lang package.
//   	2.This class is used to manipulate threads.
//   	2.Thread class is an encapsulated class where all the attributes of a thread are private and have
//    	getter and setter method

//  example --
// 				Attributes are = 1.Name
//								 2.Id 
//								 3.Priority
//				
//                   		 Runnable
//                              |
//                              |
//                              |
//                              |
//                           Threads (Inheritating Methods of Runnable Interface)
//   		____________________|______________________________
//   		|            |                |                   |
//       variable    constructor     Static Method    Non-Static Method


//
public class P01_Intro_Multitasking {

	public static void main(String[] args) {
			Thread t = Thread.currentThread();
			System.out.println(t.getId());
			System.out.println(t.getName());
			System.out.println(t.getPriority());
	}

}
