package com.dalman.hanggman

object GameConstants {
    val animals = listOf(
        "ANT", "BAT", "BEE", "CAT", "COW", "DOG", "EEL", "EMU", "FLY", "FOX",
        "GNU", "HEN", "HOG", "JAY", "PIG", "RAM", "RAT", "YAK",

        // 4-letter animals
        "BEAR", "BIRD", "BUCK", "BULL", "CALF", "CLAM", "COLT", "CRAB", "CROW",
        "DEER", "DOVE", "DUCK", "FISH", "FLEA", "FROG", "GNAT", "GOAT", "HARE",
        "HAWK", "LAMB", "LION", "MOLE", "MULE", "NEWT", "PONY", "SWAN", "TOAD",
        "WASP", "WOLF", "WORM",

        // 5-letter animals
        "CRANE", "EAGLE", "GECKO", "GOOSE", "HORSE", "HYENA", "LLAMA", "MOOSE",
        "MOUSE", "OTTER", "PANDA", "QUAIL", "RAVEN", "SHARK", "SHEEP", "SKUNK",
        "SLOTH", "SNAIL", "SNAKE", "SQUID", "STORK", "SWINE", "TIGER", "TROUT",
        "VIPER", "WHALE", "ZEBRA",

        // 6-letter animals
        "DONKEY", "FALCON", "GIBBON", "JAGUAR", "LIZARD", "MAGPIE", "MONKEY",
        "PARROT", "RABBIT", "SALMON", "SPIDER", "TOUCAN", "TURTLE", "WALRUS",
        "WEASEL",

        // 7-letter animals
        "BUFFALO", "CHICKEN", "DOLPHIN", "GORILLA", "HAMSTER", "LEOPARD",
        "LOBSTER", "PEACOCK", "PENGUIN", "ROOSTER", "SPARROW", "VULTURE",
        "HAMSTER",

        // 8-letter animals
        "ANTELOPE", "CARDINAL", "CHIPMUNK", "FLAMINGO", "HONEYBEE", "MONGOOSE",
        "REINDEER", "SCORPION", "SQUIRREL", "TORTOISE"
    )

    val country = listOf(
        // 4-letter countries
        "CUBA", "IRAN", "IRAQ", "LAOS", "OMAN", "PERU", "TOGO", "CHAD", "FIJI", "MALI",
        // 5-letter countries
        "CHINA", "EGYPT", "FRANCE", "GHANA", "INDIA", "ITALY", "JAPAN", "KENYA", "LIBYA", "NIGER",
        "QATAR", "SPAIN", "SUDAN", "SYRIA", "TONGA", "WALES", "YEMEN",
        // 6-letter countries
        "BRAZIL", "CANADA", "FRANCE", "GREECE", "ISRAEL", "JORDAN", "KUWAIT", "MEXICO", "NORWAY", "PANAMA",
        "POLAND", "RUSSIA", "SWEDEN", "TAIWAN", "TURKEY",
        // 7-letter countries
        "ALBANIA", "AUSTRIA", "BELARUS", "BELGIUM", "BOLIVIA", "CROATIA", "DENMARK", "ECUADOR", "ENGLAND",
        "FINLAND", "GEORGIA", "GERMANY", "HUNGARY", "ICELAND", "IRELAND", "MYANMAR", "NIGERIA", "ROMANIA",
        "UKRAINE", "URUGUAY",
        // 8-letter countries
        "BULGARIA", "CAMEROON", "COLOMBIA", "ETHIOPIA", "HONDURAS", "MALAYSIA", "PORTUGAL", "SCOTLAND", "SLOVAKIA", "TANZANIA"
    )

    val food = listOf(
        "PEAR", "PLUM", "LIME", "KIWI", "DATE", "FIGS",
        // Vegetables
        "CORN", "BEET", "KALE", "LEEK", "BEAN", "YAMS",
        // Grains & baked
        "RICE", "CAKE", "ROLL", "TACO", "PITA", "NAAN",
        // Proteins
        "BEEF", "LAMB", "PORK", "DUCK", "TUNA", "EGGS", "CRAB", "CLAM",
        // Dairy
        "MILK", "BRIE", "FETA",
        // Drinks
        "SODA", "BEER", "WINE",
        // Condiments & herbs
        "SALT", "MAYO", "DILL", "SAGE", "HERB", "MISO",
        // Snacks & extras
        "NUTS", "CHIP", "WRAP", "MEAT", "FISH", "LARD",
        // Easy bonus words
        "OATS", "LOIN", "RUMP", "RIND", "ROES", "BUNS",
        "LARD", "SUET", "TOFU", "OKRA"
    )

    enum class Category {
        ANIMALS,
        COUNTRY,
        FOOD,
        RANDOM
    }

    fun getRandomWord(category: Category = Category.RANDOM): String {
        return when (category) {
            Category.ANIMALS -> animals.random()
            Category.COUNTRY -> country.random()
            Category.FOOD -> food.random()
            Category.RANDOM -> listOf(animals, country, food).random().random()
        }
    }
}