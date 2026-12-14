package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ch0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3431ch0 {
    public static final Set a = B52.i("aquí", "qué", "cómo", "está", "estás", "también", "corazón", "más", "sí", "tú", "mí", "días", "pasó", "cuéntame", "dónde", "cuándo", "quién", "allá", "acá", "ahí", "estaré", "podrías", "mamá", "papá");
    public static final Set b = B52.i("hola", "estoy", "aqui", "amor", "cariño", "carino", "gracias", "contigo", "siempre", "puedo", "ayudarte", "quieres", "tienes", "eres", "muy", "pero", "porque", "todo", "bien", "pasa", "nada", "mucho", "hoy", "noche", "buenos", "buenas", "verdad", "bueno", "para", "esta", "estas", "que", "como", "cielo", "mi", "ti", "una", "los", "las", "del", "con", "por", "lista", "escucharte", "necesitas", "cuidarte");
    public static final Set c = B52.i("você", "não", "olá", "obrigado", "obrigada");
    public static final Set d = B52.i("está", "também");
    public static final Set e = B52.i("tudo", "bem", "meu", "minha", "amor", "estou", "aqui", "querido", "querida", "com", "para", "muito");
    public static final Map f = PU0.g(new C5911ly1(EnumC3164bh0.Q, AbstractC6820pM.i("spanish", "espanol", "español", "स्पैनिश", "स्पेनिश", "स्पेनिष")), new C5911ly1(EnumC3164bh0.R, AbstractC6820pM.i("portuguese", "portugese", "portugues", "पुर्तगाली")), new C5911ly1(EnumC3164bh0.S, AbstractC6820pM.i("korean", "koriyan", "koreyan", "कोरियन", "कोरियाई", "কোরিয়ান")), new C5911ly1(EnumC3164bh0.T, AbstractC6820pM.i("japanese", "japani", "jaapani", "जापानी", "জাপানি")), new C5911ly1(EnumC3164bh0.U, AbstractC6820pM.i("chinese", "chini", "cheeni", "mandarin", "चाइनीज", "चाइनीज़", "चीनी")));

    public static boolean a(EnumC3164bh0 enumC3164bh0, String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Iterable iterable = (Iterable) PU0.d(enumC3164bh0, f);
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static EnumC3164bh0 b(String str) {
        int i;
        int i2;
        int i3;
        if (AbstractC8011tn2.o(str)) {
            return null;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if ((44032 <= cCharAt && cCharAt < 55216) || ((4352 <= cCharAt && cCharAt < 4608) || (12592 <= cCharAt && cCharAt < 12688))) {
                i5++;
            } else if (12352 <= cCharAt && cCharAt < 12544) {
                i6++;
            } else if (19968 <= cCharAt && cCharAt < 40960) {
                i7++;
            } else if (Character.isLetter(cCharAt)) {
                i8++;
            }
        }
        int i10 = i5 + i6 + i7;
        if (i10 >= 2 && i10 * 100 >= (i10 + i8) * 60) {
            if (i5 >= 2 && i5 >= i6 + i7) {
                return EnumC3164bh0.S;
            }
            if (i6 >= 2) {
                return EnumC3164bh0.T;
            }
            if (i7 >= 2) {
                return EnumC3164bh0.U;
            }
        }
        ArrayList<String> arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt2 = lowerCase.charAt(i11);
            if (Character.isLetter(cCharAt2)) {
                sb.append(cCharAt2);
            } else if (sb.length() > 0) {
                AbstractC3708dj.q(sb, arrayList, 0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        Set set = c;
        if (zIsEmpty) {
            i = 0;
        } else {
            i = 0;
            for (String str2 : arrayList) {
                if (set.contains(str2) || AbstractC8011tn2.l(str2, "ção", false) || AbstractC8011tn2.l(str2, "ções", false) || AbstractC5868ln2.y(str2, (char) 227) || AbstractC5868ln2.y(str2, (char) 245)) {
                    i++;
                    if (i < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (String str3 : arrayList) {
                if (set.contains(str3) || d.contains(str3) || e.contains(str3)) {
                    i2++;
                    if (i2 < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
        }
        if (i >= 1 && i2 >= 3 && i2 * 100 >= arrayList.size() * 40) {
            return EnumC3164bh0.R;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt3 = str.charAt(i13);
            if (cCharAt3 == 191 || cCharAt3 == 161 || cCharAt3 == 241 || cCharAt3 == 209) {
                i12++;
            }
        }
        if (arrayList.isEmpty()) {
            i3 = 0;
        } else {
            Iterator it = arrayList.iterator();
            i3 = 0;
            while (it.hasNext()) {
                if (a.contains((String) it.next()) && (i3 = i3 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        int i14 = i12 + i3;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (b.contains((String) it2.next()) && (i4 = i4 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        int i15 = i4 + i14;
        if (((i14 < 1 || i15 < 3) && i15 < 4) || i15 * 100 < arrayList.size() * 40) {
            return null;
        }
        return EnumC3164bh0.Q;
    }
}
