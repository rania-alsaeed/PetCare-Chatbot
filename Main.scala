//Main.scala
package myapp.chatbot

import scala.io.StdIn.readLine
import myapp.chatbot.CoreChatbot.greetUser
object Main extends App {

  var currentMemory = ConversationMemory.initialEmptyState
  var keepRunning = true

  println(greetUser())
  println("Type 'exit' or 'quit' to stop the chat.\n")

  while (keepRunning) {
    print("User: ")
    val input = readLine()

    if (input == null || input.toLowerCase == "exit" || input.toLowerCase == "quit") {
      keepRunning = false
      println("Bot: Goodbye! Take care of your pets.")
    } else {
    val (response, tempMemory, intent) = InputHandlers.handleUserInput(input, currentMemory)
    currentMemory = ConversationMemory.updateConversation(input, response, tempMemory, intent)
    println(s"Bot: $response")
    println(s"[Intent detected: $intent]")  
    }
  }
}
