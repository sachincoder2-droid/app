package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: jq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5342jq0 {
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final LinkedHashSet j;
    public static final Set k;
    public static final List l;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;

    static {
        Set setI = B52.i("LANG", "LANGUAGE", "DETECTED", "DETECTED LANGUAGE");
        f = setI;
        Set setI2 = B52.i("SAME", "SAME LANGUAGE");
        g = setI2;
        Set setI3 = B52.i("ROMAN", "ROMANISED", "ROMANIZED", "TRANSCRIPT", "TRANSCRIPTION");
        h = setI3;
        Set setI4 = B52.i("TRANSLATION", "TRANSLATED", "MEANING");
        i = setI4;
        j = B52.g(B52.g(B52.g(setI, setI2), setI3), setI4);
        k = B52.i("", "-", "--", "n/a", "na", "none", "unknown", "unclear", "null");
        l = AbstractC6820pM.i("i cannot", "i can't", "i can not", "i am unable", "i'm unable", "as an ai", "i am not able", "unable to transcribe", "unable to process", "cannot transcribe", "can't transcribe", "no audio was provided", "i don't have the ability", "sorry, i cannot");
    }

    public C5342jq0(String str, String str2, String str3, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5342jq0)) {
            return false;
        }
        C5342jq0 c5342jq0 = (C5342jq0) obj;
        return AbstractC2894ag3.b(this.a, c5342jq0.a) && AbstractC2894ag3.b(this.b, c5342jq0.b) && AbstractC2894ag3.b(this.c, c5342jq0.c) && this.d == c5342jq0.d && this.e == c5342jq0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeardNote(language=");
        sb.append(this.a);
        sb.append(", roman=");
        sb.append(this.b);
        sb.append(", translation=");
        sb.append(this.c);
        sb.append(", sameLanguage=");
        sb.append(this.d);
        sb.append(", structured=");
        return PU1.e(sb, this.e, ")");
    }
}
