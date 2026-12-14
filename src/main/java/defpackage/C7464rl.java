package defpackage;

import android.util.Range;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7464rl {
    public static final Range f;
    public static final Range g;
    public final Range a;
    public final int b;
    public final int c;
    public final Range d;
    public final int e;

    static {
        Integer numValueOf = Integer.valueOf(Reader.READ_DONE);
        f = new Range(0, numValueOf);
        g = new Range(0, numValueOf);
        C8890x5 c8890x5A = a();
        c8890x5A.f = 0;
        c8890x5A.m();
    }

    public C7464rl(Range range, int i, int i2, Range range2, int i3) {
        this.a = range;
        this.b = i;
        this.c = i2;
        this.d = range2;
        this.e = i3;
    }

    public static C8890x5 a() {
        C8890x5 c8890x5 = new C8890x5(3, false);
        c8890x5.c = -1;
        c8890x5.d = -1;
        c8890x5.f = -1;
        Range range = f;
        if (range == null) {
            throw new NullPointerException("Null bitrate");
        }
        c8890x5.b = range;
        Range range2 = g;
        if (range2 == null) {
            throw new NullPointerException("Null sampleRate");
        }
        c8890x5.e = range2;
        return c8890x5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7464rl)) {
            return false;
        }
        C7464rl c7464rl = (C7464rl) obj;
        return this.a.equals(c7464rl.a) && this.b == c7464rl.b && this.c == c7464rl.c && this.d.equals(c7464rl.d) && this.e == c7464rl.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioSpec{bitrate=");
        sb.append(this.a);
        sb.append(", sourceFormat=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", sampleRate=");
        sb.append(this.d);
        sb.append(", channelCount=");
        return AbstractC3708dj.l(sb, this.e, "}");
    }
}
