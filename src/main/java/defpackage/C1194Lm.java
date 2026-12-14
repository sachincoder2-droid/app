package defpackage;

import android.util.Range;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;

/* JADX INFO: renamed from: Lm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1194Lm {
    public static final Range e;
    public static final Range f;
    public static final AW2 g;
    public final AW2 a;
    public final Range b;
    public final Range c;
    public final int d;

    static {
        Integer numValueOf = Integer.valueOf(Reader.READ_DONE);
        e = new Range(0, numValueOf);
        f = new Range(0, numValueOf);
        C6129mm c6129mm = C6129mm.e;
        g = AW2.i(Arrays.asList(c6129mm, C6129mm.d, C6129mm.c), new C1293Ml(c6129mm, 1));
    }

    public C1194Lm(AW2 aw2, Range range, Range range2, int i) {
        this.a = aw2;
        this.b = range;
        this.c = range2;
        this.d = i;
    }

    public static C6956pr2 a() {
        C6956pr2 c6956pr2 = new C6956pr2(4);
        c6956pr2.l(g);
        Range range = e;
        if (range == null) {
            throw new NullPointerException("Null frameRate");
        }
        c6956pr2.Q = range;
        Range range2 = f;
        if (range2 == null) {
            throw new NullPointerException("Null bitrate");
        }
        c6956pr2.R = range2;
        c6956pr2.S = -1;
        return c6956pr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1194Lm)) {
            return false;
        }
        C1194Lm c1194Lm = (C1194Lm) obj;
        return this.a.equals(c1194Lm.a) && this.b.equals(c1194Lm.b) && this.c.equals(c1194Lm.c) && this.d == c1194Lm.d;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoSpec{qualitySelector=");
        sb.append(this.a);
        sb.append(", frameRate=");
        sb.append(this.b);
        sb.append(", bitrate=");
        sb.append(this.c);
        sb.append(", aspectRatio=");
        return AbstractC3708dj.l(sb, this.d, "}");
    }
}
