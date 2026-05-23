package myapp.chatbot
import myapp.chatbot.InputHandlers._ 

object CoreChatbot {

  def greetUser(): String =
    """
      |===========================================
      |   Welcome to PetCare AI Chatbot! 🐾
      |===========================================
      | You can ask me about:
      |  • grooming   • nutrition
      |  • health     • training
      |
      | 💡 Advanced Features:
      |  • summary - To see our chat summary
      |  • history - To see conversation history
      |  • stats   - To see your most frequent topics & preferences
      |  • help    - To show this menu again
      |  • bye     - To exit
      |===========================================
      | Please tell me: How can I help you?
    """.stripMargin

  def parseInput(input: String): List[String] =
    input
      .toLowerCase
      .replaceAll("[^a-z0-9 ]", "")
      .split(" ")
      .toList
      .filter(_.nonEmpty)

  
}