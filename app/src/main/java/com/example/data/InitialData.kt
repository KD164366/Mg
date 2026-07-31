package com.example.data

import com.example.data.model.AppSettings
import com.example.data.model.McqQuestion
import com.example.data.model.PdfLesson
import com.example.data.model.UserProgress

object InitialData {

    val defaultSettings = AppSettings(
        id = 1,
        announcementText = "සියලුම පන්ති රාත්‍රී 8.30 සිට 10.30 දක්වා පැවැත්වෙන බව එය සතිය සෑම දවසකමත් සෙනසුරාදා ඉරිදා හැර සියලුම දවස්වල පැවැත්වෙන බව කරුණාවෙන් සලකන්න",
        whatsappNumber = "0725197825"
    )

    val defaultPdfLessons = listOf(
        // Grade 12
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "පලමු පාඩම", pdfUrl = "https://drive.google.com/file/d/1xkVh2-49KHpg-fdZvVvYYH1mua7JYFh1/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "දෙවන පාඩම", pdfUrl = "https://drive.google.com/file/d/1zxu5NPniOJOxGc2w5xR1twFGGBBlV5Ql/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "තෙවන පාඩම", pdfUrl = "https://drive.google.com/file/d/1IG8jkm-c2Lvmxb5OhQIoV1Q7OZTP-12C/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "සිව්වන පාඩම", pdfUrl = "https://drive.google.com/file/d/1ZN1GVIB1S05iQ2pl5owQ1ZEvmFf_r8xZ/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "පස්වන පාඩම", pdfUrl = "https://drive.google.com/file/d/1xvChelAc-RmCkmVtfTjoC3IvEDEc4abH/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "හයවන පාඩම", pdfUrl = "https://drive.google.com/file/d/1xvChelAc-RmCkmVtfTjoC3IvEDEc4abH/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "හත්වන පාඩම", pdfUrl = "https://drive.google.com/file/d/1yaGGiIR_eQWuaNswgSiqDu9nKTV0k4L-/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "අටවන පාඩම", pdfUrl = "https://drive.google.com/file/d/1EgJ1qj-Gzq23ivkPtPGqa-H1z-dyYEIy/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 12 BC", lessonNumber = "නවවන පාඩම", pdfUrl = "https://drive.google.com/file/d/1ZXNQmu65qd6o3xSNMGvcTifo7InUW6NP/view?usp=sharing"),

        // Grade 13
        PdfLesson(gradeCategory = "Grade 13 BC", lessonNumber = "දසවන පාඩම", pdfUrl = "https://drive.google.com/file/d/1t6pVUPRVPThyhtmYiNXVUa6Q-KrdEwXW/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 13 BC", lessonNumber = "එකොලොස්වන පාඩම", pdfUrl = "https://drive.google.com/file/d/1Bp4BdqXh9G0Ubc0MnlTlravA_JIP5QzF/view?usp=sharing"),
        PdfLesson(gradeCategory = "Grade 13 BC", lessonNumber = "දොලොස්වන පාඩම", pdfUrl = "https://drive.google.com/file/d/1TnuArIdGbOYQeIfmNILX1ejyjAqORqau/view?usp=sharing")
    )

    val defaultProgress = listOf(
        UserProgress(setNumber = 1, bestScore = 0, isUnlocked = true, isCompleted = false),
        UserProgress(setNumber = 2, bestScore = 0, isUnlocked = false, isCompleted = false),
        UserProgress(setNumber = 3, bestScore = 0, isUnlocked = false, isCompleted = false),
        UserProgress(setNumber = 4, bestScore = 0, isUnlocked = false, isCompleted = false),
        UserProgress(setNumber = 5, bestScore = 0, isUnlocked = false, isCompleted = false)
    )

    val defaultMcqs = listOf(
        // SET 1 (01 කොටස)
        McqQuestion(
            setNumber = 1,
            questionText = "බුදුදහමේ මූලික අරමුණ කුමක්ද?",
            option1 = "ධනය රැස් කිරීම",
            option2 = "නිවන සාක්ෂාත් කිරීම",
            option3 = "රාජ්‍ය පාලනය",
            option4 = "වෙළඳාම",
            option5 = "විනෝදාස්වාදය",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ පදනම ලෙස සැලකෙන්නේ කුමක්ද?",
            option1 = "ත්‍රිපිටකය",
            option2 = "වේද",
            option3 = "බයිබලය",
            option4 = "කුරානය",
            option5 = "මහාවංශය",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "ත්‍රිවිධ රත්නයට අයත් නොවන්නේ කුමක්ද?",
            option1 = "බුද්ධ",
            option2 = "ධර්ම",
            option3 = "සංඝ",
            option4 = "දෙවියෝ",
            option5 = "කිසිවක් නොවේ",
            correctIndex = 3
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "බෞද්ධයන්ගේ ප්‍රධාන ආගමික ස්ථානය කුමක්ද?",
            option1 = "පල්ලිය",
            option2 = "කෝවිල",
            option3 = "විහාරය",
            option4 = "පන්සල",
            option5 = "iii හා iv",
            correctIndex = 4
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ ප්‍රධාන ගුණාංගයක් වන්නේ",
            option1 = "කරුණාව",
            option2 = "වෛරය",
            option3 = "ලෝභය",
            option4 = "ඊර්ෂ්‍යාව",
            option5 = "කෝපය",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "සිල් රැකීමේ ප්‍රධාන අරමුණ වන්නේ",
            option1 = "ධනය වැඩි කිරීම",
            option2 = "සදාචාරය වර්ධනය කිරීම",
            option3 = "බලය ලබා ගැනීම",
            option4 = "ප්‍රසිද්ධිය ලබා ගැනීම",
            option5 = "විනෝදය",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "ශ්‍රී මහා බෝධිය ශ්‍රී ලංකාවට වැඩම කළේ",
            option1 = "සංඝමිත්තා තෙරණිය විසිනි",
            option2 = "මහින්ද හිමියන් විසිනි",
            option3 = "දුටුගැමුණු රජු විසිනි",
            option4 = "පණ්ඩුකාභය රජු විසිනි",
            option5 = "වළගම්බා රජු විසිනි",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ දාන පින්කමෙන් වර්ධනය වන්නේ",
            option1 = "ත්‍යාගශීලීත්වය",
            option2 = "වෛරය",
            option3 = "ලෝභය",
            option4 = "කෝපය",
            option5 = "ඊර්ෂ්‍යාව",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "බෞද්ධ සංස්කෘතියේ ප්‍රධාන උත්සවය වන්නේ",
            option1 = "වෙසක්",
            option2 = "නත්තල්",
            option3 = "රාමසාන්",
            option4 = "දීපාවලී",
            option5 = "පාස්කු",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 1,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ මූලික සදාචාරය ලෙස සැලකෙන්නේ",
            option1 = "පංචශීලය",
            option2 = "අෂ්ටාංගික මාර්ගය",
            option3 = "සප්ත බෝජ්ඣංග",
            option4 = "පාරමිතා",
            option5 = "සතර සතිපට්ඨාන",
            correctIndex = 0
        ),

        // SET 2 (02 කොටස)
        McqQuestion(
            setNumber = 2,
            questionText = "බුදුන් වහන්සේ උපත ලැබූ ස්ථානය වන්නේ",
            option1 = "ලුම්බිණිය",
            option2 = "බුද්ධගයාව",
            option3 = "සාරානාත්",
            option4 = "කුසිනාරාව",
            option5 = "අනුරාධපුරය",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "බුදුන් වහන්සේ බුද්ධත්වයට පත් වූයේ",
            option1 = "බෝධි වෘක්ෂය යටදී",
            option2 = "ජේතවනාරාමයේදී",
            option3 = "මිහින්තලයේදී",
            option4 = "ඉසිපතනයේදී",
            option5 = "ලුම්බිණියේදී",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "ප්‍රථම ධර්ම දේශනාව පැවැත්වූයේ",
            option1 = "ඉසිපතන මිගදායෙහි",
            option2 = "ලුම්බිණියේ",
            option3 = "ජේතවනාරාමයේ",
            option4 = "අනුරාධපුරයේ",
            option5 = "පොළොන්නරුවේ",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "පිරිනිවන් පෑවේ",
            option1 = "කුසිනාරාවේදී",
            option2 = "සාරානාත්වලදී",
            option3 = "බුද්ධගයාවේදී",
            option4 = "ලුම්බිණියේදී",
            option5 = "ශ්‍රාවස්තියේදී",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ අහිංසාව යන්නෙන් අදහස් වන්නේ",
            option1 = "හිංසා නොකිරීම",
            option2 = "යුද්ධ කිරීම",
            option3 = "සොරකම් කිරීම",
            option4 = "බොරු කීම",
            option5 = "මත්පැන් පානය",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "පංචශීලයේ පළමු ශික්ෂාපදය වන්නේ",
            option1 = "ප්‍රාණඝාතයෙන් වැළකීම",
            option2 = "සොරකමින් වැළකීම",
            option3 = "බොරු කීමෙන් වැළකීම",
            option4 = "මත්ද්‍රව්යයෙන් වැළකීම",
            option5 = "කාමයෙහි වරදවා හැසිරීමෙන් වැළකීම",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "බෞද්ධ විහාරස්ථානයක ප්‍රධාන වන්දනා ස්ථානය වන්නේ",
            option1 = "චෛත්‍යය",
            option2 = "ගබඩාව",
            option3 = "මුළුතැන්ගෙය",
            option4 = "උද්‍යානය",
            option5 = "පොකුණ",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ භාවනාවෙන් වර්ධනය වන්නේ",
            option1 = "සිතේ සංයමය",
            option2 = "ලෝභය",
            option3 = "වෛරය",
            option4 = "කෝපය",
            option5 = "අලසකම",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "ශ්‍රී ලංකාවට බුදුදහම හඳුන්වා දුන්නේ",
            option1 = "මහින්ද මහරහතන් වහන්සේ",
            option2 = "සංඝමිත්තා තෙරණිය",
            option3 = "අශෝක රජු",
            option4 = "දේවානම්පියතිස්ස රජු",
            option5 = "වළගම්බා රජු",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 2,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ ප්‍රධාන අගය වන්නේ",
            option1 = "මෛත්‍රිය",
            option2 = "වෛරය",
            option3 = "ඊර්ෂ්‍යාව",
            option4 = "අහංකාරය",
            option5 = "ලෝභය",
            correctIndex = 0
        ),

        // SET 3 (03 කොටස)
        McqQuestion(
            setNumber = 3,
            questionText = "බුදුන් වහන්සේගේ පළමු ශ්‍රාවකයන් පස්දෙනා හැඳින්වෙන්නේ කුමන නාමයෙන්ද?",
            option1 = "දසමහ යෝධයෝ",
            option2 = "පංචවග්ගිය භික්ෂූන්",
            option3 = "අටමහා ශ්‍රාවකයෝ",
            option4 = "සතරවරම් දෙවිවරුන්",
            option5 = "දසබලධාරීන්",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "ශ්‍රී ලංකාවේ ප්‍රථම බෞද්ධ විහාරය ලෙස සැලකෙන්නේ",
            option1 = "ජේතවනාරාමය",
            option2 = "අභයගිරිය",
            option3 = "මහාවිහාරය",
            option4 = "මිරිසවැටිය",
            option5 = "රුවන්වැලිසෑය",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බුදුදහම ශ්‍රී ලංකාවට හඳුන්වා දුන් කාලයේ රජ වූයේ",
            option1 = "දුටුගැමුණු රජු",
            option2 = "දේවානම්පියතිස්ස රජු",
            option3 = "පණ්ඩුකාභය රජු",
            option4 = "විජය රජු",
            option5 = "වළගම්බා රජු",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ දානයේ ප්‍රධාන අරමුණ වන්නේ",
            option1 = "ප්‍රසිද්ධිය ලබා ගැනීම",
            option2 = "ධනය රැස් කිරීම",
            option3 = "බලය ලබා ගැනීම",
            option4 = "පුණ්‍ය රැස් කිරීම හා පරිත්‍යාගශීලී බව වර්ධනය කිරීම",
            option5 = "විනෝදාස්වාදය",
            correctIndex = 3
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයට අනුව දෙමාපියන් සැලකෙන්නේ",
            option1 = "සංඝයා ලෙස",
            option2 = "රජවරුන් ලෙස",
            option3 = "බ්‍රහ්මයන් ලෙස",
            option4 = "දෙවිවරුන් ලෙස",
            option5 = "ගුරුවරුන් ලෙස",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බුද්ධ ප්‍රතිමාව ඉදිරිපිට මල් පූජා කිරීමෙන් සිහිපත් කරන්නේ",
            option1 = "ජයග්‍රහණය",
            option2 = "ආයුෂ වැඩිවීම",
            option3 = "අනිත්‍යතාවය",
            option4 = "ධනය",
            option5 = "බලය",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බුදුන් වහන්සේ දේශනා කළ උතුම්ම පූජාව වන්නේ",
            option1 = "මල් පූජාව",
            option2 = "පහන් පූජාව",
            option3 = "ගිලන්පස පූජාව",
            option4 = "සුවඳ දුම් පූජාව",
            option5 = "ධර්මානුධර්ම ප්‍රතිපත්තිය",
            correctIndex = 4
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ ගුරුවරයාගේ ප්‍රධාන කාර්යය වන්නේ",
            option1 = "ශිෂ්‍යයාට යහපත් දැනුම ලබාදීම",
            option2 = "දඬුවම් කිරීම",
            option3 = "වෙළඳාම් කිරීම",
            option4 = "මුදල් එකතු කිරීම",
            option5 = "දේශපාලනය කිරීම",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයට අනුව ශ්‍රේෂ්ඨතම ජයග්‍රහණය වන්නේ",
            option1 = "සතුරන් ජය ගැනීම",
            option2 = "රටක් ජය ගැනීම",
            option3 = "තම සිත ජය ගැනීම",
            option4 = "ධනය උපයා ගැනීම",
            option5 = "බලය ලබා ගැනීම",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 3,
            questionText = "බෞද්ධ ශිෂ්ටාචාරයේ මූලික සමාජ වටිනාකමක් වන්නේ",
            option1 = "ආත්මාර්ථකාමීත්වය",
            option2 = "වෛරය",
            option3 = "තරඟකාරීත්වය",
            option4 = "මෛත්‍රී සහ සහයෝගීතාව",
            option5 = "අසත්‍යය",
            correctIndex = 3
        ),

        // SET 4 (04 කොටස)
        McqQuestion(
            setNumber = 4,
            questionText = "බුදුන් වහන්සේගේ මෑණියන්ගේ නම කුමක්ද?",
            option1 = "යශෝධරා දේවිය",
            option2 = "මහාමායා දේවිය",
            option3 = "ප්‍රජාපතී ගෝතමී",
            option4 = "සුජාතා",
            option5 = "විශාඛා",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "බුදුන් වහන්සේගේ පියාණන් වූයේ",
            option1 = "බිම්බිසාර රජු",
            option2 = "අශෝක රජු",
            option3 = "ශුද්ධෝදන රජු",
            option4 = "අජාසත් රජු",
            option5 = "දේවානම්පියතිස්ස රජු",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "පංචශීලයේ පස්වන ශික්ෂාපදය වන්නේ",
            option1 = "ප්‍රාණඝාතයෙන් වැළකීම",
            option2 = "බොරු කීමෙන් වැළකීම",
            option3 = "සොරකමින් වැළකීම",
            option4 = "මත්පැන් හා මත්ද්‍රව්‍ය භාවිතයෙන් වැළකීම",
            option5 = "කාමයෙහි වරදවා හැසිරීමෙන් වැළකීම",
            correctIndex = 3
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "ශ්‍රී ලංකාවේ විශාලතම දාගැබ ලෙස සැලකෙන්නේ",
            option1 = "ජේතවනාරාම දාගැබ",
            option2 = "රුවන්වැලිසෑය",
            option3 = "අභයගිරි දාගැබ",
            option4 = "මිරිසවැටිය",
            option5 = "ලංකාරාමය",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "සත්‍ය වචනය කථා කිරීම අයත් වන්නේ",
            option1 = "දානයට",
            option2 = "භාවනාවට",
            option3 = "ශීලයට",
            option4 = "ප්‍රඥාවට",
            option5 = "පූජාවට",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "කරුණාව දැක්විය යුත්තේ",
            option1 = "මිතුරන්ට පමණි",
            option2 = "සියලු සත්ත්වයන්ට",
            option3 = "ඥාතීන්ට පමණි",
            option4 = "භික්ෂූන්ට පමණි",
            option5 = "මිනිසුන්ට පමණි",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "බෞද්ධයන්ගේ මූලික ධර්ම ග්‍රන්ථය වන්නේ",
            option1 = "මහාවංශය",
            option2 = "වේදය",
            option3 = "ත්‍රිපිටකය",
            option4 = "රාමායණය",
            option5 = "භගවත් ගීතාව",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "මෙත්තා යන්නෙන් අදහස් වන්නේ",
            option1 = "වෛරය",
            option2 = "කෝපය",
            option3 = "සැමට හිතවත් බව",
            option4 = "ලෝභය",
            option5 = "බිය",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "බෞද්ධයන්ගේ උසස්ම පරමාර්ථය වන්නේ",
            option1 = "නිර්වාණය",
            option2 = "ධනය රැස් කිරීම",
            option3 = "කීර්තිය ලබා ගැනීම",
            option4 = "බලය ලබා ගැනීම",
            option5 = "දීර්ඝායුෂ ලැබීම",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 4,
            questionText = "යහපත් මිතුරා හැඳින්වෙන්නේ",
            option1 = "සත්පුරුෂයා",
            option2 = "කල්යාණ මිත්‍රයා",
            option3 = "සඟයා",
            option4 = "ආචාර්යවරයා",
            option5 = "ගුරුවරයා",
            correctIndex = 1
        ),

        // SET 5 (05 කොටස)
        McqQuestion(
            setNumber = 5,
            questionText = "බෞද්ධයන්ගේ ප්‍රධාන වන්දනා ක්‍රියාවක් වන්නේ",
            option1 = "බෝධි වන්දනාව",
            option2 = "ක්‍රීඩා උළෙල",
            option3 = "වෙළඳ ප්‍රදර්ශනය",
            option4 = "සංගීත ප්‍රසංගය",
            option5 = "නාට්‍ය උළෙල",
            correctIndex = 0
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "පහන් පූජාවෙන් සංකේතවත් වන්නේ",
            option1 = "ධනය",
            option2 = "ප්‍රඥාවේ ආලෝකය",
            option3 = "ජයග්‍රහණය",
            option4 = "බලය",
            option5 = "ආයුෂ",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "බෞද්ධයන්ට අනුව උතුම්ම ධනය වන්නේ",
            option1 = "රන්",
            option2 = "මුදල්",
            option3 = "ධර්මය",
            option4 = "ඉඩම්",
            option5 = "මැණික්",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "බුදුන් වහන්සේගේ පුත්‍රයාගේ නම වන්නේ",
            option1 = "නන්ද",
            option2 = "ආනන්ද",
            option3 = "උපාලි",
            option4 = "රාහුල",
            option5 = "මහාකාශ්යප",
            correctIndex = 3
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "බෞද්ධයෙකු දිනපතා කළ යුතු යහපත් ක්‍රියාවක් වන්නේ",
            option1 = "සූදුව",
            option2 = "මත්පැන් පානය",
            option3 = "බුද්ධ වන්දනාව",
            option4 = "සොරකම් කිරීම",
            option5 = "බොරු කීම",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "ශ්‍රේෂ්ඨතම ගුරුතුමා ලෙස සැලකෙන්නේ",
            option1 = "අශෝක රජු",
            option2 = "මහින්ද මහරහතන් වහන්සේ",
            option3 = "බුදුන් වහන්සේ",
            option4 = "දේවානම්පියතිස්ස රජු",
            option5 = "සංඝමිත්තා තෙරණිය",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "සැමට සමානව සැලකීම අයත් වන්නේ",
            option1 = "වෛරයට",
            option2 = "අහංකාරයට",
            option3 = "මෛත්‍රියට",
            option4 = "ලෝභයට",
            option5 = "ක්‍රෝධයට",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "සදාචාරාත්මක ජීවිතයක පදනම වන්නේ",
            option1 = "ධනය",
            option2 = "ශීලය",
            option3 = "බලය",
            option4 = "ප්‍රසිද්ධිය",
            option5 = "වෙළඳාම",
            correctIndex = 1
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "බෞද්ධ සංඝයාට අයත් ප්‍රධාන සාමාජිකයා වන්නේ",
            option1 = "ගොවියා",
            option2 = "වෛද්‍යවරයා",
            option3 = "භික්ෂුව",
            option4 = "වෙළෙන්දා",
            option5 = "ශිල්පියා",
            correctIndex = 2
        ),
        McqQuestion(
            setNumber = 5,
            questionText = "බුදුදහමේ අවසාන අරමුණ වන්නේ",
            option1 = "ධනය රැස් කිරීම",
            option2 = "සමාජ තත්ත්වය ඉහළ නැංවීම",
            option3 = "බලය ලබා ගැනීම",
            option4 = "දුකින් මිදී නිර්වාණය සාක්ෂාත් කිරීම",
            option5 = "ප්‍රසිද්ධිය ලබා ගැනීම",
            correctIndex = 3
        )
    )
}
