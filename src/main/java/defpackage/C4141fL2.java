package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: fL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4141fL2 implements InterfaceC8015to2 {
    public static final Size U = new Size(1280, 720);
    public static final Range V = new Range(1, 60);
    public final String O;
    public final int P;
    public final C1194Lm Q;
    public final Size R;
    public final W30 S;
    public final Range T;

    public C4141fL2(String str, int i, C1194Lm c1194Lm, Size size, W30 w30, Range range) {
        this.O = str;
        this.P = i;
        this.Q = c1194Lm;
        this.R = size;
        this.S = w30;
        this.T = range;
    }

    @Override // defpackage.InterfaceC8015to2, defpackage.KM1
    public final Object get() {
        Integer num;
        Range range = C1105Kp2.o;
        Range range2 = this.T;
        int iIntValue = !Objects.equals(range2, range) ? ((Integer) V.clamp((Integer) range2.getUpper())).intValue() : 30;
        Integer numValueOf = Integer.valueOf(iIntValue);
        boolean zEquals = Objects.equals(range2, range);
        Object obj = range2;
        if (!zEquals) {
            obj = "<UNSPECIFIED>";
        }
        String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", numValueOf, obj);
        Range range3 = this.Q.c;
        W30 w30 = this.S;
        int i = w30.b;
        Size size = this.R;
        int width = size.getWidth();
        Size size2 = U;
        int iC = AbstractC3873eL2.c(14000000, i, 8, iIntValue, 30, width, size2.getWidth(), size.getHeight(), size2.getHeight(), range3);
        HashMap map = Z30.c;
        String str = this.O;
        Map map2 = (Map) map.get(str);
        int iIntValue2 = (map2 == null || (num = (Integer) map2.get(w30)) == null) ? -1 : num.intValue();
        C0986Jm c0986JmA = AbstractC3873eL2.a(iIntValue2, str);
        C0778Hm c0778HmD = C0882Im.d();
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        c0778HmD.a = str;
        int i2 = this.P;
        if (i2 == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        c0778HmD.c = i2;
        c0778HmD.d = size;
        c0778HmD.i = Integer.valueOf(iC);
        c0778HmD.g = Integer.valueOf(iIntValue);
        c0778HmD.b = Integer.valueOf(iIntValue2);
        c0778HmD.f = c0986JmA;
        return c0778HmD.a();
    }
}
