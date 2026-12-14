package defpackage;

/* JADX INFO: renamed from: Gj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0665Gj2 {
    public final int a;
    public final int b;

    public C0665Gj2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0665Gj2)) {
            return false;
        }
        C0665Gj2 c0665Gj2 = (C0665Gj2) obj;
        return this.a == c0665Gj2.a && this.b == c0665Gj2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SpeakerInputPlan(kind=");
        int i = this.a;
        if (i == 1) {
            str = "RAW_WAVEFORM";
        } else if (i != 2) {
            str = i != 3 ? "null" : "KALDI_FBANK";
        } else {
            str = "TORCHAUDIO_MEL";
        }
        sb.append(str);
        sb.append(", fixedSamples=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
