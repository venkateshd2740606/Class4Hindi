package com.class4hindi.engine

import com.class4hindi.domain.model.HindiAlphabetEntry

object Class4HindiAlphabetBank {

    val all: List<HindiAlphabetEntry> = listOf(
        entry("नीला आकाश सुंदर है।", "neela aakash", "नीला आकाश सुंदर है।", "The blue sky is beautiful", "☁️", listOf("हरा", "लाल", "काला"), quizPrompt = "What colour is the sky?"),
        entry("बच्चे पार्क में खेल रहे हैं।", "park", "बच्चे पार्क में खेल रहे हैं।", "Children playing in park", "🌳", listOf("स्कूल", "घर", "बाज़ार"), quizPrompt = "Where are children playing?"),
        entry("मोर रंग-बिरंगा होता है।", "mor", "मोर रंग-बिरंगा होता है।", "Peacock is colourful", "🦚", listOf("काला", "सफ़ेद", "भूरा"), quizPrompt = "How is the peacock?"),
        entry("गाय हमें दूध देती है।", "gay doodh", "गाय हमें दूध देती है।", "Cow gives us milk", "🐄", listOf("अंडा", "माँस", "चावल"), quizPrompt = "What does cow give?"),
        entry("पुस्तकालय में शांति रहती है।", "library", "पुस्तकालय में शांति रहती है।", "Library is quiet", "📚", listOf("शोर", "गंदगी", "भीड़"), quizPrompt = "How is the library?"),
        entry("सूर्य पूर्व दिशा में उगता है।", "purab", "सूर्य पूर्व दिशा में उगता है।", "Sun rises in east", "🌅", listOf("पश्चिम", "उत्तर", "दक्षिण"), quizPrompt = "Which direction?"),
        entry("हाथी सबसे बड़ा जानवर है।", "haathi", "हाथी सबसे बड़ा जानवर है।", "Elephant is largest animal", "🐘", listOf("चूहा", "बिल्ली", "खरगोश"), quizPrompt = "Which is largest?"),
        entry("बारिश से नदी भर जाती है।", "nadi", "बारिश से नदी भर जाती है।", "River fills with rain", "🌊", listOf("सूख जाती है", "जम जाती है", "गायब होती है"), quizPrompt = "What happens to river?"),
        entry("मधुमक्खी शहद बनाती है।", "madhumakkhi", "मधुमक्खी शहद बनाती है।", "Bee makes honey", "🐝", listOf("दूध", "चावल", "नमक"), quizPrompt = "What does bee make?"),
        entry("पेड़ ऑक्सीजन देते हैं।", "oxygen", "पेड़ ऑक्सीजन देते हैं।", "Trees give oxygen", "🌳", listOf("धुआँ", "पानी", "रेत"), quizPrompt = "What do trees give?"),
        entry("हमें स्वच्छता बनाए रखनी चाहिए।", "swachhta", "हमें स्वच्छता बनाए रखनी चाहिए।", "We should stay clean", "🧹", listOf("गंदगी", "कचरा", "धूल"), quizPrompt = "What should we maintain?"),
        entry("ईमानदारी अच्छा गुण है।", "imaandaari", "ईमानदारी अच्छा गुण है।", "Honesty is good quality", "⭐", listOf("झूठ", "चोरी", "लालच"), quizPrompt = "Which is a good quality?"),
        entry("संज्ञा: राम", "sangya ram", "संज्ञा: राम", "Ram is a proper noun", "👦", listOf("क्रिया", "सर्वनाम", "विशेषण"), quizPrompt = "What part of speech is राम?"),
        entry("संज्ञा: किताब", "sangya kitab", "संज्ञा: किताब", "Book is common noun", "📚", listOf("पढ़ना", "वह", "अच्छी"), quizPrompt = "What is किताब?"),
        entry("संज्ञा: दिल्ली", "sangya delhi", "संज्ञा: दिल्ली", "Delhi is place noun", "🏙️", listOf("जाना", "यह", "बड़ी"), quizPrompt = "What is दिल्ली?"),
        entry("संज्ञा: खुशी", "sangya khushi", "संज्ञा: खुशी", "Happiness is abstract noun", "😊", listOf("खुश", "वह", "बहुत"), quizPrompt = "What is खुशी?"),
        entry("संज्ञा: गाय", "sangya gay", "संज्ञा: गाय", "Cow is animal noun", "🐄", listOf("दूध देती", "वह", "काली"), quizPrompt = "What is गाय?"),
        entry("संज्ञा: स्कूल", "sangya school", "संज्ञा: स्कूल", "School is place noun", "🏫", listOf("पढ़ना", "हमारा", "नया"), quizPrompt = "What is स्कूल?"),
        entry("संज्ञा: गुण", "sangya gun", "संज्ञा: गुण", "Quality is abstract noun", "✨", listOf("अच्छा", "यह", "बड़ा"), quizPrompt = "What is गुण?"),
        entry("संज्ञा: फूल", "sangya phool", "संज्ञा: फूल", "Flower is thing noun", "🌸", listOf("खिलना", "यह", "सुंदर"), quizPrompt = "What is फूल?"),
        entry("सर्वनाम: मैं", "main", "सर्वनाम: मैं", "I - first person", "🙋", listOf("तू", "वह", "यह"), quizPrompt = "Which is first person?"),
        entry("सर्वनाम: तुम", "tum", "सर्वनाम: तुम", "You - second person", "👆", listOf("मैं", "वह", "हम"), quizPrompt = "Which is second person?"),
        entry("सर्वनाम: वह", "vah", "सर्वनाम: वह", "He/She - third person", "👤", listOf("मैं", "तुम", "हम"), quizPrompt = "Which is third person?"),
        entry("सर्वनाम: हम", "hum", "सर्वनाम: हम", "We - first person plural", "👥", listOf("मैं", "तुम", "वे"), quizPrompt = "Which means we?"),
        entry("सर्वनाम: यह", "yah", "सर्वनाम: यह", "This - demonstrative", "👉", listOf("वह", "कौन", "क्या"), quizPrompt = "Which means this?"),
        entry("सर्वनाम: कौन", "kaun", "सर्वनाम: कौन", "Who - interrogative", "❓", listOf("क्या", "कहाँ", "कब"), quizPrompt = "Which means who?"),
        entry("सर्वनाम: अपना", "apna", "सर्वनाम: अपना", "Own - reflexive", "🪞", listOf("मेरा", "उसका", "तुम्हारा"), quizPrompt = "Which means own?"),
        entry("सर्वनाम: कोई", "koi", "सर्वनाम: कोई", "Someone - indefinite", "🤷", listOf("सब", "कुछ", "कहीं"), quizPrompt = "Which means someone?"),
        entry("क्रिया: खाना", "khana", "क्रिया: खाना", "To eat - action verb", "🍽️", listOf("खाना (noun)", "अच्छा", "प्लेट"), quizPrompt = "Which is verb?"),
        entry("क्रिया: पढ़ना", "padhna", "क्रिया: पढ़ना", "To read - action verb", "📖", listOf("किताब", "स्कूल", "अध्यापक"), quizPrompt = "Which is verb?"),
        entry("क्रिया: दौड़ना", "daudna", "क्रिया: दौड़ना", "To run - action verb", "🏃", listOf("दौड़", "तेज़", "रास्ता"), quizPrompt = "Which is verb?"),
        entry("क्रिया: सोना", "sona", "क्रिया: सोना", "To sleep - action verb", "😴", listOf("बिस्तर", "रात", "सपना"), quizPrompt = "Which is verb?"),
        entry("क्रिया: लिखना", "likhna", "क्रिया: लिखना", "To write - action verb", "✍️", listOf("कलम", "कागज", "पत्र"), quizPrompt = "Which is verb?"),
        entry("क्रिया: गाना", "gana", "क्रिया: गाना", "To sing - action verb", "🎵", listOf("गाना (noun)", "सुर", "संगीत"), quizPrompt = "Which is verb?"),
        entry("क्रिया: हँसना", "hansna", "क्रिया: हँसना", "To laugh - action verb", "😄", listOf("हँसी", "मज़ाक", "चेहरा"), quizPrompt = "Which is verb?"),
        entry("अनुच्छेद: मेरा स्कूल", "para school", "अनुच्छेद: मेरा स्कूल", "Write about your school", "🏫", listOf("घर", "बाज़ार", "पार्क"), quizPrompt = "Topic for paragraph?"),
        entry("अनुच्छेद: मेरी दादी", "para dadi", "अनुच्छेद: मेरी दादी", "Write about grandmother", "👵", listOf("दादा", "माँ", "बहन"), quizPrompt = "Topic for paragraph?"),
        entry("अनुच्छेद: वर्षा ऋतु", "para varsha", "अनुच्छेद: वर्षा ऋतु", "Write about rainy season", "🌧️", listOf("गर्मी", "सर्दी", "बसंत"), quizPrompt = "Topic for paragraph?"),
        entry("अनुच्छेद: राष्ट्रीय पर्व", "para parv", "अनुच्छेद: राष्ट्रीय पर्व", "Write about national festival", "🎉", listOf("खेल", "भोजन", "यात्रा"), quizPrompt = "Topic for paragraph?"),
        entry("अनुच्छेद: स्वच्छ भारत", "para swachh", "अनुच्छेद: स्वच्छ भारत", "Write about clean India", "🇮🇳", listOf("खेल भारत", "शिक्षित भारत", "हरित भारत"), quizPrompt = "Topic for paragraph?"),
    )

    fun byIndex(index: Int): HindiAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): HindiAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>,
        quizPrompt: String? = null
    ): HindiAlphabetEntry = HindiAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors,
        quizPrompt = quizPrompt
    )
}
