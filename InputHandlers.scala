//InputHandlers.scala
package myapp.chatbot
import myapp.recommendation.RecommendationEngine

object InputHandlers {

// ========================================
// Foods Map
// ========================================

  lazy val foodsMap: Map[(String, String), List[PetFood]] = List(
  PetFood("Royal Canin Puppy",    "puppy",    "dog",  "High protein for growth",      "0-1"),
  PetFood("Hill's Science Puppy", "puppy",    "dog",  "DHA for brain development",    "0-1"),
  PetFood("Purina Puppy",         "puppy",    "dog",  "Complete nutrition for growth", "0-1"),
  PetFood("Eukanuba Puppy",       "puppy",    "dog",  "Immune system support",        "0-1"),
  PetFood("Pedigree Adult",       "adult",    "dog",  "Balanced nutrition",           "1-7"),
  PetFood("Royal Canin Adult",    "adult",    "dog",  "Digestive health",             "1-7"),
  PetFood("Hill's Adult Dog",     "adult",    "dog",  "Healthy weight maintenance",   "1-7"),
  PetFood("Eukanuba Adult",       "adult",    "dog",  "Muscle development",           "1-7"),
  PetFood("Hill's Senior",        "senior",   "dog",  "Joint support",                "7+"),
  PetFood("Purina Senior",        "senior",   "dog",  "Easy to digest",               "7+"),
  PetFood("Royal Canin Senior",   "senior",   "dog",  "Heart & kidney support",       "7+"),
  PetFood("Eukanuba Senior",      "senior",   "dog",  "Brain health support",         "7+"),
  PetFood("Royal Canin Kitten",   "kitten",   "cat",  "High protein for growth",      "0-1"),
  PetFood("Hill's Kitten",        "kitten",   "cat",  "Brain and eye development",    "0-1"),
  PetFood("Whiskas Kitten",       "kitten",   "cat",  "Complete kitten nutrition",    "0-1"),
  PetFood("Purina Kitten",        "kitten",   "cat",  "Immune support",               "0-1"),
  PetFood("Whiskas Adult",        "adult",    "cat",  "Balanced nutrition",           "1-7"),
  PetFood("Purina Adult Cat",     "adult",    "cat",  "Urinary health",               "1-7"),
  PetFood("Royal Canin Adult Cat","adult",    "cat",  "Digestive care",               "1-7"),
  PetFood("Hill's Adult Cat",     "adult",    "cat",  "Healthy weight",               "1-7"),
  PetFood("Hill's Senior Cat",    "senior",   "cat",  "Kidney support",               "7+"),
  PetFood("Royal Canin Senior Cat","senior",  "cat",  "Mobility support",             "7+"),
  PetFood("Purina Senior Cat",    "senior",   "cat",  "Healthy aging",                "7+"),
  PetFood("Versele Baby Bird",    "baby_bird","bird",  "Easy to digest formula",      "0-0.5"),
  PetFood("Kaytee Baby Bird",     "baby_bird","bird",  "Hand feeding formula",        "0-0.5"),
  PetFood("Zupreem Adult Bird",   "adult",    "bird",  "Complete nutrition",          "0.5+"),
  PetFood("Harrison's Adult Bird","adult",    "bird",  "Organic nutrition",           "0.5+"),
  PetFood("Roudybush Adult",      "adult",    "bird",  "Vitamin enriched pellets",    "0.5+"),
  PetFood("Harrison's Senior",    "senior",   "bird",  "Immune support",              "5+"),
  PetFood("Zupreem Senior Bird",  "senior",   "bird",  "Joint & feather care",        "5+")
).groupBy(f => (f.petType, f.category))

// ========================================
// Health Tips Map
// ========================================

  lazy val healthTipsMap: Map[String, List[String]] = Map(
  "dog" -> List(
    "💉 Stay up to date with core vaccines — annual check recommended",
    "🦷 Brush your dog's teeth weekly to prevent tartar buildup",
    "🚫 Chocolate is toxic to dogs — contact vet immediately if eaten",
    "🐛 Deworm your dog every 3 months",
    "🩺 Schedule a vet checkup every 6 months",
    "🦟 Use flea & tick prevention monthly",
    "🏃 30 minutes of exercise daily keeps your dog healthy",
    "💊 Heartworm prevention medication is essential"
  ),
  "cat" -> List(
    "🧶 Regular grooming reduces hairballs significantly",
    "💧 Cats need fresh water daily — consider a water fountain",
    "🩺 Annual vet visit is important even for indoor cats",
    "🚫 Avoid lilies — they are toxic to cats",
    "💉 Keep vaccines up to date — especially rabies",
    "🦷 Dental disease affects 70% of cats over 3 years old",
    "🐛 Indoor cats still need regular deworming",
    "🏠 Provide a safe indoor environment to reduce stress"
  ),
  "bird" -> List(
    "🚭 Birds are extremely sensitive to smoke and fumes",
    "🌡️ Keep birds away from cold drafts and AC vents",
    "🩺 Birds hide illness — annual vet checkup is essential",
    "🍎 Fresh fruits and vegetables daily improve immunity",
    "💊 Vitamin supplements support feather and bone health",
    "🔇 Avoid loud music — it causes stress in birds",
    "🧼 Clean the cage every 2 days to prevent bacteria",
    "☀️ Birds need natural light or UV lamp daily"
  )
)

// ========================================
// Grooming Tips Map
// ========================================
  lazy val groomingTipsMap: Map[String, List[String]] = Map(
  "dog" -> List(
    "🛁 Bathe your dog every 4-6 weeks with dog shampoo",
    "✂️ Trim nails every 3-4 weeks to avoid overgrowth",
    "🪮 Brush daily for long-haired breeds to prevent matting",
    "👂 Clean ears weekly to prevent infections",
    "🦷 Brush teeth 2-3 times a week with dog toothpaste",
    "💇 Professional grooming every 6-8 weeks is recommended",
    "👁️ Wipe eye discharge gently with a damp cloth daily",
    "🐾 Check and clean paw pads after outdoor walks"
  ),
  "cat" -> List(
    "🪮 Brush long-haired cats daily to prevent tangles",
    "✂️ Trim nails every 2 weeks to protect furniture",
    "👁️ Clean eye discharge with a damp cotton ball",
    "👂 Check ears weekly for wax buildup or mites",
    "🛁 Most cats self-groom but occasional baths help",
    "🦷 Dental treats can help reduce tartar buildup",
    "💇 Shave matted fur carefully or visit a groomer",
    "🐾 Inspect paws regularly for cuts or debris"
  ),
  "bird" -> List(
    "🚿 Provide a shallow water dish for bathing daily",
    "✂️ Trim wing feathers carefully every few months",
    "🪮 Mist feathers lightly with warm water weekly",
    "🌿 Natural wood perches help keep nails trimmed",
    "👁️ Check for feather loss — it may indicate stress",
    "🧼 Clean perches and toys weekly to prevent bacteria",
    "🪶 Molting is normal — provide extra nutrients during",
    "💅 Beak trimming should only be done by a vet"
  )
)

// ========================================
// Training Tips Map
// ========================================

  lazy val trainingTipsMap: Map[String, List[String]] = Map(
  "dog" -> List(
    "🎯 Use positive reinforcement — treats and praise work best",
    "⏱️ Keep training sessions short — 5 to 10 minutes only",
    "🔁 Be consistent with commands — use same words always",
    "🐕 Start with basic commands: sit, stay, come, down",
    "🏠 Crate training helps with anxiety and sleep routine",
    "🚶 Leash training should start as early as possible",
    "🎾 Play-based training keeps dogs engaged and motivated",
    "❌ Never punish — redirect bad behavior with commands"
  ),
  "cat" -> List(
    "🐱 Cats can learn tricks with patience and treats",
    "🎯 Clicker training is very effective for cats",
    "⏱️ Keep sessions under 5 minutes — cats lose focus fast",
    "🚽 Litter box training is usually instinctive",
    "🪢 Use a wand toy to teach jumping and targeting",
    "❌ Never use punishment — it causes fear and mistrust",
    "🔁 Repeat the same routine daily for best results",
    "🎁 High-value treats like chicken work best as reward"
  ),
  "bird" -> List(
    "🤝 Start with step-up training — teach bird to step on finger",
    "🎯 Use small treat rewards immediately after correct behavior",
    "⏱️ Short 10-minute sessions twice a day is ideal",
    "🗣️ Talk to your bird constantly to build vocabulary",
    "🎵 Birds learn sounds fast — repeat words clearly",
    "❌ Never yell or punish — birds are very sensitive",
    "🪶 Target training with a stick helps teach many tricks",
    "🔁 Consistency and patience are key for bird training"
  )
)


// ========================================
// Shuffle Helper — pure function
// ========================================

  def shuffleAndTake[A](list: List[A], n: Int): List[A] =
    scala.util.Random.shuffle(list).take(n)
  // ========================================
  //Helper / Filter Functions
  // ========================================

  def filterFoodByAge(petType: String, ageCategory: String): List[PetFood] =
  shuffleAndTake(
    foodsMap.getOrElse((petType, ageCategory), Nil),
    3
  )

  def getHealthTips(petType: String): List[String] =
  shuffleAndTake(
    healthTipsMap.getOrElse(petType, List("Consult your vet regularly! 🩺")),
    3
  )
  def getGroomingTips(petType: String): List[String] =
  shuffleAndTake(
    groomingTipsMap.getOrElse(petType, List("Regular grooming keeps your pet healthy! 🛁")),
    3
  )

  def getTrainingTips(petType: String): List[String] =
  shuffleAndTake(
    trainingTipsMap.getOrElse(petType, List("Positive reinforcement is always best! 🎯")),
    3
  )


  // ========================================
  // Formatting Functions
  // ========================================

  def formatFoodRecommendations(foodsList: List[PetFood]): String = {
    if (foodsList.isEmpty)
      "No food recommendations available."
    else
      foodsList
        .map(f => s"• ${f.name}: ${f.benefits} (${f.ageRange})")
        .mkString("\n")
  }

  def formatRecommendations(items: List[PetRecommendation]): String = {
    if (items.isEmpty)
      "No recommendations available."
    else

      
      items.map { item =>
        s"• ${item.title}\n  ${item.description}\n  → ${item.extraInfo}"
      }.mkString("\n\n")
  }

  // ========================================
  // Handlers
  // ========================================

    def handlePetInfo(s: String, state: ChatMemory): Option[(String, ChatMemory, Intent)] = {

  // Use parseInput for clean lowercase tokens
  val tokens = CoreChatbot.parseInput(s)
  val lower  = tokens.mkString(" ")

  lower match {

    // ==========================================
    // CASE 1: Detect pet type + any info in one message
    // ==========================================
    case _ if tokens.contains("dog")    || tokens.contains("cat")    ||
              tokens.contains("bird")   || tokens.contains("puppy")  ||
              tokens.contains("kitten") || tokens.contains("baby")   =>

      // Determine pet type
      val petType = if (tokens.contains("dog") || tokens.contains("puppy"))      "dog"
                   else if (tokens.contains("cat") || tokens.contains("kitten")) "cat"
                   else                                                           "bird"

      // Detect age category using clean tokens
      val ageCat = if (tokens.contains("senior"))      Some("senior")
                   else if (tokens.contains("puppy"))  Some("puppy")
                   else if (tokens.contains("kitten")) Some("kitten")
                   else if (tokens.contains("baby"))   Some("baby_bird")
                   else if (tokens.contains("adult"))  Some("adult")
                   else                                None

      // Assign emoji and greeting based on pet type AND age category
      val (emoji, aww) = (petType, ageCat) match {
        case ("dog", Some("puppy"))   => ("🐶", "Awww a puppy!! 🥺 How adorable!")
        case ("dog", Some("senior"))  => ("🐶", "A senior dog! 🧡 They deserve all the love!")
        case ("dog", _)               => ("🐶", "Aww a dog! How exciting! 🎉")
        case ("cat", Some("kitten"))  => ("🐱", "Awww a kitten!! 🥺 So tiny and cute!")
        case ("cat", Some("senior"))  => ("🐱", "A senior cat! 🧡 So wise and elegant!")
        case ("cat", _)               => ("🐱", "Aww a cat! How lovely! 💕")
        case ("bird", Some("baby_bird")) => ("🐦", "Awww a baby bird!! 🥺 How precious!")
        case ("bird", Some("senior")) => ("🐦", "A senior bird! 🧡 What a wise companion!")
        case _                        => ("🐦", "Aww a bird! How adorable! 🌟")
      }

      // Detect name by position — word after "called" or "named"
      val nameOpt = {
        val calledIdx = tokens.indexOf("called")
        val namedIdx  = tokens.indexOf("named")
        val idx = if (calledIdx >= 0) calledIdx else namedIdx
        if (idx >= 0 && idx + 1 < tokens.length)
          Some(tokens(idx + 1).capitalize)
        else
          None
      }

      // Detect age number using clean tokens
      val ageOpt = tokens.find(_.forall(_.isDigit)).map(_.toInt).filter(a => a >= 1 && a <= 30)

      // Update state immutably with whatever info we found
      val s1 = ConversationMemory.updatePetDetails(state, "petType", petType)
      val s2 = ageCat.map(a => ConversationMemory.updatePetDetails(s1, "ageCategory", a)).getOrElse(s1)
      val s3 = nameOpt.map(n => ConversationMemory.updatePetDetails(s2, "petName", n)).getOrElse(s2)
      val s4 = ageOpt.map(a => ConversationMemory.updatePetDetails(s3, "petAge", a.toString)).getOrElse(s3)

      // Respond based on what info we have vs what is still missing
      (nameOpt, ageCat.orElse(ageOpt.map(_ => "adult"))) match {
        case (Some(name), Some(age)) =>
          // We have everything — no need to ask anything
          Some((s"$aww $emoji $name is such a wonderful name! 🐾 What can I help you with today?", s4, PetTypeIntent))
        case (Some(name), None) =>
          // We have name but missing age — ask for age only
          Some((s"$aww $emoji $name is such a cute name! 💛 How old is $name?", s4, PetNameIntent))
        case (None, Some(_)) =>
          // We have age category but missing name — ask for name only
          Some((s"$aww $emoji What is your $petType's name?", s4, PetTypeIntent))
        case (None, None) =>
          // We have type only — ask for name first
          Some((s"$aww $emoji What is your $petType's name?", s4, PetTypeIntent))
      }

    // ==========================================
    // CASE 2: Detect name from a separate message
    // ==========================================
    case _ if state.history.lastOption.exists(e =>
          e.botResponse.toLowerCase.contains("what is your") ||
          e.botResponse.toLowerCase.contains("dog's name")   ||
          e.botResponse.toLowerCase.contains("cat's name")   ||
          e.botResponse.toLowerCase.contains("bird's name")  ||
          e.botResponse.toLowerCase.contains("pet's name")
        ) || tokens.contains("name") || tokens.contains("called") =>

      // Detect name by position — word after "called" or "named" or last word
      val nameOpt = {
        val calledIdx = tokens.indexOf("called")
        val namedIdx  = tokens.indexOf("named")
        val isIdx     = tokens.indexOf("is")
        val idx = if (calledIdx >= 0) calledIdx
                  else if (namedIdx >= 0) namedIdx
                  else isIdx
        if (idx >= 0 && idx + 1 < tokens.length)
          Some(tokens(idx + 1).capitalize)
        else if (tokens.nonEmpty)
          Some(tokens.last.capitalize)
        else
          None
      }

      nameOpt match {
        // Validate name — must be at least 2 chars and contain no digits
        case None => None
        case Some(name) if name.length < 2 || name.matches(".*\\d.*") => None
        case Some(name) =>
          val newState = ConversationMemory.updatePetDetails(state, "petName", name)
          state.petDetails.get("petType") match {
            case Some(t) => Some((s"$name is the perfect name for a $t! 🥰 How old is $name?", newState, PetNameIntent))
            case None    => Some((s"$name, what a lovely name! 💛 What type of pet is $name?", newState, PetNameIntent))
          }
      }

    // ==========================================
    // CASE 3: Detect age from a separate message
    // ==========================================
    case _ if tokens.exists(_.forall(_.isDigit)) ||
              tokens.contains("old")              ||
              tokens.contains("year")             ||
              tokens.contains("age")              =>

      // Extract digits using clean tokens
      val ageStr = tokens.find(_.forall(_.isDigit)).getOrElse("")
      val ageOpt = if (ageStr.nonEmpty) Some(ageStr.toInt) else None

      ageOpt match {
        case None                        => None
        case Some(a) if a < 1 || a > 30 => None
        case Some(a) =>
          val petName = state.petDetails.getOrElse("petName", "your pet")
          val petType = state.petDetails.getOrElse("petType", "pet")
          val newState = ConversationMemory.updatePetDetails(state, "petAge", ageStr)
          val ageCatLabel = if (a <= 1) "still a baby" else if (a >= 7) "a wise senior" else "an adult"
          Some((s"Got it! $petName is $a years old 🐾 That makes them $ageCatLabel $petType! What can I help you with?", newState, PetAgeIntent))
      }

    // ==========================================
    // No match found
    // ==========================================
    case _ => None
  }
}

  def handleStoryInput(s: String, state: ChatMemory): Option[(String, ChatMemory,Intent)] = {
    val petName = state.petDetails.getOrElse("petName", "your pet")
    val petType = state.petDetails.getOrElse("petType", "pet")
    val tokens = CoreChatbot.parseInput(s)
    val lower  = tokens.mkString(" ")
    lower match {
      case _ if lower.contains("ate chocolate") || lower.contains("eat chocolate") =>
        Some((s"⚠️ URGENT! Chocolate is toxic to ${petType}s! Go to the vet immediately! 🏥", state,EmergencyIntent))

      case _ if lower.contains("not breathing") || lower.contains("unconscious") =>
        Some(("⚠️ EMERGENCY! Rush to the vet immediately! 🚨", state, EmergencyIntent))

      case _ if lower.contains("bleeding") || lower.contains("injured") =>
        Some(("⚠️ Apply gentle pressure and go to the vet now! 🏥", state, EmergencyIntent))

      case _ if lower.contains("not eating") || lower.contains("won't eat") || lower.contains("not drinking") =>
        Some((s"$petName might be stressed or unwell 🤔 Try changing food. If continues 24hrs, visit a vet!", state, HealthIntent))

      case _ if lower.contains("scratching") || lower.contains("itching") || lower.contains("losing hair") =>
        Some((s"$petName might have allergies or fleas 🔍 Check for parasites and groom regularly!", state, HealthIntent))

      case _ if lower.contains("happy") || lower.contains("doing well") || lower.contains("healthy") =>
        Some((s"That's wonderful! 🎉 Keep up the great care for $petName! 💖", state, HealthIntent))

      case _ => None
    }
  }

  def handleTopicQueries(s: String, state: ChatMemory): Option[(String, ChatMemory, Intent)] = {

  // Extract pet info from preferences and petDetails
  val petType  = ConversationMemory.getUserPreferences("petType", state)
                .getOrElse(state.petDetails.getOrElse("petType", ""))
  val ageCat   = ConversationMemory.getUserPreferences("ageCategory", state)
                .getOrElse(state.petDetails.getOrElse("ageCategory", ""))
  val petName  = state.petDetails.getOrElse("petName", "")
  val namePart = if (petName.nonEmpty) s" $petName" else ""

  // Use parseInput for clean lowercase tokens
  val tokens = CoreChatbot.parseInput(s)
  val lower  = tokens.mkString(" ")

  // If pet type is unknown — ask before doing anything
  if (petType.isEmpty)
    return Some(("Please tell me what type of pet you have first! 🐾", state, UnknownIntent))

  lower match {

    // ==========================================
    // Grooming tips — uses groomingTipsMap
    // ==========================================
    case _ if lower.contains("groom") || lower.contains("brush") || lower.contains("bath") =>
      val tips = getGroomingTips(petType)
      Some((s"🛁 Grooming tips for your $petType$namePart:\n\n${tips.map(t => s"• $t").mkString("\n")}", state, GroomingIntent))

    // ==========================================
    // Nutrition tips — uses foodsMap
    // ==========================================
    case _ if lower.contains("food") || lower.contains("eat") ||
              lower.contains("feed") || lower.contains("nutrition") =>
      val foods = filterFoodByAge(petType, ageCat)
      Some((s"🍽️ Nutrition advice for your $petType$namePart:\n\n${formatFoodRecommendations(foods)}", state, NutritionIntent))

    // ==========================================
    // Health tips — uses healthTipsMap
    // ==========================================
    case _ if lower.contains("health") || lower.contains("sick") ||
              lower.contains("vet")    || lower.contains("vaccine") =>
      val tips = getHealthTips(petType)
      Some((s"🏥 Health tips for your $petType$namePart:\n\n${tips.map(t => s"• $t").mkString("\n")}", state, HealthIntent))

    // ==========================================
    // Training tips — uses trainingTipsMap
    // ==========================================
    case _ if lower.contains("train") || lower.contains("teach") || lower.contains("command") =>
      val tips = getTrainingTips(petType)
      Some((s"🎯 Training tips for your $petType$namePart:\n\n${tips.map(t => s"• $t").mkString("\n")}", state, TrainingIntent))

    // ==========================================
    // Product recommendations — uses RecommendationEngine + knowledgeBase
    // food is handled separately above with richer data from foodsMap
    // ==========================================
    case _ if lower.contains("hygiene") || lower.contains("toy") || lower.contains("accessory") =>

      // Detect which category the user is asking about
      val category = if (lower.contains("hygiene"))      "hygiene"
                     else if (lower.contains("toy"))     "toy"
                     else                                "accessory"

      // Assign emoji based on category
      val emoji = if (category == "hygiene")    "🧴"
                  else if (category == "toy")   "🧸"
                  else                          "🎒"

      // Build preferences map and call RecommendationEngine
      val prefs = Map("petType" -> petType, "category" -> category)
      RecommendationEngine.recommend(prefs, RecommendationEngine.knowledgeBase) match {
        case None =>
          Some((s"No $category products found for your $petType 😔 Try asking about food, health, or grooming!", state, UnknownIntent))
        case Some(list) =>
          val text = list.map(i =>
            s"• ${i.name}: ${i.description}\n  → ${RecommendationEngine.explainRecommendation(i)}"
          ).mkString("\n\n")
          Some((s"$emoji $category recommendations for your $petType$namePart:\n\n$text", state, NutritionIntent))
      }

    // ==========================================
    // No match found
    // ==========================================
    case _ => None
  }
}

  def handleConversationCommands(s: String, state: ChatMemory): Option[(String, ChatMemory,Intent)] = {
    val tokens = CoreChatbot.parseInput(s)
    val lower  = tokens.mkString(" ")
    lower match {
      case _ if tokens.contains("hi") || tokens.contains("hello")=>
        Some(("Hello! 👋 Welcome! What kind of pet do you have?", state,GreetIntent))

      case _ if lower.contains("summary") =>
        val summary = ConversationMemory.summarizeConversation(state.history)
        Some((summary, state,SummaryIntent))


      case _ if lower.contains("history") =>
        val history = ConversationMemory.getConversationHistory(state) // 
        history match {
          case Nil => Some(("No conversation history yet!", state,HistoryIntent))
          case entries =>
            val lines = entries.map(e =>
              s"[${e.sequenceNumber}] You: ${e.userInput}\n    Bot: ${e.botResponse.take(60)}...").mkString("\n\n")
              Some((s"📜 Conversation History:\n\n$lines", state,HistoryIntent))
        }

      case _ if lower.contains("stats") =>
      val topics = ConversationMemory.getMostDiscussedTopics(state.history)
      val topicsText = topics.map(t => s"${t._1}: ${t._2} times").mkString("\n")
      val prefs = state.userPreferences.map { case (k,v) => s"$k: $v" }.mkString("\n")
      Some((s"Your most discussed topics:\n$topicsText\n\nYour preferences:\n$prefs", state, StatsIntent))

      case _ if lower.contains("help") =>
      val petType = state.petDetails.getOrElse("petType", "")
      val petName = state.petDetails.getOrElse("petName", "")
      val namePart = if (petName.nonEmpty) s" $petName" else ""
      val petPart  = if (petType.nonEmpty) s"your $petType$namePart" else "your pet"
      Some((s"""Here's what I can help you with for $petPart:
    |  • food      - Nutrition & food recommendations
    |  • grooming  - Bathing, brushing & coat care
    |  • health    - Vet tips & vaccinations
    |  • training  - Commands & behavior tips
    |
    |Or try:
    |  • summary   - See our chat summary
    |  • stats     - See your topics & preferences
    |  • history   - See conversation history
    |  • bye       - Exit the chat
    """.stripMargin, state, HelpIntent))

      case _ if lower.contains("bye") || lower.contains("exit") =>
        Some(("Goodbye! 🐾 Take care!", state,ExitIntent))
      

      case _ => None
    }
  }  


  def handleUserInput(input: String, state: ChatMemory): (String, ChatMemory, Intent) = {
  val s = input.toLowerCase.trim
  val stateWithPrefs = ConversationMemory.storeUserPreferences(s, state)
  val mood = ConversationMemory.getUserMood(stateWithPrefs.history) 

  val moodPrefix = mood match {
    case "positive" => "I'm glad you're happy! 😊 "
    case "negative" => "I can see you're worried 💙 "
    case _          => ""
  }

    handleStoryInput(s, stateWithPrefs)
      .orElse(handleConversationCommands(s, stateWithPrefs))
      .orElse(handlePetInfo(s, stateWithPrefs))
      .orElse(handleTopicQueries(s, stateWithPrefs))
      .getOrElse({
  val petType = state.petDetails.getOrElse("petType", "")
  val petName = state.petDetails.getOrElse("petName", "")
  val namePart = if (petName.nonEmpty) s" $petName" else ""
  val petPart  = if (petType.nonEmpty) s"your $petType$namePart" else "your pet"

  (s"""I'm not sure I understood that 🤔
    |
    |Here's what I can help you with for $petPart:
    |  • food      - Nutrition & food recommendations
    |  • grooming  - Bathing, brushing & coat care
    |  • health    - Vet tips & vaccinations
    |  • training  - Commands & behavior tips
    |
    |Or try:
    |  • summary   - See our chat summary
    |  • stats     - See your topics & preferences
    |  • history   - See conversation history
  """.stripMargin, stateWithPrefs, UnknownIntent)
  })
  }
}