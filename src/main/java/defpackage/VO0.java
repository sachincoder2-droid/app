package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class VO0 {
    public static final List a = AbstractC6820pM.i(1, 2, 4);

    public static int a(int i, long j) {
        long jF = AbstractC9316yf3.f(((long) (i < 0 ? 0 : i)) * 28, 1500L);
        if (jF <= 0 || j >= jF) {
            return i;
        }
        if (j <= 0) {
            return 0;
        }
        return AbstractC9316yf3.i((int) ((((long) i) * j) / jF), 0, i);
    }
}
