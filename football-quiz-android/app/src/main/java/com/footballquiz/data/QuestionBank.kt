package com.footballquiz.data

import com.footballquiz.model.Difficulty
import com.footballquiz.model.LocalizedOptions
import com.footballquiz.model.LocalizedText
import com.footballquiz.model.MatchMeta
import com.footballquiz.model.QuizMode
import com.footballquiz.model.QuizQuestion
import java.time.LocalDate

/**
 * 36 original, verified multilingual football quiz questions (AR / FR / EN).
 * Includes historic match-based fixtures with verified full-time scores.
 */
object QuestionBank {

    val allQuestions: List<QuizQuestion> = listOf(
    QuizQuestion(
        id = "e-t-01",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("كأس العالم", "Coupe du Monde", "World Cup"),
        question = LocalizedText("أي منتخب فاز بكأس العالم لكرة القدم 2022 في قطر؟", "Quelle sélection a remporté la Coupe du Monde 2022 au Qatar ?", "Which national team won the 2022 FIFA World Cup in Qatar?"),
        options = LocalizedOptions(
            ar = listOf("فرنسا", "الأرجنتين", "البرازيل", "المغرب"),
            fr = listOf("France", "Argentine", "Brésil", "Maroc"),
            en = listOf("France", "Argentina", "Brazil", "Morocco")
        ),
        correctIndex = 1,
        explanation = LocalizedText("توجت الأرجنتين بلقبها الثالث في تاريخها بعد الفوز على فرنسا بركلات الترجيح 4-2.", "L’Argentine a décroché sa troisième étoile face à la France aux tirs au but (4-2).", "Argentina lifted their third World Cup title by defeating France 4–2 on penalties."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-02",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("قوانين اللعبة", "Règles du jeu", "Rules"),
        question = LocalizedText("كم عدد اللاعبين الأساسيين لكل فريق داخل أرضية الملعب؟", "Combien de joueurs titulaires chaque équipe aligne-t-elle sur le terrain ?", "How many players per team are allowed on the pitch at kickoff?"),
        options = LocalizedOptions(
            ar = listOf("9 لاعبين", "10 لاعبين", "11 لاعباً", "12 لاعباً"),
            fr = listOf("9 joueurs", "10 joueurs", "11 joueurs", "12 joueurs"),
            en = listOf("9 players", "10 players", "11 players", "12 players")
        ),
        correctIndex = 2,
        explanation = LocalizedText("يتكون كل فريق من 11 لاعباً أساسياً داخل الملعب، من بينهم حارس مرمى واحد.", "Chaque équipe compte 11 joueurs sur le terrain, dont un gardien de but.", "Each side fields 11 players on the pitch, including one designated goalkeeper."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-03",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("دوري الأبطال", "Ligue des Champions", "Champions League"),
        question = LocalizedText("أي نادٍ يحمل الرقم القياسي في عدد ألقاب دوري أبطال أوروبا؟", "Quel club détient le record de titres en Ligue des Champions ?", "Which club holds the all-time record for UEFA Champions League titles?"),
        options = LocalizedOptions(
            ar = listOf("ميلان", "برشلونة", "ريال مدريد", "بايرن ميونخ"),
            fr = listOf("AC Milan", "FC Barcelone", "Real Madrid", "Bayern Munich"),
            en = listOf("AC Milan", "FC Barcelona", "Real Madrid", "Bayern Munich")
        ),
        correctIndex = 2,
        explanation = LocalizedText("ريال مدريد هو النادي الأكثر تتويجاً بالبطولة الأوروبية بـ15 لقباً.", "Le Real Madrid domine le palmarès européen avec 15 sacres.", "Real Madrid leads the competition history with 15 European Cups / Champions League titles."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-04",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("أساطير", "Légendes", "Legends"),
        question = LocalizedText("في أي بلد وُلد النجم البرتغالي كريستيانو رونالدو؟", "Dans quel pays est né Cristiano Ronaldo ?", "In which country was Cristiano Ronaldo born?"),
        options = LocalizedOptions(
            ar = listOf("إسبانيا", "البرازيل", "البرتغال", "إيطاليا"),
            fr = listOf("Espagne", "Brésil", "Portugal", "Italie"),
            en = listOf("Spain", "Brazil", "Portugal", "Italy")
        ),
        correctIndex = 2,
        explanation = LocalizedText("وُلد كريستيانو رونالدو في جزيرة ماديرا بالبرتغال عام 1985.", "Il est né à Funchal, sur l’île de Madère au Portugal, en 1985.", "Cristiano Ronaldo was born in Funchal on the island of Madeira, Portugal, in 1985."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-05",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("الكرة العربية", "Football Arabe", "World Cup"),
        question = LocalizedText("أي منتخب عربي وأفريقي بلغ نصف نهائي كأس العالم لأول مرة عام 2022؟", "Quelle équipe africaine et arabe a atteint les demi-finales du Mondial 2022 ?", "Which African and Arab nation became the first to reach a World Cup semi-final in 2022?"),
        options = LocalizedOptions(
            ar = listOf("تونس", "الجزائر", "المغرب", "مصر"),
            fr = listOf("Tunisie", "Algérie", "Maroc", "Égypte"),
            en = listOf("Tunisia", "Algeria", "Morocco", "Egypt")
        ),
        correctIndex = 2,
        explanation = LocalizedText("صنع المنتخب المغربي التاريخ في قطر 2022 بتأهله إلى نصف النهائي كأول منتخب عربي وأفريقي.", "Le Maroc est entré dans l’histoire en devenant le premier demi-finaliste africain et arabe.", "Morocco made history in Qatar 2022 by knocking out Spain and Portugal to reach the final four."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-06",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("الدوري الإنجليزي", "Premier League", "Premier League"),
        question = LocalizedText("ما هو لقب نادي ليفربول الإنجليزي؟", "Quel est le surnom emblématique du Liverpool FC ?", "What is the famous nickname of Liverpool FC?"),
        options = LocalizedOptions(
            ar = listOf("الشياطين الحمر", "الريدز", "المدفعجية", "البلوز"),
            fr = listOf("Les Red Devils", "Les Reds", "Les Gunners", "Les Blues"),
            en = listOf("The Red Devils", "The Reds", "The Gunners", "The Blues")
        ),
        correctIndex = 1,
        explanation = LocalizedText("يُعرف نادي ليفربول بلقب الريدز نسبةً إلى قميصه الأحمر التاريخي.", "Liverpool est surnommé les Reds en référence à son maillot rouge légendaire.", "Liverpool FC is nicknamed The Reds after adopting an all-red home kit in the 1960s."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-07",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("جوائز", "Récompenses", "Awards"),
        question = LocalizedText("ما اسم الجائزة السنوية الفردية الأشهر لأفضل لاعب كرة قدم في العالم؟", "Comment s’appelle le trophée individuel annuel le plus prestigieux du football ?", "What is the name of the famous annual award for the world’s best footballer?"),
        options = LocalizedOptions(
            ar = listOf("الحذاء الفضي", "الكرة الذهبية", "كأس الملك", "درع الدوري"),
            fr = listOf("Soulier d’argent", "Ballon d’Or", "Coupe du Roi", "Bouclier d’or"),
            en = listOf("Silver Boot", "Ballon d’Or", "King’s Cup", "League Shield")
        ),
        correctIndex = 1,
        explanation = LocalizedText("الكرة الذهبية (Ballon d’Or) تُمنح سنوياً منذ عام 1956 من مجلة فرانس فوتبول.", "Le Ballon d’Or est décerné chaque année par France Football depuis 1956.", "The Ballon d’Or has been presented annually by France Football since 1956."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-t-08",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.EASY,
        category = LocalizedText("كأس العالم", "Coupe du Monde", "World Cup"),
        question = LocalizedText("أي دولة فازت بكأس العالم خمس مرات أكثر من أي بلد آخر؟", "Quel pays a remporté la Coupe du Monde à cinq reprises ?", "Which country has won the FIFA World Cup five times?"),
        options = LocalizedOptions(
            ar = listOf("ألمانيا", "إيطاليا", "الأرجنتين", "البرازيل"),
            fr = listOf("Allemagne", "Italie", "Argentine", "Brésil"),
            en = listOf("Germany", "Italy", "Argentina", "Brazil")
        ),
        correctIndex = 3,
        explanation = LocalizedText("توجت البرازيل باللقب أعوام 1958، 1962، 1970، 1994، و2002.", "Le Brésil s’est imposé en 1958, 1962, 1970, 1994 et 2002.", "Brazil lifted the trophy in 1958, 1962, 1970, 1994, and 2002."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "e-m-01",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.EASY,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("ما هي النتيجة النهائية بعد الوقت الإضافي قبل ركلات الترجيح في نهائي مونديال 2022؟", "Quel était le score après prolongation avant les tirs au but lors de la finale du Mondial 2022 ?", "What was the score after extra time before penalties in the 2022 World Cup Final?"),
        options = LocalizedOptions(
            ar = listOf("2 - 2", "3 - 3", "2 - 1", "1 - 1"),
            fr = listOf("2 - 2", "3 - 3", "2 - 1", "1 - 1"),
            en = listOf("2 - 2", "3 - 3", "2 - 1", "1 - 1")
        ),
        correctIndex = 1,
        explanation = LocalizedText("انتهى النهائي الأسطوري بتعادل 3-3 بعد هاتريك مبابي وثنائية ميسي، قبل فوز الأرجنتين 4-2 بركلات الترجيح.", "Match fou conclu sur 3-3 (triplé de Mbappé, doublé de Messi), avant le 4-2 argentin aux tirs au but.", "The thriller ended 3–3 after extra time (Mbappé hat-trick, Messi brace) before Argentina won 4–2 on penalties."),
        matchMeta = MatchMeta(
            competition = LocalizedText("كأس العالم FIFA", "Coupe du Monde FIFA", "FIFA World Cup"),
            date = "2022-12-18",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("الأرجنتين", "Argentine", "Argentina"),
            awayTeam = LocalizedText("فرنسا", "France", "France"),
            scoreReveal = "3 - 3 (4-2 P)"
        )
    ),
    QuizQuestion(
        id = "e-m-02",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.EASY,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("ما نتيجة نهائي كأس العالم 2018 بين فرنسا وكرواتيا؟", "Quel fut le score final de France – Croatie en finale du Mondial 2018 ?", "What was the final score of the 2018 World Cup Final between France and Croatia?"),
        options = LocalizedOptions(
            ar = listOf("4 - 2", "2 - 0", "3 - 1", "2 - 1"),
            fr = listOf("4 - 2", "2 - 0", "3 - 1", "2 - 1"),
            en = listOf("4 - 2", "2 - 0", "3 - 1", "2 - 1")
        ),
        correctIndex = 0,
        explanation = LocalizedText("فازت فرنسا بنتيجة 4-2 في موسكو لتحقق لقبها الثاني في كأس العالم.", "La France a battu la Croatie 4-2 à Moscou pour décrocher sa deuxième étoile.", "France beat Croatia 4–2 in Moscow to capture their second World Cup crown."),
        matchMeta = MatchMeta(
            competition = LocalizedText("كأس العالم FIFA", "Coupe du Monde FIFA", "FIFA World Cup"),
            date = "2018-07-15",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("فرنسا", "France", "France"),
            awayTeam = LocalizedText("كرواتيا", "Croatie", "Croatia"),
            scoreReveal = "4 - 2"
        )
    ),
    QuizQuestion(
        id = "e-m-03",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.EASY,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("كم انتهت مواجهة ألمانيا والبرازيل الشهيرة في نصف نهائي مونديال 2014؟", "Quel score historique a conclu Brésil – Allemagne en demi-finale du Mondial 2014 ?", "What was the famous final score of the 2014 World Cup semi-final between Brazil and Germany?"),
        options = LocalizedOptions(
            ar = listOf("5 - 0", "6 - 1", "7 - 1", "4 - 1"),
            fr = listOf("5 - 0", "6 - 1", "7 - 1", "4 - 1"),
            en = listOf("5 - 0", "6 - 1", "7 - 1", "4 - 1")
        ),
        correctIndex = 2,
        explanation = LocalizedText("حققت ألمانيا فوزاً تاريخياً بنتيجة 7-1 على أرض البرازيل في بيلو هوريزونتي.", "L’Allemagne s’est imposée 7-1 à Belo Horizonte dans l’un des matchs les plus marquants de l’histoire.", "Germany defeated host nation Brazil 7–1 in Belo Horizonte in one of football’s most shocking matches."),
        matchMeta = MatchMeta(
            competition = LocalizedText("كأس العالم FIFA", "Coupe du Monde FIFA", "FIFA World Cup"),
            date = "2014-07-08",
            stage = LocalizedText("نصف النهائي", "Demi-finale", "Semi-final"),
            homeTeam = LocalizedText("البرازيل", "Brésil", "Brazil"),
            awayTeam = LocalizedText("ألمانيا", "Allemagne", "Germany"),
            scoreReveal = "1 - 7"
        )
    ),
    QuizQuestion(
        id = "e-m-04",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.EASY,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("ما هي نتيجة نهائي بطولة يورو 2024 بين إسبانيا وإنجلترا في برلين؟", "Quel a été le score de la finale de l’Euro 2024 entre l’Espagne et l’Angleterre ?", "What was the score of the UEFA Euro 2024 Final between Spain and England in Berlin?"),
        options = LocalizedOptions(
            ar = listOf("1 - 0", "2 - 1", "3 - 0", "2 - 0"),
            fr = listOf("1 - 0", "2 - 1", "3 - 0", "2 - 0"),
            en = listOf("1 - 0", "2 - 1", "3 - 0", "2 - 0")
        ),
        correctIndex = 1,
        explanation = LocalizedText("سجل ميكيل أويارزابال هدف الفوز المتأخر لتنتصر إسبانيا 2-1 وتحصد لقبها الرابع.", "Mikel Oyarzabal a offert le sacre à l’Espagne (2-1) en fin de rencontre.", "Mikel Oyarzabal scored a late winner as Spain beat England 2–1 for a record fourth Euro title."),
        matchMeta = MatchMeta(
            competition = LocalizedText("بطولة أمم أوروبا", "UEFA Euro", "UEFA Euro"),
            date = "2024-07-14",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("إسبانيا", "Espagne", "Spain"),
            awayTeam = LocalizedText("إنجلترا", "Angleterre", "England"),
            scoreReveal = "2 - 1"
        )
    ),
    QuizQuestion(
        id = "m-t-01",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("كأس الأمم الأفريقية", "CAN", "Africa Cup"),
        question = LocalizedText("أي منتخب يحمل الرقم القياسي في عدد ألقاب كأس الأمم الأفريقية؟", "Quel pays détient le record de titres en Coupe d’Afrique des Nations ?", "Which nation holds the record for the most Africa Cup of Nations titles?"),
        options = LocalizedOptions(
            ar = listOf("الكاميرون", "نيجيريا", "مصر", "غانا"),
            fr = listOf("Cameroun", "Nigeria", "Égypte", "Ghana"),
            en = listOf("Cameroon", "Nigeria", "Egypt", "Ghana")
        ),
        correctIndex = 2,
        explanation = LocalizedText("تتصدر مصر السجل التاريخي للبطولة بسبعة ألقاب قارية.", "L’Égypte domine le palmarès africain avec sept trophées.", "Egypt has won a record seven Africa Cup of Nations titles."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-02",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("دوري الأبطال", "Ligue des Champions", "Champions League"),
        question = LocalizedText("في أي مدينة أُقيم نهائي دوري أبطال أوروبا 2005 الذي عُرف بمعجزة ليفربول؟", "Dans quelle ville s’est déroulée la finale de Ligue des Champions 2005 ?", "In which city was the dramatic 2005 UEFA Champions League Final played?"),
        options = LocalizedOptions(
            ar = listOf("أثينا", "إسطنبول", "لشبونة", "ميلانو"),
            fr = listOf("Athènes", "Istanbul", "Lisbonne", "Milan"),
            en = listOf("Athens", "Istanbul", "Lisbon", "Milan")
        ),
        correctIndex = 1,
        explanation = LocalizedText("أقيم النهائي في ملعب أتاتورك بإسطنبول وعاد ليفربول من 0-3 إلى 3-3 أمام ميلان.", "Le stade Atatürk d’Istanbul a été le théâtre de la remontée historique de Liverpool.", "Istanbul’s Atatürk Olympic Stadium hosted Liverpool’s legendary comeback from 3–0 down against AC Milan."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-03",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("ملاعب", "Stades", "Stadiums"),
        question = LocalizedText("ما اسم الملعب الرسمي لنادي بوروسيا دورتموند الألماني؟", "Comment s’appelle le célèbre stade du Borussia Dortmund ?", "What is the home stadium of Borussia Dortmund called?"),
        options = LocalizedOptions(
            ar = listOf("أليانز أرينا", "سيغنال إيدونا بارك", "ريد بول أرينا", "فيلتينس أرينا"),
            fr = listOf("Allianz Arena", "Signal Iduna Park", "Red Bull Arena", "Veltins-Arena"),
            en = listOf("Allianz Arena", "Signal Iduna Park", "Red Bull Arena", "Veltins-Arena")
        ),
        correctIndex = 1,
        explanation = LocalizedText("سيغنال إيدونا بارك يشتهر بمدرج «الجدار الأصفر» العملاق.", "Le Signal Iduna Park est célèbre dans le monde entier pour son Mur Jaune.", "Signal Iduna Park (Westfalenstadion) is world-famous for its towering Yellow Wall terrace."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-04",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("الدوري الإسباني", "LaLiga", "LaLiga"),
        question = LocalizedText("من هو اللاعب العربي الذي توج بجائزة أفضل لاعب في الدوري الإنجليزي عام 2016؟", "Quel joueur algérien a été élu meilleur joueur de Premier League en 2016 ?", "Which Algerian winger won the PFA Players’ Player of the Year award in 2016?"),
        options = LocalizedOptions(
            ar = listOf("محمد صلاح", "رياض محرز", "حكيم زياش", "سفيان فيغولي"),
            fr = listOf("Mohamed Salah", "Riyad Mahrez", "Hakim Ziyech", "Sofiane Feghouli"),
            en = listOf("Mohamed Salah", "Riyad Mahrez", "Hakim Ziyech", "Sofiane Feghouli")
        ),
        correctIndex = 1,
        explanation = LocalizedText("قاد رياض محرز ليستر سيتي لمعجزة الدوري الإنجليزي 2015-2016 ونال جائزة الأفضل.", "Riyad Mahrez a été sacré lors de l’incroyable titre de Leicester City en 2015-2016.", "Riyad Mahrez inspired Leicester City’s iconic 2015–16 Premier League title triumph."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-05",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("كأس العالم", "Coupe du Monde", "World Cup"),
        question = LocalizedText("من هو الهداف التاريخي لنهائيات كأس العالم للرجال؟", "Qui est le meilleur buteur de l’histoire de la Coupe du Monde masculine ?", "Who is the all-time leading goalscorer in men’s FIFA World Cup history?"),
        options = LocalizedOptions(
            ar = listOf("رونالدو الظاهرة", "ليونيل ميسي", "ميروسلاف كلوزه", "جيرد مولر"),
            fr = listOf("Ronaldo Nazário", "Lionel Messi", "Miroslav Klose", "Gerd Müller"),
            en = listOf("Ronaldo Nazário", "Lionel Messi", "Miroslav Klose", "Gerd Müller")
        ),
        correctIndex = 2,
        explanation = LocalizedText("سجل الألماني ميروسلاف كلوزه 16 هدفاً في أربع نسخ من كأس العالم.", "L’Allemand Miroslav Klose a inscrit 16 buts entre 2002 et 2014.", "Germany’s Miroslav Klose scored 16 goals across four World Cup tournaments (2002–2014)."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-06",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("الدوري الفرنسي", "Ligue 1", "European Clubs"),
        question = LocalizedText("أي نادٍ فرنسي يُعد الوحيد الذي توج بدوري أبطال أوروبا حتى عام 2024؟", "Quel club français est resté l’unique vainqueur de la Ligue des Champions jusqu’en 2024 ?", "Which French club was the sole Champions League winner from France through 2024?"),
        options = LocalizedOptions(
            ar = listOf("باريس سان جيرمان", "أولمبيك ليون", "أولمبيك مارسيليا", "موناكو"),
            fr = listOf("Paris Saint-Germain", "Olympique Lyonnais", "Olympique de Marseille", "AS Monaco"),
            en = listOf("Paris Saint-Germain", "Olympique Lyonnais", "Olympique de Marseille", "AS Monaco")
        ),
        correctIndex = 2,
        explanation = LocalizedText("توج أولمبيك مارسيليا باللقب عام 1993 بفوزه على ميلان 1-0 في ميونخ.", "L’OM a remporté l’édition 1993 en battant l’AC Milan 1-0 à Munich.", "Olympique de Marseille claimed the 1993 trophy by defeating AC Milan 1–0 in Munich."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-07",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("مدربون", "Entraîneurs", "Managers"),
        question = LocalizedText("من هو المدرب الإيطالي الذي حقق لقب دوري أبطال أوروبا خمس مرات كمدرب؟", "Quel entraîneur italien a remporté cinq fois la Ligue des Champions ?", "Which Italian manager has won five UEFA Champions League titles as a coach?"),
        options = LocalizedOptions(
            ar = listOf("فابيو كابيلو", "كارلو أنشيلوتي", "مارتشيلو ليبي", "أنطونيو كونتي"),
            fr = listOf("Fabio Capello", "Carlo Ancelotti", "Marcello Lippi", "Antonio Conte"),
            en = listOf("Fabio Capello", "Carlo Ancelotti", "Marcello Lippi", "Antonio Conte")
        ),
        correctIndex = 1,
        explanation = LocalizedText("حقق أنشيلوتي اللقب مرتين مع ميلان وثلاث مرات مع ريال مدريد.", "Carlo Ancelotti compte deux titres avec l’AC Milan et trois avec le Real Madrid.", "Carlo Ancelotti won twice with AC Milan and three times with Real Madrid."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-t-08",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("الكرة الذهبية", "Ballon d’Or", "Awards"),
        question = LocalizedText("من هو اللاعب الفرنسي الذي فاز بالكرة الذهبية عام 2022؟", "Quel attaquant français a remporté le Ballon d’Or 2022 ?", "Which French striker won the 2022 Ballon d’Or?"),
        options = LocalizedOptions(
            ar = listOf("أنطوان غريزمان", "كريم بنزيما", "كيليان مبابي", "نغولو كانتي"),
            fr = listOf("Antoine Griezmann", "Karim Benzema", "Kylian Mbappé", "N’Golo Kanté"),
            en = listOf("Antoine Griezmann", "Karim Benzema", "Kylian Mbappé", "N’Golo Kanté")
        ),
        correctIndex = 1,
        explanation = LocalizedText("فاز كريم بنزيما بالكرة الذهبية 2022 بعد موسمه التاريخي مع ريال مدريد.", "Karim Benzema a été récompensé après sa saison exceptionnelle en Ligue des Champions.", "Karim Benzema earned the 2022 Ballon d’Or after leading Real Madrid to LaLiga and UCL glory."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "m-m-01",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("ما هي نتيجة إياب نصف نهائي دوري الأبطال 2019 في أنفيلد بين ليفربول وبرشلونة؟", "Quel score a conclu le match retour Liverpool – Barça à Anfield en 2019 ?", "What was the score of the 2019 UCL semi-final second leg between Liverpool and Barcelona at Anfield?"),
        options = LocalizedOptions(
            ar = listOf("3 - 0", "4 - 0", "4 - 1", "5 - 1"),
            fr = listOf("3 - 0", "4 - 0", "4 - 1", "5 - 1"),
            en = listOf("3 - 0", "4 - 0", "4 - 1", "5 - 1")
        ),
        correctIndex = 1,
        explanation = LocalizedText("قلب ليفربول تأخره 0-3 ذهاباً بفوز تاريخي 4-0 في أنفيلد بفضل ركنية أرنولد الذكية.", "Liverpool a renversé le 0-3 de l’aller par un 4-0 mémorable conclu sur le corner rapide d’Alexander-Arnold.", "Liverpool overturned a 3–0 first-leg deficit with a stunning 4–0 victory at Anfield."),
        matchMeta = MatchMeta(
            competition = LocalizedText("دوري أبطال أوروبا", "Ligue des Champions", "Champions League"),
            date = "2019-05-07",
            stage = LocalizedText("إياب نصف النهائي", "Demi-finale retour", "Semi-final 2nd Leg"),
            homeTeam = LocalizedText("ليفربول", "Liverpool", "Liverpool"),
            awayTeam = LocalizedText("برشلونة", "Barcelone", "Barcelona"),
            scoreReveal = "4 - 0"
        )
    ),
    QuizQuestion(
        id = "m-m-02",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("ما هي نتيجة نهائي دوري أبطال أوروبا 2022 بين ريال مدريد وليفربول في باريس؟", "Quel fut le score de la finale de Ligue des Champions 2022 à Paris ?", "What was the final score of the 2022 Champions League Final between Real Madrid and Liverpool?"),
        options = LocalizedOptions(
            ar = listOf("1 - 0", "2 - 0", "2 - 1", "3 - 1"),
            fr = listOf("1 - 0", "2 - 0", "2 - 1", "3 - 1"),
            en = listOf("1 - 0", "2 - 0", "2 - 1", "3 - 1")
        ),
        correctIndex = 0,
        explanation = LocalizedText("سجل فينيسيوس جونيور هدف المباراة الوحيد ليفوز ريال مدريد 1-0 وتألق كورتوا بتصدياته.", "Vinícius Jr a marqué l’unique but du match (1-0), bien aidé par un grand Thibaut Courtois.", "Vinícius Jr scored the sole goal in Real Madrid’s 1–0 win alongside an iconic performance from Thibaut Courtois."),
        matchMeta = MatchMeta(
            competition = LocalizedText("دوري أبطال أوروبا", "Ligue des Champions", "Champions League"),
            date = "2022-05-28",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("ليفربول", "Liverpool", "Liverpool"),
            awayTeam = LocalizedText("ريال مدريد", "Real Madrid", "Real Madrid"),
            scoreReveal = "0 - 1"
        )
    ),
    QuizQuestion(
        id = "m-m-03",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("بأي نتيجة فاز مانشستر يونايتد على بايرن ميونخ في نهائي دوري الأبطال 1999؟", "Sur quel score Manchester United a-t-il renversé le Bayern en finale 1999 ?", "What was the final score when Manchester United stunned Bayern Munich in the 1999 UCL Final?"),
        options = LocalizedOptions(
            ar = listOf("1 - 0", "2 - 1", "3 - 2", "2 - 0"),
            fr = listOf("1 - 0", "2 - 1", "3 - 2", "2 - 0"),
            en = listOf("1 - 0", "2 - 1", "3 - 2", "2 - 0")
        ),
        correctIndex = 1,
        explanation = LocalizedText("سجل شيرينغهام وسولشاير هدفين في الوقت بدل الضائع ليفوز يونايتد 2-1 في كامب نو.", "Sheringham et Solskjaer ont marqué dans le temps additionnel pour offrir un 2-1 mythique.", "Sheringham and Solskjær scored in stoppage time to overturn a 1–0 deficit into a 2–1 win."),
        matchMeta = MatchMeta(
            competition = LocalizedText("دوري أبطال أوروبا", "Ligue des Champions", "Champions League"),
            date = "1999-05-26",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("مانشستر يونايتد", "Man. United", "Man United"),
            awayTeam = LocalizedText("بايرن ميونخ", "Bayern Munich", "Bayern Munich"),
            scoreReveal = "2 - 1"
        )
    ),
    QuizQuestion(
        id = "m-m-04",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.MEDIUM,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("بأي نتيجة حسم مانشستر سيتي مباراة كوينز بارك رينجرز المثيرة للتتويج بالدوري 2012؟", "Quel score final a sacré Manchester City face à QPR lors de la dernière journée 2012 ?", "What was the final score of Manchester City’s iconic 2012 title-clinching match against QPR?"),
        options = LocalizedOptions(
            ar = listOf("2 - 1", "3 - 2", "4 - 3", "3 - 1"),
            fr = listOf("2 - 1", "3 - 2", "4 - 3", "3 - 1"),
            en = listOf("2 - 1", "3 - 2", "4 - 3", "3 - 1")
        ),
        correctIndex = 1,
        explanation = LocalizedText("هدف سيرجيو أغويرو في الدقيقة 93:20 منح السيتي الفوز 3-2 وأول لقب بريميرليغ.", "Le but de Sergio Agüero à 93:20 a scellé le 3-2 et le titre de champion.", "Sergio Agüero’s 93:20 winner sealed a 3–2 victory and City’s first Premier League title."),
        matchMeta = MatchMeta(
            competition = LocalizedText("الدوري الإنجليزي", "Premier League", "Premier League"),
            date = "2012-05-13",
            stage = LocalizedText("الجولة 38", "Journée 38", "Matchweek 38"),
            homeTeam = LocalizedText("مانشستر سيتي", "Man. City", "Man City"),
            awayTeam = LocalizedText("كوينز بارك رينجرز", "QPR", "QPR"),
            scoreReveal = "3 - 2"
        )
    ),
    QuizQuestion(
        id = "h-t-01",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("تاريخ الكأس", "Histoire", "History"),
        question = LocalizedText("أي منتخب فاز بأول نسخة من كأس العالم لكرة القدم عام 1930؟", "Quel pays a remporté la toute première Coupe du Monde en 1930 ?", "Which country won the inaugural FIFA World Cup in 1930?"),
        options = LocalizedOptions(
            ar = listOf("الأرجنتين", "الأوروغواي", "إيطاليا", "البرازيل"),
            fr = listOf("Argentine", "Uruguay", "Italie", "Brésil"),
            en = listOf("Argentina", "Uruguay", "Italy", "Brazil")
        ),
        correctIndex = 1,
        explanation = LocalizedText("استضافت الأوروغواي أول بطولة وتغلبت على الأرجنتين 4-2 في النهائي.", "Pays hôte, l’Uruguay a battu l’Argentine 4-2 à Montevideo.", "Host nation Uruguay beat Argentina 4–2 in Montevideo to win the first World Cup."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-02",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("دوري الأبطال", "Ligue des Champions", "Champions League"),
        question = LocalizedText("من هو اللاعب الوحيد الذي فاز بدوري أبطال أوروبا مع ثلاثة أندية مختلفة؟", "Quel joueur est le seul à avoir remporté la Ligue des Champions avec trois clubs différents ?", "Who is the only player to have won the UEFA Champions League with three different clubs?"),
        options = LocalizedOptions(
            ar = listOf("كلارنس سيدورف", "كريستيانو رونالدو", "زلاتان إبراهيموفيتش", "توني كروس"),
            fr = listOf("Clarence Seedorf", "Cristiano Ronaldo", "Zlatan Ibrahimović", "Toni Kroos"),
            en = listOf("Clarence Seedorf", "Cristiano Ronaldo", "Zlatan Ibrahimović", "Toni Kroos")
        ),
        correctIndex = 0,
        explanation = LocalizedText("فاز الهولندي كلارنس سيدورف بدوري الأبطال مع أياكس (1995)، ريال مدريد (1998)، وميلان (2003 و2007).", "Clarence Seedorf a remporté la C1 avec l’Ajax (1995), le Real Madrid (1998) et l’AC Milan (2003, 2007).", "Clarence Seedorf lifted the trophy with Ajax (1995), Real Madrid (1998), and AC Milan (2003 & 2007)."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-03",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("دوري الأبطال", "Ligue des Champions", "Champions League"),
        question = LocalizedText("ما هو النادي الإنجليزي الذي توج بكأس أوروبا مرتين متتاليتين عامي 1979 و1980؟", "Quel club anglais a remporté deux Coupes d’Europe consécutives en 1979 et 1980 ?", "Which English club famously won back-to-back European Cups in 1979 and 1980?"),
        options = LocalizedOptions(
            ar = listOf("أستون فيلا", "نوتنغهام فورست", "ليدز يونايتد", "ديربي كاونتي"),
            fr = listOf("Aston Villa", "Nottingham Forest", "Leeds United", "Derby County"),
            en = listOf("Aston Villa", "Nottingham Forest", "Leeds United", "Derby County")
        ),
        correctIndex = 1,
        explanation = LocalizedText("تحت قيادة برايان كلوف، حقق نوتنغهام فورست لقبي أوروبا متتاليين رغم أنه يملك لقباً محلياً واحداً فقط.", "Sous Brian Clough, Nottingham Forest a conquis l’Europe deux ans de suite.", "Managed by Brian Clough, Nottingham Forest won the European Cup in both 1979 and 1980."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-04",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("أفريقيا", "Football Africain", "African Football"),
        question = LocalizedText("من هو اللاعب الأفريقي الوحيد الذي فاز بالكرة الذهبية الأوروبية؟", "Qui est le seul joueur africain à avoir remporté le Ballon d’Or ?", "Who is the only African footballer to have won the Ballon d’Or?"),
        options = LocalizedOptions(
            ar = listOf("ديدييه دروغبا", "صامويل إيتو", "جورج وياه", "روجيه ميلا"),
            fr = listOf("Didier Drogba", "Samuel Eto’o", "George Weah", "Roger Milla"),
            en = listOf("Didier Drogba", "Samuel Eto’o", "George Weah", "Roger Milla")
        ),
        correctIndex = 2,
        explanation = LocalizedText("توج الليبيري جورج وياه بالكرة الذهبية عام 1995 بعد تألقه مع باريس وميلان.", "Le Libérien George Weah a été sacré en 1995 après avoir brillé au PSG et à l’AC Milan.", "Liberia’s George Weah won the Ballon d’Or in 1995 after starring for PSG and AC Milan."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-05",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("قوانين اللعبة", "Règles du jeu", "Rules"),
        question = LocalizedText("ما هي المسافة الرسمية لنقطة ركلة الجزاء عن خط المرمى؟", "À quelle distance de la ligne de but se situe le point de penalty ?", "What is the official distance from the goal line to the penalty spot?"),
        options = LocalizedOptions(
            ar = listOf("9 أمتار", "10 أمتار", "11 متراً (12 ياردة)", "12.5 متراً"),
            fr = listOf("9 mètres", "10 mètres", "11 mètres (12 yards)", "12,5 mètres"),
            en = listOf("9 meters", "10 meters", "11 meters (12 yards)", "12.5 meters")
        ),
        correctIndex = 2,
        explanation = LocalizedText("وفق قوانين مجلس الاتحاد الدولي (IFAB) تقع نقطة الجزاء على بعد 11 متراً (12 ياردة) من خط المرمى.", "Selon les Lois du Jeu de l’IFAB, la distance officielle est de 11 mètres (12 yards).", "Under IFAB Laws of the Game, the penalty mark is exactly 11 meters (12 yards) from the goal line."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-06",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("اليورو", "UEFA Euro", "UEFA Euro"),
        question = LocalizedText("أي منتخب فاجأ أوروبا وتوج بلقب يورو 2004 رغم أنه لم يكن مرشحاً؟", "Quelle équipe a créé la sensation en remportant l’Euro 2004 ?", "Which underdog nation famously won UEFA Euro 2004?"),
        options = LocalizedOptions(
            ar = listOf("الدنمارك", "اليونان", "التشيك", "تركيا"),
            fr = listOf("Danemark", "Grèce", "République tchèque", "Turquie"),
            en = listOf("Denmark", "Greece", "Czech Republic", "Turkey")
        ),
        correctIndex = 1,
        explanation = LocalizedText("فازت اليونان بقيادة أوتو ريهاغل على البرتغال المضيفة 1-0 في نهائي لشبونة.", "La Grèce d’Otto Rehhagel a battu le Portugal 1-0 à Lisbonne.", "Otto Rehhagel’s Greece defeated host nation Portugal 1–0 in Lisbon."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-07",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("أرقام قياسية", "Records", "Records"),
        question = LocalizedText("كم هدفاً سجل ليونيل ميسي في موسم واحد بالدوري الإسباني (2011-2012)؟", "Combien de buts Lionel Messi a-t-il inscrits en une seule saison de Liga (2011-2012) ?", "How many LaLiga goals did Lionel Messi score in the record-breaking 2011–12 season?"),
        options = LocalizedOptions(
            ar = listOf("46 هدفاً", "48 هدفاً", "50 هدفاً", "53 هدفاً"),
            fr = listOf("46 buts", "48 buts", "50 buts", "53 buts"),
            en = listOf("46 goals", "48 goals", "50 goals", "53 goals")
        ),
        correctIndex = 2,
        explanation = LocalizedText("سجل ميسي 50 هدفاً في 37 مباراة فقط بالدوري الإسباني ذلك الموسم.", "Messi a signé 50 buts en 37 matchs de championnat espagnol cette saison-là.", "Messi netted an astonishing 50 goals in just 37 LaLiga appearances in 2011–12."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-t-08",
        mode = QuizMode.TRIVIA,
        difficulty = Difficulty.HARD,
        category = LocalizedText("ملاعب", "Stades", "Stadiums"),
        question = LocalizedText("أي ملعب استضاف نهائي كأس العالم مرتين في عامي 1970 و1986؟", "Quel stade mythique a accueilli deux finales de Coupe du Monde en 1970 et 1986 ?", "Which iconic stadium hosted the World Cup Final in both 1970 and 1986?"),
        options = LocalizedOptions(
            ar = listOf("ماراكانا", "أزتيكا", "سانتياغو برنابيو", "ويمبلي"),
            fr = listOf("Maracanã", "Estadio Azteca", "Santiago Bernabéu", "Wembley"),
            en = listOf("Maracanã", "Estadio Azteca", "Santiago Bernabéu", "Wembley")
        ),
        correctIndex = 1,
        explanation = LocalizedText("ملعب أزتيكا في مكسيكو سيتي شهد تتويج بيليه (1970) ومارادونا (1986).", "L’Estadio Azteca de Mexico a vu les sacres de Pelé (1970) et Maradona (1986).", "Mexico City’s Estadio Azteca witnessed Pelé (1970) and Maradona (1986) lift the World Cup."),
        matchMeta = null
    ),
    QuizQuestion(
        id = "h-m-01",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.HARD,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("كم انتهت مواجهة ليفربول وميلان بعد الأشواط الإضافية في إسطنبول 2005؟", "Quel était le score après prolongation de la finale AC Milan – Liverpool 2005 ?", "What was the score after extra time in the 2005 Champions League Final between AC Milan and Liverpool?"),
        options = LocalizedOptions(
            ar = listOf("2 - 2", "3 - 3", "4 - 3", "3 - 2"),
            fr = listOf("2 - 2", "3 - 3", "4 - 3", "3 - 2"),
            en = listOf("2 - 2", "3 - 3", "4 - 3", "3 - 2")
        ),
        correctIndex = 1,
        explanation = LocalizedText("تقدم ميلان 3-0 في الشوط الأول قبل عودة ليفربول لـ3-3 في 6 دقائق والفوز بركلات الترجيح 3-2.", "Mené 3-0 à la pause, Liverpool a égalisé à 3-3 en 6 minutes avant de s’imposer aux tirs au but.", "After trailing 3–0 at halftime, Liverpool drew level 3–3 and prevailed 3–2 in the shootout."),
        matchMeta = MatchMeta(
            competition = LocalizedText("دوري أبطال أوروبا", "Ligue des Champions", "Champions League"),
            date = "2005-05-25",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("ميلان", "AC Milan", "AC Milan"),
            awayTeam = LocalizedText("ليفربول", "Liverpool", "Liverpool"),
            scoreReveal = "3 - 3 (2-3 P)"
        )
    ),
    QuizQuestion(
        id = "h-m-02",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.HARD,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("بأي نتيجة فاز بايرن ميونخ على برشلونة في ربع نهائي دوري الأبطال 2020 في لشبونة؟", "Quel score historique a conclu Bayern Munich – FC Barcelone en quart de finale 2020 à Lisbonne ?", "What was the shocking final score of Bayern Munich vs Barcelona in the 2020 UCL quarter-final?"),
        options = LocalizedOptions(
            ar = listOf("6 - 2", "7 - 2", "8 - 2", "7 - 1"),
            fr = listOf("6 - 2", "7 - 2", "8 - 2", "7 - 1"),
            en = listOf("6 - 2", "7 - 2", "8 - 2", "7 - 1")
        ),
        correctIndex = 2,
        explanation = LocalizedText("حقق بايرن ميونخ انتصاراً كاسحاً 8-2 في لشبونة قبل أن يحصد الثلاثية التاريخية.", "Le Bayern a écrasé le Barça 8-2 à Lisbonne en route vers le titre européen.", "Bayern Munich stunned Barcelona 8–2 in Lisbon on their way to lifting the Champions League trophy."),
        matchMeta = MatchMeta(
            competition = LocalizedText("دوري أبطال أوروبا", "Ligue des Champions", "Champions League"),
            date = "2020-08-14",
            stage = LocalizedText("ربع النهائي", "Quart de finale", "Quarter-final"),
            homeTeam = LocalizedText("برشلونة", "Barcelone", "Barcelona"),
            awayTeam = LocalizedText("بايرن ميونخ", "Bayern Munich", "Bayern Munich"),
            scoreReveal = "2 - 8"
        )
    ),
    QuizQuestion(
        id = "h-m-03",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.HARD,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("في أي دقيقة سجل أندريس إنييستا هدف الفوز لإسبانيا (1-0) في نهائي مونديال 2010؟", "À quelle minute Andrés Iniesta a-t-il inscrit le but vainqueur de la finale 2010 ?", "In which minute did Andrés Iniesta score Spain’s 1–0 winner in the 2010 World Cup Final?"),
        options = LocalizedOptions(
            ar = listOf("الدقيقة 104", "الدقيقة 116", "الدقيقة 119", "الدقيقة 98"),
            fr = listOf("104e minute", "116e minute", "119e minute", "98e minute"),
            en = listOf("104th minute", "116th minute", "119th minute", "98th minute")
        ),
        correctIndex = 1,
        explanation = LocalizedText("سجل إنييستا في الدقيقة 116 من الشوط الإضافي الثاني أمام هولندا في جوهانسبرغ.", "Iniesta a libéré l’Espagne à la 116e minute face aux Pays-Bas à Johannesburg.", "Iniesta volleyed home in the 116th minute against the Netherlands in Johannesburg."),
        matchMeta = MatchMeta(
            competition = LocalizedText("كأس العالم FIFA", "Coupe du Monde FIFA", "FIFA World Cup"),
            date = "2010-07-11",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("هولندا", "Pays-Bas", "Netherlands"),
            awayTeam = LocalizedText("إسبانيا", "Espagne", "Spain"),
            scoreReveal = "0 - 1 (AET)"
        )
    ),
    QuizQuestion(
        id = "h-m-04",
        mode = QuizMode.MATCH,
        difficulty = Difficulty.HARD,
        category = LocalizedText("مباراة تاريخية", "Match historique", "Historic Match"),
        question = LocalizedText("ما هي نتيجة ركلات الترجيح التي حسمت بها إيطاليا نهائي مونديال 2006 أمام فرنسا؟", "Sur quel score aux tirs au but l’Italie a-t-elle battu la France en finale 2006 ?", "What was the penalty shootout score when Italy defeated France in the 2006 World Cup Final?"),
        options = LocalizedOptions(
            ar = listOf("4 - 2", "5 - 3", "5 - 4", "4 - 3"),
            fr = listOf("4 - 2", "5 - 3", "5 - 4", "4 - 3"),
            en = listOf("4 - 2", "5 - 3", "5 - 4", "4 - 3")
        ),
        correctIndex = 1,
        explanation = LocalizedText("بعد التعادل 1-1 في برلين، سجلت إيطاليا ركلاتها الخمس كاملة لتفوز 5-3 بركلات الترجيح.", "Après le 1-1, l’Italie a réussi ses cinq tirs pour s’imposer 5-3 face aux Bleus.", "After a 1–1 draw in Berlin, Italy converted all five penalties to win the shootout 5–3."),
        matchMeta = MatchMeta(
            competition = LocalizedText("كأس العالم FIFA", "Coupe du Monde FIFA", "FIFA World Cup"),
            date = "2006-07-09",
            stage = LocalizedText("النهائي", "Finale", "Final"),
            homeTeam = LocalizedText("إيطاليا", "Italie", "Italy"),
            awayTeam = LocalizedText("فرنسا", "France", "France"),
            scoreReveal = "1 - 1 (5-3 P)"
        )
    )
    )

    fun buildRound(mode: QuizMode, difficulty: Difficulty): List<QuizQuestion> {
        if (mode == QuizMode.DAILY) {
            val dayKey = LocalDate.now().toString()
            var hash = 0
            for (ch in dayKey) {
                hash = hash * 31 + ch.code
            }
            val positive = hash and 0x7fffffff
            val pool = allQuestions.toMutableList()
            val chosen = mutableListOf<QuizQuestion>()
            repeat(5) { idx ->
                val pick = (positive + idx * 7) % pool.size
                chosen.add(pool.removeAt(pick))
            }
            return chosen
        }

        val matching = allQuestions
            .filter { it.mode == mode && it.difficulty == difficulty }
            .shuffled()

        return if (mode == QuizMode.MATCH) {
            val extras = allQuestions
                .filter { it.mode == QuizMode.MATCH && it.difficulty != difficulty }
                .shuffled()
            (matching + extras).take(6)
        } else {
            matching.take(8)
        }
    }
}
