package defpackage;

import android.util.Base64;
import java.net.URI;

/* JADX INFO: renamed from: hs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4816hs0 {
    public static final int[] a = {92, 46, 167, 19, 96, 248, 137, 75, 210, 55, 30, 197, 170, 6, 113, 233};
    public static final C3208br2 b = new C3208br2(C0683Go0.U);
    public static final C3208br2 c = new C3208br2(C0683Go0.V);
    public static final C3208br2 d = new C3208br2(C0683Go0.W);

    public static final String a(String str) {
        Object nu1;
        if (str.length() == 0) {
            return "";
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            int length = bArrDecode.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) ((bArrDecode[i] & 255) ^ a[i % 16]);
            }
            nu1 = new String(bArr, SD.a);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "" : nu1);
    }

    public static boolean b(String str) {
        Object nu1;
        if (((String) b.getValue()).length() == 0 && ((String) c.getValue()).length() == 0 && ((String) d.getValue()).length() == 0) {
            return true;
        }
        try {
            nu1 = new URI(str).getHost();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        if (str2 == null) {
            str2 = "";
        }
        C3208br2 c3208br2 = b;
        if (((String) c3208br2.getValue()).length() > 0 && str2.equalsIgnoreCase((String) c3208br2.getValue())) {
            return true;
        }
        C3208br2 c3208br3 = c;
        if (((String) c3208br3.getValue()).length() > 0 && str2.equalsIgnoreCase((String) c3208br3.getValue())) {
            return true;
        }
        C3208br2 c3208br4 = d;
        if (((String) c3208br4.getValue()).length() > 0 && str2.equalsIgnoreCase((String) c3208br4.getValue())) {
            return true;
        }
        int[] iArr = C4103fC0.a;
        C4103fC0.c = true;
        return false;
    }
}
