package defpackage;

/* JADX INFO: renamed from: wv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8846wv1 {
    public static final C8846wv1 i = new C8846wv1("MIC MUTED", "CONNECTING…", "LISTENING…", "SPEAKING…", "TAP TO RETRY", "HOW CAN I HELP YOU?", "MIC OFF", "AI ASSISTANT");
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public C8846wv1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8846wv1)) {
            return false;
        }
        C8846wv1 c8846wv1 = (C8846wv1) obj;
        return AbstractC2894ag3.b(this.a, c8846wv1.a) && AbstractC2894ag3.b(this.b, c8846wv1.b) && AbstractC2894ag3.b(this.c, c8846wv1.c) && AbstractC2894ag3.b(this.d, c8846wv1.d) && AbstractC2894ag3.b(this.e, c8846wv1.e) && AbstractC2894ag3.b(this.f, c8846wv1.f) && AbstractC2894ag3.b(this.g, c8846wv1.g) && AbstractC2894ag3.b(this.h, c8846wv1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrbCaptions(micMuted=");
        sb.append(this.a);
        sb.append(", connecting=");
        sb.append(this.b);
        sb.append(", listening=");
        sb.append(this.c);
        sb.append(", speaking=");
        sb.append(this.d);
        sb.append(", tapToRetry=");
        sb.append(this.e);
        sb.append(", idle=");
        sb.append(this.f);
        sb.append(", micOff=");
        sb.append(this.g);
        sb.append(", kicker=");
        return NK.h(sb, this.h, ")");
    }
}
