package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: kI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5465kI0 {
    public long e;
    public final long a = 4000;
    public final long b = 3000;
    public long c = -2305843009213693952L;
    public long d = -2305843009213693952L;
    public long f = -2305843009213693952L;

    public final int a(long j, String str, long j2, boolean z, long j3) {
        long j4 = this.c;
        if (j4 == -2305843009213693952L) {
            return 1;
        }
        if (j2 != this.e) {
            this.c = -2305843009213693952L;
            return 5;
        }
        if (j > Math.max(j4 + this.a, this.d + this.b)) {
            this.c = -2305843009213693952L;
            return 6;
        }
        Map map = AbstractC6673oo.a;
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '<' || cCharAt == '[') {
                i++;
            } else if (cCharAt == '>' || cCharAt == ']') {
                if (i > 0) {
                    i--;
                }
            } else if (i == 0) {
                sb.append(cCharAt);
            }
        }
        int i3 = 2;
        int i4 = AbstractC6673oo.a(sb.toString()).a;
        if (i4 == 2) {
            i3 = 4;
        } else if (!z && i4 != 5 && (i4 != 1 || j3 < 1500)) {
            i3 = 3;
        }
        if (i3 == 4 || i3 == 3) {
            this.c = -2305843009213693952L;
        }
        return i3;
    }
}
