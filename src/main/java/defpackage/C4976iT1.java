package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: iT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4976iT1 {
    public static final Set c;
    public static final Set d;
    public static final LinkedHashSet e;
    public final String a;
    public final String b;

    static {
        Set setI = B52.i("REPLY", "MESSAGE", "TRANSLATION", "OUT");
        c = setI;
        Set setI2 = B52.i("BACK", "MEANING", "BACK-TRANSLATION", "BACKTRANSLATION", "CHECK");
        d = setI2;
        e = B52.g(setI, setI2);
    }

    public C4976iT1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4976iT1)) {
            return false;
        }
        C4976iT1 c4976iT1 = (C4976iT1) obj;
        return AbstractC2894ag3.b(this.a, c4976iT1.a) && AbstractC2894ag3.b(this.b, c4976iT1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReplyDraft(reply=");
        sb.append(this.a);
        sb.append(", back=");
        return NK.h(sb, this.b, ")");
    }
}
