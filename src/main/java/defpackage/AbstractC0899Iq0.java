package defpackage;

import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Iq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0899Iq0 {
    public static final LQ1 a = new LQ1("(^| )(tumhara|tumhaara|tumhari|tumharee|tumhare|tera|teri|teree|tere|aapka|aapaka|aapki|aapakee|aapke|aapake|tumara|tumaara|your|maya ka|maya ki|maya kee) (naam|nam|name|nem|neim)( |$)");
    public static final LQ1 b = new LQ1("(^| )(apna|apana|apni|apanee|apne|apane|khud ka|khud ki|khud kee) (naam|nam|name|nem|neim)( [a-z0-9]+){0,4} (rakh|badal|badl|change|chenj|chej|cheinj|chainj)[a-z]*( |$)|(^| )(apna|apana|apni|apanee|apne|apane|khud ka|khud ki|khud kee) (naam|nam|name|nem|neim) (rakh|badal|badl|change|chenj|chej|cheinj|chainj)[a-z]*( |$)");
    public static final LQ1 c = new LQ1("(^| )(main|mai|maine|mujhe|mujhko|mereko|hum|humne)( |$)");
    public static final LQ1 d = new LQ1("(^| )(mera|meri|meree|mere|hamara|hamari|hamaree|my) (naam|nam|name|nem|neim)( |$)|(^| )(mujhe|mujhko|mereko|mere ko|hume|humko)( [a-z0-9]+){0,3} (bula|bol|kah|pukar)[a-z]*( |$)|call me ");
    public static final LQ1 e = new LQ1("(^| )((rakh|badal|badl|change|chenj|chej|cheinj|chainj)[a-z]*|rahega|rahegi|rahe|hoga|hogi)( |$)|(^| )(aaj|ab|abhi) se( |$)");
    public static final LQ1 f = new LQ1("(awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)( [a-z0-9]+){0,3} (badal|badl|change|chenj|chej|cheinj|chainj|chanj)[a-z]*|(badal|badl|change|chenj|chej|cheinj|chainj|chanj)[a-z]*( [a-z0-9]+){0,3} (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)|(dusri|doosri|doosaree|dusra|doosra|doosara|koi aur|koee aur|alag|nayi|nai|naya|naee|different|another|new) (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)");
    public static final LQ1 g = new LQ1("(^| )(mera|meri|meree|mere|hamara|hamari|hamaree|my) (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)|pehcha+n|pahacha+n|guardian|gardiyan|(^| )(volume|volyoom|tez|dheere|dheeme|dheema|dheemi|loud|mute|gaana|gana|gane|gaane|song|geet|music)( |$)|(^| )(voice|vois|voyas) (message|mesej|maisej|note|not|call|kol|typing|taiping|search|engine|injan|recording|record|memo)");
    public static final LQ1 h = new LQ1("(^| )((ladke|ladka|ladake|ladaka|ladko|male|mel|mard|aadmi|aadami|boy|man|purush|mardana)|(ladki|ladaki|ladakee|female|feemel|fimel|aurat|girl|mahila|lady|ledeej|ladies))( (ki|kee|ka|wali|vali|valee|walee|jaisi|jaisee))? (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)");
    public static final LQ1 i;

    static {
        Pattern.compile("(^| )(ladke|ladka|ladake|ladaka|ladko|male|mel|mard|aadmi|aadami|boy|man|purush|mardana)( (ki|kee|ka|wali|vali|valee|walee|jaisi|jaisee))? (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)");
        i = new LQ1("(^| )(friday|fraide|fraaide|venom|venam|vainam|jarvis|jarvees|jaarvis|persona|parsona|character|kairektar)( |$)|(^| )(bula|bulao|bulaao|bulaa|bulau|bulaun)( |$)|kisi aur ko|kisee aur ko|doosre ko|dusre ko|doosare ko");
    }

    public static boolean a(String str) {
        Map map = AbstractC6392nk2.a;
        if (str == null) {
            str = "";
        }
        String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(str));
        if (strM.length() == 0) {
            return false;
        }
        if (a.a(strM)) {
            return e.a(strM);
        }
        return (d.a(strM) || !b.a(strM) || c.a(strM)) ? false : true;
    }

    public static boolean b(String str) {
        Map map = AbstractC6392nk2.a;
        if (str == null) {
            str = "";
        }
        String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(str));
        return (strM.length() == 0 || g.a(strM) || !f.a(strM) || i.a(strM) || h.a(strM)) ? false : true;
    }
}
