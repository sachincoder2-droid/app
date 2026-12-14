package defpackage;

/* JADX INFO: renamed from: lQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5764lQ {
    public static final LQ1 c = new LQ1("(?i)^\\**\\s*subject\\s*\\**\\s*[:\\-]\\s*(.+)$");
    public static final LQ1 d = new LQ1("(?i)^\\**\\s*(body|message|email)\\s*\\**\\s*[:\\-]\\s*");
    public static final LQ1 e = new LQ1("(?i)^(sure[,!.]?\\s*)?(here('?s| is)|below is|this is|i've (written|drafted)|draft)\\b[^\\n]{0,80}[:.]$");
    public final String a;
    public final String b;

    public C5764lQ(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5764lQ)) {
            return false;
        }
        C5764lQ c5764lQ = (C5764lQ) obj;
        return AbstractC2894ag3.b(this.a, c5764lQ.a) && AbstractC2894ag3.b(this.b, c5764lQ.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComposedDraft(subject=");
        sb.append(this.a);
        sb.append(", body=");
        return NK.h(sb, this.b, ")");
    }
}
