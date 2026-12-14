package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YO2 {
    public final String a;
    public final String b;
    public final boolean c;

    public YO2(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YO2)) {
            return false;
        }
        YO2 yo2 = (YO2) obj;
        return AbstractC2894ag3.b(this.a, yo2.a) && AbstractC2894ag3.b(this.b, yo2.b) && this.c == yo2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceOption(id=");
        sb.append(this.a);
        sb.append(", characteristic=");
        sb.append(this.b);
        sb.append(", feminine=");
        return PU1.e(sb, this.c, ")");
    }
}
