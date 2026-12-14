package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CA {
    public final V90 a;
    public final int b;
    public final int c;
    public final float d;
    public final boolean e;
    public final EnumC2063Tv1 f;
    public final List g;
    public final String h;

    public CA(V90 v90, int i, int i2, float f, boolean z, EnumC2063Tv1 enumC2063Tv1, List list, String str) {
        this.a = v90;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = z;
        this.f = enumC2063Tv1;
        this.g = list;
        this.h = str;
    }

    public static CA a(CA ca, V90 v90, int i, int i2, float f, boolean z, EnumC2063Tv1 enumC2063Tv1, ArrayList arrayList, String str, int i3) {
        V90 v91 = (i3 & 1) != 0 ? ca.a : v90;
        int i4 = (i3 & 2) != 0 ? ca.b : i;
        int i5 = (i3 & 4) != 0 ? ca.c : i2;
        float f2 = (i3 & 8) != 0 ? ca.d : f;
        boolean z2 = (i3 & 16) != 0 ? ca.e : z;
        EnumC2063Tv1 enumC2063Tv2 = (i3 & 32) != 0 ? ca.f : enumC2063Tv1;
        List list = (i3 & 64) != 0 ? ca.g : arrayList;
        String str2 = (i3 & 128) != 0 ? ca.h : str;
        ca.getClass();
        return new CA(v91, i4, i5, f2, z2, enumC2063Tv2, list, str2);
    }

    public final String b() {
        return this.h;
    }

    public final EnumC2063Tv1 c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CA)) {
            return false;
        }
        CA ca = (CA) obj;
        return this.a == ca.a && this.b == ca.b && this.c == ca.c && Float.compare(this.d, ca.d) == 0 && this.e == ca.e && this.f == ca.f && AbstractC2894ag3.b(this.g, ca.g) && AbstractC2894ag3.b(this.h, ca.h);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
        int i = this.c;
        int i2 = AbstractC7055qD2.i(AbstractC1258Mc0.g(this.d, (iQ + (i == 0 ? 0 : AbstractC0094Ax.C(i))) * 31, 31), 31, this.e);
        EnumC2063Tv1 enumC2063Tv1 = this.f;
        int iE = AbstractC9355yo2.e(this.g, (i2 + (enumC2063Tv1 == null ? 0 : enumC2063Tv1.hashCode())) * 31, 31);
        String str = this.h;
        return iE + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaptureUi(step=");
        sb.append(this.a);
        sb.append(", taken=");
        sb.append(this.b);
        sb.append(", hint=");
        sb.append(NK.n(this.c));
        sb.append(", progress=");
        sb.append(this.d);
        sb.append(", aligned=");
        sb.append(this.e);
        sb.append(", result=");
        sb.append(this.f);
        sb.append(", live=");
        sb.append(this.g);
        sb.append(", cameraError=");
        return NK.h(sb, this.h, ")");
    }

    public /* synthetic */ CA() {
        this(V90.O, 0, 0, 0.0f, false, null, Q50.O, null);
    }
}
