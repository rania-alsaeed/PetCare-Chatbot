//RecommendationEngine.scala
package myapp.recommendation

case class PetCareItem(
    name: String,
    petType: String,
    category: String,
    ageGroup: String,
    description: String
)

object RecommendationEngine {

    val knowledgeBase: List[PetCareItem] = List(
        // DOG
        PetCareItem("Dog Food Premium", "dog", "food", "adult",
            "Healthy food for adult dogs"),

        PetCareItem("Dog Shampoo", "dog", "hygiene", "all",
            "Shampoo for shiny dog fur"),

        PetCareItem("Dog Bed", "dog", "accessory", "all",
            "Comfortable sleeping bed"),

        PetCareItem("Puppy Food", "dog", "food", "puppy",
            "Nutritious food for puppies"),

        // CAT
        PetCareItem("Cat Milk", "cat", "food", "kitten",
            "Nutritious milk for kittens"),

        PetCareItem("Cat Toy Mouse", "cat", "toy", "all",
            "Fun toy for cats"),

        PetCareItem("Cat Brush", "cat", "hygiene", "all",
            "Soft brush for cat fur"),

        PetCareItem("Cat Scratching Post", "cat", "accessory", "adult",
            "Protect furniture from scratching"),

        // BIRD
        PetCareItem("Bird Cage", "bird", "accessory", "all",
            "Large comfortable bird cage"),

        PetCareItem("Bird Vitamins", "bird", "health", "all",
            "Vitamins for healthy birds"),

        PetCareItem("Bird Swing", "bird", "toy", "all",
            "Fun swing for birds"),

        PetCareItem("Bird Food Mix", "bird", "food", "all",
            "Mixed seeds for birds"),
    )


    def recommend(
    preferences: Map[String, String], 
    data: List[PetCareItem]
): Option[List[PetCareItem]] = {

    val targetPet = preferences.getOrElse("petType", "").toLowerCase
    val targetCat = preferences.getOrElse("category", "").toLowerCase

    val results = data.filter { item =>
        val matchesPet = item.petType.toLowerCase == targetPet

        val matchesCat = targetCat == "" || item.category.toLowerCase == targetCat
        matchesPet && matchesCat
    }

    if (results.isEmpty) None else Some(results)
}

    def explainRecommendation(item: PetCareItem): String = {

        s"${item.name} was recommended because it matches your pet type and preferred category."
    }

}
