//Structures.scala//
package myapp.chatbot

sealed trait PetType
case object Dog      extends PetType
case object Cat      extends PetType
case object Bird     extends PetType
case object Unknown  extends PetType

sealed trait AgeCategory
case object Puppy      extends AgeCategory
case object Kitten     extends AgeCategory
case object BabyBird   extends AgeCategory
case object Adult      extends AgeCategory
case object Senior     extends AgeCategory
case object UnknownAge extends AgeCategory

sealed trait Intent
case object GreetIntent     extends Intent
case object PetTypeIntent   extends Intent
case object PetNameIntent   extends Intent
case object PetAgeIntent    extends Intent
case object NutritionIntent extends Intent
case object HealthIntent    extends Intent
case object GroomingIntent  extends Intent
case object TrainingIntent  extends Intent
case object EmergencyIntent extends Intent
case object SummaryIntent   extends Intent
case object HistoryIntent   extends Intent
case object StatsIntent     extends Intent
case object HelpIntent      extends Intent
case object ExitIntent      extends Intent
case object UnknownIntent   extends Intent


case class InteractionEntry(
  sequenceNumber: Int,
  timestamp: String,
  userInput: String,
  botResponse: String,
  detectedIntent: Intent
)

case class ChatMemory(
  history: List[InteractionEntry],
  petDetails: Map[String, String],
  userPreferences: Map[String, String]
)

case class PetFood(
  name: String,
  category: String,   
  petType: String,   
  benefits: String,
  ageRange: String
)

case class PetRecommendation(
  name: String,
  petType: String,
  category: String,      
  ageGroup: String,      
  title: String,
  description: String,
  extraInfo: String = "" 
)




object ConversationMemory {

  
  def updateConversation(
  userInput   : String,
  botResponse : String,
  currentState: ChatMemory,
  intent      : Intent = UnknownIntent    
): ChatMemory = {
  val newEntry = InteractionEntry(
    currentState.history.length + 1,
    java.time.LocalTime.now().toString,
    userInput.toLowerCase,
    botResponse,
    intent                              
  )
  
  val newHistory = currentState.history :+ newEntry
  val newState = currentState.copy(history = newHistory)
  newState
}


  def updatePetDetails(currentState: ChatMemory, key: String, value: String): ChatMemory = {
    val updatedDetails = currentState.petDetails + (key -> value)
    currentState.copy(petDetails = updatedDetails)
  }


  def updateUserPreference(currentState: ChatMemory, key: String, value: String): ChatMemory = {
    val updatedPrefs = currentState.userPreferences + (key -> value)
    currentState.copy(userPreferences = updatedPrefs)
  }



  val initialEmptyState = ChatMemory(Nil, Map(), Map())
  def getConversationHistory(currentState: ChatMemory): List[InteractionEntry] = {
   currentState.history match {
      case Nil  => List()
      case list => list
    }
}


  def getLastNInteractions(n: Int,currentState: ChatMemory): List[InteractionEntry] = {
     currentState.history match {
      case Nil                            => Nil
      case history if history.length <= n => history
      case history                        => history.takeRight(n)
    }
  }

  def detectRepeatedQuery(input: String,history: List[InteractionEntry]): Boolean = {
    history match {
      case Nil     => false
      case entries => entries.exists(entry => 
          entry.userInput.contains(input.toLowerCase))
    }

  }

  def extractTopics(history: List[InteractionEntry]): List[String] = {
    val petCareTopics = List(
    "food", "eat", "feed", "nutrition",
    "vaccine", "vaccination", "brush",
    "vet", "doctor",
    "grooming", "bath",
    "breed",
    "sick", "ill", "health"       
    )

    history match {
      case Nil     => Nil
      case entries => entries
          .flatMap(entry => petCareTopics
          .filter(topic => entry.userInput.contains(topic)))
      }
    }

  def summarizeConversation(history: List[InteractionEntry]): String = {
  history match {
    case Nil => "No conversation yet!"
    case entries =>
      val topics   = extractTopics(entries)
      val numTurns = entries.length
      val topicsText = if (topics.isEmpty) "general pet care" 
                       else topics.distinct.mkString(", ")
      s"We've had $numTurns interactions and discussed: $topicsText"
  }
}

  def getMostDiscussedTopics(history: List[InteractionEntry]): List[(String, Int)] = {
    history match {
      case Nil     => Nil
      case entries =>
        extractTopics(entries)
          .groupBy(identity)
          .map { case (topic, occurrences) => (topic, occurrences.length) }
          .toList
          .sortBy(-_._2)
    }
  }

  def getUserMood(
    history: List[InteractionEntry]): String = {
      history match {
      case Nil => "neutral"
      case entries =>
        val allInput = entries.map(_.userInput).mkString(" ")
        val positive = List("great", "love", "happy", "healthy", "good")
        val negative = List("worried", "sick", "scared", "help", "bad")

        val positiveCount = positive.count(word => allInput.contains(word))
        val negativeCount = negative.count(word => allInput.contains(word))

        if      (positiveCount > negativeCount) "positive"
        else if (negativeCount > positiveCount) "negative"
        else                                    "neutral"
    } 
  }
  def storeUserPreferences(input: String, currentState: ChatMemory): ChatMemory = {
  val lower = input.toLowerCase
  val prefs = List(
    // Food type
    ("dry food",    "foodType",      "dry"),
    ("wet food",    "foodType",      "wet"),

    // Flavor — future use
    ("likes chicken", "favoriteFlavor", "chicken"),
    ("likes fish",    "favoriteFlavor", "fish"),
    ("likes seeds",   "favoriteFlavor", "seeds"),

    // Age category — directly feeds filterFoodByAge
    ("is a puppy",  "ageCategory",   "puppy"),
    ("is a kitten", "ageCategory",   "kitten"),
    ("is a senior", "ageCategory",   "senior"),
    ("is an adult", "ageCategory",   "adult"),
    ("is a baby",   "ageCategory",   "baby_bird"),

    // Lifestyle
    ("indoor",      "lifestyle",     "indoor"),
    ("outdoor",     "lifestyle",     "outdoor")
  )

  // Check if input contains any known preference phrase and save it
  prefs.find(p => lower.contains(p._1)) match {
    case Some((_, key, value)) => updateUserPreference(currentState, key, value)
    case None                  => currentState
  }
}

def getUserPreferences(key: String, currentState: ChatMemory): Option[String] =
  currentState.userPreferences.get(key)


}