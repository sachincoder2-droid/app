package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5412k6 {
    public static final Set o = B52.i("auto", "deepgram", "device", "openrouter", "hunter");
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final boolean n;

    public C5412k6(boolean z, String str, String str2, String str3, boolean z2, boolean z3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z4) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z2;
        this.f = z3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = str10;
        this.n = z4;
    }

    public static C5412k6 a(C5412k6 c5412k6, String str, String str2, int i) {
        return new C5412k6(c5412k6.a, c5412k6.b, str, c5412k6.d, c5412k6.e, c5412k6.f, (i & 64) != 0 ? c5412k6.g : str2, c5412k6.h, c5412k6.i, c5412k6.j, c5412k6.k, c5412k6.l, c5412k6.m, c5412k6.n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5412k6)) {
            return false;
        }
        C5412k6 c5412k6 = (C5412k6) obj;
        return this.a == c5412k6.a && AbstractC2894ag3.b(this.b, c5412k6.b) && AbstractC2894ag3.b(this.c, c5412k6.c) && AbstractC2894ag3.b(this.d, c5412k6.d) && this.e == c5412k6.e && this.f == c5412k6.f && AbstractC2894ag3.b(this.g, c5412k6.g) && AbstractC2894ag3.b(this.h, c5412k6.h) && AbstractC2894ag3.b(this.i, c5412k6.i) && AbstractC2894ag3.b(this.j, c5412k6.j) && AbstractC2894ag3.b(this.k, c5412k6.k) && AbstractC2894ag3.b(this.l, c5412k6.l) && AbstractC2894ag3.b(this.m, c5412k6.m) && this.n == c5412k6.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e), 31, this.f), this.g, 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), this.l, 31), this.m, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AgenticConfig(enabled=");
        sb.append(this.a);
        sb.append(", baseUrl=");
        sb.append(this.b);
        sb.append(", model=");
        sb.append(this.c);
        sb.append(", stt=");
        sb.append(this.d);
        sb.append(", think=");
        sb.append(this.e);
        sb.append(", vision=");
        sb.append(this.f);
        sb.append(", eyesModel=");
        sb.append(this.g);
        sb.append(", voice=");
        sb.append(this.h);
        sb.append(", ttsModel=");
        sb.append(this.i);
        sb.append(", orTtsModel=");
        sb.append(this.j);
        sb.append(", ultraVoice=");
        sb.append(this.k);
        sb.append(", orSttModel=");
        sb.append(this.l);
        sb.append(", routing=");
        sb.append(this.m);
        sb.append(", attend=");
        return PU1.e(sb, this.n, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5412k6() {
        this(false, "maya-plan://agentic", "deepseek-flash", "auto", false, false, "", "live", "gemini-3.8-flash-lite-tts", "openai/gpt-audio-mini", "cute", "google/gemini-3.1-flash-lite", "fastest", true);
        EnumC9337yk0 enumC9337yk0 = EnumC9337yk0.R;
    }
}
