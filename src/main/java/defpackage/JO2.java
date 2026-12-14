package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JO2 {
    public final int a;
    public final Integer b;
    public final boolean c;

    public JO2(int i, Integer num, boolean z) {
        this.a = i;
        this.b = num;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JO2)) {
            return false;
        }
        JO2 jo2 = (JO2) obj;
        return this.a == jo2.a && AbstractC2894ag3.b(this.b, jo2.b) && this.c == jo2.c;
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.a) * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.c) + ((iC + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Verdict(kind=");
        int i = this.a;
        if (i == 1) {
            str = "VOICE_NOTE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "UNKNOWN";
        } else {
            str = "AUDIO_FILE";
        }
        sb.append(str);
        sb.append(", seconds=");
        sb.append(this.b);
        sb.append(", durationOk=");
        return PU1.e(sb, this.c, ")");
    }
}
