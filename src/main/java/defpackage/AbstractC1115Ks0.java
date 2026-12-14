package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Ks0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1115Ks0 {
    public static final C1849Ru a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;

    static {
        C1849Ru c1849Ru = new C1849Ru("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n".getBytes(SD.a));
        c1849Ru.Q = "PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n";
        a = c1849Ru;
        b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        c = new String[64];
        String[] strArr = new String[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        for (int i = 0; i < 256; i++) {
            strArr[i] = AbstractC5471kJ2.i("%8s", Integer.toBinaryString(i)).replace(' ', '0');
        }
        d = strArr;
        String[] strArr2 = c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i2 = iArr[0];
        strArr2[i2 | 8] = NK.h(new StringBuilder(), strArr2[i2], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            String[] strArr3 = c;
            int i6 = i5 | i4;
            strArr3[i6] = strArr3[i5] + '|' + strArr3[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i5]);
            sb.append('|');
            strArr3[i6 | 8] = NK.h(sb, strArr3[i4], "|PADDED");
        }
        int length = c.length;
        for (int i7 = 0; i7 < length; i7++) {
            String[] strArr4 = c;
            if (strArr4[i7] == null) {
                strArr4[i7] = d[i7];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    public static String a(boolean z, int i, int i2, int i3, int i4) {
        String strR;
        String[] strArr = b;
        String strI = i3 < strArr.length ? strArr[i3] : AbstractC5471kJ2.i("0x%02x", Integer.valueOf(i3));
        if (i4 == 0) {
            strR = "";
        } else {
            String[] strArr2 = d;
            if (i3 == 2 || i3 == 3) {
                strR = strArr2[i4];
            } else if (i3 == 4 || i3 == 6) {
                strR = i4 == 1 ? "ACK" : strArr2[i4];
            } else if (i3 == 7 || i3 == 8) {
                strR = strArr2[i4];
            } else {
                String[] strArr3 = c;
                String str = i4 < strArr3.length ? strArr3[i4] : strArr2[i4];
                if (i3 != 5 || (i4 & 4) == 0) {
                    strR = (i3 != 0 || (i4 & 32) == 0) ? str : AbstractC8011tn2.r(str, "PRIORITY", "COMPRESSED", false);
                } else {
                    strR = AbstractC8011tn2.r(str, "HEADERS", "PUSH_PROMISE", false);
                }
            }
        }
        return AbstractC5471kJ2.i("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), strI, strR);
    }
}
