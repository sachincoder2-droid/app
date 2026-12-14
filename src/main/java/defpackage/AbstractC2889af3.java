package defpackage;

/* JADX INFO: renamed from: af3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2889af3 {
    public static final C6685or a(float f, long j) {
        return new C6685or(f, new C0453Ei2(j));
    }

    public static C6613ob b(int i, int i2, int i3) {
        C4448gV1 c4448gV1 = GM.c;
        AbstractC3934ea3.e(i3);
        return new C6613ob(AbstractC3415ce.b(i, i2, i3, true, c4448gV1));
    }

    public static long c(String str) {
        int i;
        int length = str.length();
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(length, 0, "endIndex < beginIndex: ", " < ").toString());
        }
        if (length > str.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("endIndex > string.length: ", length, " > ");
            sbH.append(str.length());
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        long j = 0;
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                j++;
            } else {
                if (cCharAt < 2048) {
                    i = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i = 3;
                } else {
                    int i3 = i2 + 1;
                    char cCharAt2 = i3 < length ? str.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j++;
                        i2 = i3;
                    } else {
                        j += (long) 4;
                        i2 += 2;
                    }
                }
                j += (long) i;
            }
            i2++;
        }
        return j;
    }
}
