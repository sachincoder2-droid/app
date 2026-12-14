package defpackage;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: oC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6513oC0 {
    public static final Set d = B52.i("factual_error", "time_sensitive", "unanswered");
    public volatile boolean a = false;
    public final InterfaceC0139Bi0 b;
    public long c;

    public C6513oC0(C5851lj1 c5851lj1) {
        this.b = c5851lj1;
    }

    public final void a(C6245nC0 c6245nC0, long j, NQ1 nq1, long j2, boolean z) {
        String strF;
        if (this.a) {
            float f = c6245nC0.a;
            if (f < 0.9f) {
                strF = AbstractC6079mb1.e("score ", String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)), " < 0.9");
            } else if (nq1 == NQ1.MEDIA) {
                strF = "media playing";
            } else if (nq1 == NQ1.MAYA_SPEAKING) {
                strF = "already speaking";
            } else if (nq1 == NQ1.CONVERSATION && !z) {
                strF = "conversation in progress and she wasn't named";
            } else if (j2 < 1500) {
                strF = AbstractC2951au1.f(j2, "only ", "ms of silence");
            } else {
                long j3 = j - this.c;
                if (j3 < 600000) {
                    strF = AbstractC2951au1.f(j3 / ((long) 1000), "last interjection was ", "s ago");
                } else {
                    strF = AbstractC8011tn2.o(c6245nC0.d) ? "nothing to say" : null;
                }
            }
            if (strF != null) {
                return;
            }
            this.c = j;
            try {
                this.b.k(c6245nC0.d);
            } catch (Throwable unused) {
            }
        }
    }
}
