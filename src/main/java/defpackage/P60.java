package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P60 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;

    public /* synthetic */ P60() {
        this(50, 24000, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P60)) {
            return false;
        }
        P60 p60 = (P60) obj;
        return this.a == p60.a && this.b == p60.b && this.c == p60.c && this.d == p60.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC7055qD2.i(AbstractC7055qD2.i(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "EngineSettings(maxTokensPerChunk=" + this.a + ", padShortInputs=" + this.b + ", appendTerminalPunctuation=" + this.c + ", sampleRate=" + this.d + ")";
    }

    public P60(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
    }
}
