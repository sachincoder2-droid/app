package defpackage;

import androidx.compose.foundation.layout.a;

/* JADX INFO: renamed from: jm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5327jm1 {
    public static final /* synthetic */ int a = 0;

    static {
        a.b(12, 0.0f, 2);
    }

    public static C4722hX a(long j, long j2, long j3, long j4, long j5, long j6, C7639sQ c7639sQ, int i) {
        long jD;
        long jD2;
        long jD3;
        long jD4;
        long jD5;
        if ((i & 1) != 0) {
            float f = AbstractC7470rm1.a;
            jD = BM.d(32, c7639sQ);
        } else {
            jD = j;
        }
        long j7 = (i & 2) != 0 ? C8427vM.g : j2;
        if ((i & 4) != 0) {
            float f2 = AbstractC7470rm1.a;
            jD2 = BM.d(15, c7639sQ);
        } else {
            jD2 = j3;
        }
        if ((i & 8) != 0) {
            float f3 = AbstractC7470rm1.a;
            jD3 = BM.d(19, c7639sQ);
        } else {
            jD3 = j4;
        }
        if ((i & 16) != 0) {
            float f4 = AbstractC7470rm1.a;
            jD4 = BM.d(15, c7639sQ);
        } else {
            jD4 = j5;
        }
        if ((i & 32) != 0) {
            float f5 = AbstractC7470rm1.a;
            jD5 = BM.d(19, c7639sQ);
        } else {
            jD5 = j6;
        }
        return new C4722hX(jD2, jD3, jD4, jD5, jD, j7, jD4, jD5);
    }
}
