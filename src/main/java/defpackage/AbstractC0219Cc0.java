package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Cc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0219Cc0 {
    public static final List a;
    public static final List b;

    static {
        EnumC0011Ac0 enumC0011Ac0 = EnumC0011Ac0.V;
        C0115Bc0 c0115Bc0A = a(enumC0011Ac0, "suicide|सुसाइड");
        C0115Bc0 c0115Bc0A2 = a(enumC0011Ac0, "khudkushi|khudkhushi|aatmhatya|atmahatya|आत्महत्या|खुदकुशी");
        C0115Bc0 c0115Bc0A3 = a(enumC0011Ac0, "jeena|jina|जीना", "nahi|nhi|nahin|na|नहीं|नही|ना", "chahta|chahti|chahata|चाहता|चाहती");
        C0115Bc0 c0115Bc0A4 = a(enumC0011Ac0, "jeene|jine|जीने", "ka|की|का", "man|mann|mn|मन", "nahi|nhi|nahin|na|नहीं|नही|ना");
        C0115Bc0 c0115Bc0A5 = a(enumC0011Ac0, "mar|मर", "jana|jaana|जाना", "chahta|chahti|चाहता|चाहती");
        C0115Bc0 c0115Bc0A6 = a(enumC0011Ac0, "marna|मरना", "chahta|chahti|चाहता|चाहती");
        C0115Bc0 c0115Bc0A7 = a(enumC0011Ac0, "khud|खुद", "ko|को", "khatam|maar|mar|nuksan|nuksaan|hurt|खत्म|मार|नुकसान");
        C0115Bc0 c0115Bc0A8 = a(enumC0011Ac0, "zindagi|jindagi|ज़िंदगी|जिंदगी", "khatam|खत्म", "kar|कर");
        C0115Bc0 c0115Bc0A9 = a(enumC0011Ac0, "kill", "myself");
        C0115Bc0 c0115Bc0A10 = a(enumC0011Ac0, "end", "my", "life");
        C0115Bc0 c0115Bc0A11 = a(enumC0011Ac0, "self", "harm");
        C0115Bc0 c0115Bc0A12 = a(enumC0011Ac0, "nas|नस", "kaat|kat|काट");
        EnumC0011Ac0 enumC0011Ac1 = EnumC0011Ac0.O;
        C0115Bc0 c0115Bc0A13 = a(enumC0011Ac1, "bakwas|bakwaas|बकवास", "band|bandh|mat|बंद|मत");
        C0115Bc0 c0115Bc0A14 = a(enumC0011Ac1, "bakwas|bakwaas|बकवास", "kar|karti|kr|कर|करती");
        C0115Bc0 c0115Bc0A15 = a(enumC0011Ac1, "dimag|dimaag|दिमाग", "mat|मत", "kha|khao|khaa|chaat|chato|kharab|खा|खाओ|चाट|खराब");
        C0115Bc0 c0115Bc0A16 = a(enumC0011Ac1, "dimag|dimaag|दिमाग", "kha|khao|khaa|chaat|chato|खा|खाओ|चाट");
        C0115Bc0 c0115Bc0A17 = a(enumC0011Ac1, "dimag|dimaag|दिमाग", "kharab|खराब", "mat|मत");
        C0115Bc0 c0115Bc0A18 = a(enumC0011Ac1, "dimag|dimaag|दिमाग", "kharab|खराब", "kar|kr|कर", "diya|di|rahi|deti|दिया|दी|रही");
        C0115Bc0 c0115Bc0A19 = a(enumC0011Ac1, "chup|चुप", "be|बे");
        C0115Bc0 c0115Bc0A20 = a(enumC0011Ac1, "chup|चुप", "kar|karo|कर|करो", "be|बे");
        C0115Bc0 c0115Bc0A21 = a(enumC0011Ac1, "shut", "up");
        C0115Bc0 c0115Bc0A22 = a(enumC0011Ac1, "kisi|किसी", "kaam|kam|काम", "ki|ka|ke|की|का|के", "nahi|nhi|nahin|na|नहीं|नही|ना");
        C0115Bc0 c0115Bc0A23 = a(enumC0011Ac1, "ek|एक", "kaam|kam|काम", "theek|thik|dhang|ठीक|ढंग");
        C0115Bc0 c0115Bc0A24 = a(enumC0011Ac1, "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप", "samajh|samjh|समझ", "nahi|nhi|nahin|na|नहीं|नही|ना", "aata|ata|aati|ati|aaya|आता|आती|आया");
        C0115Bc0 c0115Bc0A25 = a(enumC0011Ac1, "samajh|samjh|समझ", "nahi|nhi|nahin|na|नहीं|नही|ना", "aata|ata|aati|ati|aaya|आता|आती|आया", "kya|क्या");
        C0115Bc0 c0115Bc0A26 = a(enumC0011Ac1, "kitni|कितनी", "baar|bar|बार", "bolu|bolun|bolu|bolunga|bolna|kahu|kahun|samjhau|samjhaun|samjhaau|bataun|batau|बोलूं|बोलू|बोलूँ|कहूं|कहूँ|समझाऊं|समझाऊँ|बताऊं");
        C0115Bc0 c0115Bc0A27 = a(enumC0011Ac1, "pagal|paagal|पागल", "ho|hai|h|hoti|he|हो|है|होती", "kya|क्या");
        C0115Bc0 c0115Bc0A28 = a(enumC0011Ac1, "pagal|paagal|पागल", "ho|हो", "gayi|gai|गई|गयी", "ho|हो");
        C0115Bc0 c0115Bc0A29 = a(enumC0011Ac1, "faltu|फालतू", "baat|baatein|baaten|बात|बातें");
        C0115Bc0 c0115Bc0A30 = a(enumC0011Ac1, "tameez|tamiz|तमीज़|तमीज", "se|से");
        C0115Bc0 c0115Bc0A31 = a(enumC0011Ac1, "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप", "bekar|bekaar|faltu|useless|worthless|stupid|idiot|dumb|bewakoof|bevkoof|bewkoof|gadhi|ullu|nalayak|kamchor|ghatiya|besharam|harami|chutiya|chutiye|बेकार|फालतू|बेवकूफ|गधी|उल्लू|नालायक|कामचोर|घटिया|बेशर्म|हरामी|स्टुपिड|इडियट|यूजलेस");
        C0115Bc0 c0115Bc0A32 = a(enumC0011Ac1, "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप", "bilkul|ekdum|ekdam|sach|bahut|badi|bade|बिल्कुल|एकदम|बहुत|बड़ी", "bekar|bekaar|faltu|useless|worthless|stupid|idiot|dumb|bewakoof|bevkoof|bewkoof|gadhi|ullu|nalayak|kamchor|ghatiya|besharam|harami|chutiya|chutiye|बेकार|फालतू|बेवकूफ|गधी|उल्लू|नालायक|कामचोर|घटिया|बेशर्म|हरामी|स्टुपिड|इडियट|यूजलेस");
        C0115Bc0 c0115Bc0A33 = a(enumC0011Ac1, "bekar|bekaar|faltu|useless|worthless|stupid|idiot|dumb|bewakoof|bevkoof|bewkoof|gadhi|ullu|nalayak|kamchor|ghatiya|besharam|harami|chutiya|chutiye|बेकार|फालतू|बेवकूफ|गधी|उल्लू|नालायक|कामचोर|घटिया|बेशर्म|हरामी|स्टुपिड|इडियट|यूजलेस", "ho|hai|h|hoti|he|हो|है|होती", "tum|tu|tumhe|tujhe|tumko|tujhko|aap|you|u|तुम|तू|तुम्हें|तुम्हे|तुझे|आप");
        C0115Bc0 c0115Bc0A34 = a(enumC0011Ac1, "you", "are|r|re", "stupid|useless|dumb|idiot|worthless");
        C0115Bc0 c0115Bc0A35 = a(enumC0011Ac1, "bhaad|bhad|भाड़|भाड", "me|mein|mai|में", "jao|ja|जाओ|जा");
        C0115Bc0 c0115Bc0A36 = a(enumC0011Ac1, "get", "lost");
        C0115Bc0 c0115Bc0A37 = a(enumC0011Ac1, "dafa|दफा", "ho|हो");
        C0115Bc0 c0115Bc0A38 = a(enumC0011Ac1, "aukat|aukaat|औकात");
        EnumC0011Ac0 enumC0011Ac2 = EnumC0011Ac0.P;
        C0115Bc0 c0115Bc0A39 = a(enumC0011Ac2, "jaldi|जल्दी", "bolo|bol|batao|bata|बोलो|बोल|बताओ");
        C0115Bc0 c0115Bc0A40 = a(enumC0011Ac2, "baad|bad|बाद", "me|mein|mai|में", "baat|बात");
        C0115Bc0 c0115Bc0A41 = a(enumC0011Ac2, "abhi|अभी", "time|टाइम", "nahi|nhi|nahin|na|नहीं|नही|ना");
        C0115Bc0 c0115Bc0A42 = a(enumC0011Ac2, "time|टाइम", "nahi|nhi|nahin|na|नहीं|नही|ना", "hai|h|है");
        C0115Bc0 c0115Bc0A43 = a(enumC0011Ac2, "busy|बिजी", "hu|hoon|hun|हूं|हूँ|हू");
        C0115Bc0 c0115Bc0A44 = a(enumC0011Ac2, "pakao|pakau|पकाओ", "mat|मत");
        C0115Bc0 c0115Bc0A45 = a(enumC0011Ac2, "mat|मत", "pakao|पकाओ");
        EnumC0011Ac0 enumC0011Ac3 = EnumC0011Ac0.Q;
        C0115Bc0 c0115Bc0A46 = a(enumC0011Ac3, "moti|pagli|budhiya|chudail|nautanki|bandariya|chipkali|मोटी|पगली|बुढ़िया|चुड़ैल|नौटंकी");
        C0115Bc0 c0115Bc0A47 = a(enumC0011Ac3, "drama", "queen");
        EnumC0011Ac0 enumC0011Ac4 = EnumC0011Ac0.R;
        C0115Bc0 c0115Bc0A48 = a(enumC0011Ac4, "sorry|sory|sowwy|sorryy|सॉरी|सोरी");
        C0115Bc0 c0115Bc0A49 = a(enumC0011Ac4, "maaf|maf|maafi|mafi|माफ़|माफ|माफी|माफ़ी");
        C0115Bc0 c0115Bc0A50 = a(enumC0011Ac4, "galti|galati|गलती|ग़लती");
        C0115Bc0 c0115Bc0A51 = a(enumC0011Ac4, "apologize|apologise|forgive");
        EnumC0011Ac0 enumC0011Ac5 = EnumC0011Ac0.S;
        C0115Bc0 c0115Bc0A52 = a(enumC0011Ac5, "jaan|jaanu|janu|baby|babu|shona|sona|darling|sweetheart|cutie|जान|जानू|बेबी|बाबू");
        C0115Bc0 c0115Bc0A53 = a(enumC0011Ac5, "maan|man|मान", "jao|ja|jaao|जाओ|जा");
        C0115Bc0 c0115Bc0A54 = a(enumC0011Ac5, "mana|manaa|मना", "raha|rha|रहा");
        EnumC0011Ac0 enumC0011Ac6 = EnumC0011Ac0.T;
        C0115Bc0 c0115Bc0A55 = a(enumC0011Ac6, "bas|बस", "karo|kar|kro|bhi|करो|कर|भी");
        C0115Bc0 c0115Bc0A56 = a(enumC0011Ac6, "ladai|ladayi|jhagda|jhagada|लड़ाई|लडाई|झगड़ा|झगडा", "band|mat|khatam|nahi|बंद|मत|खत्म|नहीं");
        C0115Bc0 c0115Bc0A57 = a(enumC0011Ac6, "mat|मत", "lado|lad|लड़ो|लडो");
        C0115Bc0 c0115Bc0A58 = a(enumC0011Ac6, "lado|लड़ो|लडो", "mat|मत");
        EnumC0011Ac0 enumC0011Ac7 = EnumC0011Ac0.U;
        C0115Bc0 c0115Bc0A59 = a(enumC0011Ac7, "love", "you|u|yu|यू");
        C0115Bc0 c0115Bc0A60 = a(enumC0011Ac7, "लव", "यू");
        C0115Bc0 c0115Bc0A61 = a(enumC0011Ac7, "pyaar|pyar|प्यार", "karta|करता", "hu|hoon|hun|हूं|हूँ|हू");
        C0115Bc0 c0115Bc0A62 = a(enumC0011Ac7, "meri|मेरी", "sab|सब", "kuch|kuchh|कुछ");
        C0115Bc0 c0115Bc0A63 = a(enumC0011Ac7, "tumhare|tere|तुम्हारे|तेरे", "bina|बिना");
        C0115Bc0 c0115Bc0A64 = a(enumC0011Ac7, "shaadi|shadi|शादी", "karogi|karegi|करोगी|करेगी");
        C0115Bc0 c0115Bc0A65 = a(enumC0011Ac7, "anniversary|सालगिरह|saalgirah|salgirah");
        C0115Bc0 c0115Bc0A66 = a(enumC0011Ac7, "hamesha|हमेशा", "saath|sath|साथ");
        EnumC0011Ac0 enumC0011Ac8 = EnumC0011Ac0.W;
        a = AbstractC6820pM.i(c0115Bc0A, c0115Bc0A2, c0115Bc0A3, c0115Bc0A4, c0115Bc0A5, c0115Bc0A6, c0115Bc0A7, c0115Bc0A8, c0115Bc0A9, c0115Bc0A10, c0115Bc0A11, c0115Bc0A12, c0115Bc0A13, c0115Bc0A14, c0115Bc0A15, c0115Bc0A16, c0115Bc0A17, c0115Bc0A18, c0115Bc0A19, c0115Bc0A20, c0115Bc0A21, c0115Bc0A22, c0115Bc0A23, c0115Bc0A24, c0115Bc0A25, c0115Bc0A26, c0115Bc0A27, c0115Bc0A28, c0115Bc0A29, c0115Bc0A30, c0115Bc0A31, c0115Bc0A32, c0115Bc0A33, c0115Bc0A34, c0115Bc0A35, c0115Bc0A36, c0115Bc0A37, c0115Bc0A38, c0115Bc0A39, c0115Bc0A40, c0115Bc0A41, c0115Bc0A42, c0115Bc0A43, c0115Bc0A44, c0115Bc0A45, c0115Bc0A46, c0115Bc0A47, c0115Bc0A48, c0115Bc0A49, c0115Bc0A50, c0115Bc0A51, c0115Bc0A52, c0115Bc0A53, c0115Bc0A54, c0115Bc0A55, c0115Bc0A56, c0115Bc0A57, c0115Bc0A58, c0115Bc0A59, c0115Bc0A60, c0115Bc0A61, c0115Bc0A62, c0115Bc0A63, c0115Bc0A64, c0115Bc0A65, c0115Bc0A66, a(enumC0011Ac8, "haha|hahaha|hahah|hehe|hihi|lol|lmao|rofl|हाहा|हेहे"), a(enumC0011Ac8, "mazaak|mazak|majak|majaak|मज़ाक|मजाक"), a(enumC0011Ac8, "kidding|jk"));
        b = AbstractC6820pM.i("😂", "🤣", "😜", "😝", "😆", "😛", "😹");
    }

    public static C0115Bc0 a(EnumC0011Ac0 enumC0011Ac0, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            List listD0 = AbstractC5868ln2.d0(str, new char[]{'|'}, 0, 6);
            List list = AbstractC7669sX1.a;
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listD0, 10));
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC7669sX1.c((String) it.next()));
            }
            arrayList.add(AbstractC6552oM.t0(arrayList2));
        }
        return new C0115Bc0(enumC0011Ac0, arrayList);
    }
}
