package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Cn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0263Cn0 {
    public final C7898tN2 a;
    public final float b;
    public final String c;
    public final List d;

    public C0263Cn0(C7898tN2 c7898tN2, float f, String str, AbstractC5813lb3 abstractC5813lb3, List list) {
        this.a = c7898tN2;
        this.b = f;
        this.c = str;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0263Cn0)) {
            return false;
        }
        C0263Cn0 c0263Cn0 = (C0263Cn0) obj;
        if (!AbstractC2894ag3.b(this.a, c0263Cn0.a) || Float.compare(this.b, c0263Cn0.b) != 0 || !AbstractC2894ag3.b(this.c, c0263Cn0.c)) {
            return false;
        }
        c0263Cn0.getClass();
        return AbstractC2894ag3.b(null, null) && AbstractC2894ag3.b(this.d, c0263Cn0.d);
    }

    public final int hashCode() {
        C7898tN2 c7898tN2 = this.a;
        int iG = AbstractC1258Mc0.g(this.b, (c7898tN2 == null ? 0 : c7898tN2.hashCode()) * 31, 31);
        String str = this.c;
        return this.d.hashCode() + ((((iG + (str == null ? 0 : str.hashCode())) * 31) + 0) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestOutcome(match=");
        sb.append(this.a);
        sb.append(", voicedSeconds=");
        sb.append(this.b);
        sb.append(", problem=");
        sb.append(this.c);
        sb.append(", models=");
        sb.append((Object) null);
        sb.append(", windowScores=");
        return AbstractC3708dj.m(sb, this.d, ")");
    }

    public /* synthetic */ C0263Cn0(String str, float f) {
        this(null, f, str, null, Q50.O);
    }
}
