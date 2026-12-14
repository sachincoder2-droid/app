package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4523gm implements InterfaceC8015to2 {
    public Object O;
    public int P;
    public Object Q;
    public Object R;
    public Object S;
    public Object T;
    public Object U;

    public C4523gm(String str, int i, C1194Lm c1194Lm, Size size, C0878Il c0878Il, W30 w30, Range range) {
        this.O = str;
        this.P = i;
        this.Q = c1194Lm;
        this.R = size;
        this.S = c0878Il;
        this.T = w30;
        this.U = range;
    }

    public C4791hm a() {
        String strJ = this.P == 0 ? " registrationStatus" : "";
        if (((Long) this.T) == null) {
            strJ = strJ.concat(" expiresInSecs");
        }
        if (((Long) this.U) == null) {
            strJ = AbstractC3708dj.j(strJ, " tokenCreationEpochInSecs");
        }
        if (!strJ.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strJ));
        }
        return new C4791hm(this.P, ((Long) this.T).longValue(), ((Long) this.U).longValue(), (String) this.O, (String) this.Q, (String) this.R, (String) this.S);
    }

    public boolean b() {
        return (this.P < ((List) this.S).size()) || (((ArrayList) this.U).isEmpty() ^ true);
    }

    @Override // defpackage.InterfaceC8015to2, defpackage.KM1
    public Object get() {
        C0878Il c0878Il = (C0878Il) this.S;
        int i = c0878Il.d;
        Range range = C1105Kp2.o;
        Range range2 = (Range) this.U;
        int iIntValue = !Objects.equals(range2, range) ? ((Integer) range2.clamp(Integer.valueOf(i))).intValue() : i;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(i);
        boolean zEquals = Objects.equals(range2, range);
        Object obj = range2;
        if (!zEquals) {
            obj = "<UNSPECIFIED>";
        }
        String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", numValueOf, numValueOf2, obj);
        Range range3 = ((C1194Lm) this.Q).c;
        int i2 = ((W30) this.T).b;
        Size size = (Size) this.R;
        int i3 = iIntValue;
        int iC = AbstractC3873eL2.c(c0878Il.c, i2, c0878Il.h, i3, c0878Il.d, size.getWidth(), c0878Il.e, size.getHeight(), c0878Il.f, range3);
        String str = (String) this.O;
        int i4 = c0878Il.g;
        C0986Jm c0986JmA = AbstractC3873eL2.a(i4, str);
        C0778Hm c0778HmD = C0882Im.d();
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        c0778HmD.a = str;
        int i5 = this.P;
        if (i5 == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        c0778HmD.c = i5;
        c0778HmD.d = size;
        c0778HmD.i = Integer.valueOf(iC);
        c0778HmD.g = Integer.valueOf(iIntValue);
        c0778HmD.b = Integer.valueOf(i4);
        c0778HmD.f = c0986JmA;
        return c0778HmD.a();
    }
}
