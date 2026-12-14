package defpackage;

import android.graphics.Bitmap;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: g42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4335g42 {
    public final EnumC6246nC1 a;
    public final EnumC2997b42 b;
    public final C2729a42 c;
    public final float d;
    public final int e;
    public final Bitmap f;
    public final String g;
    public final EnumC2997b42 h;
    public final String i;
    public final String j;

    public C4335g42(EnumC6246nC1 enumC6246nC1, EnumC2997b42 enumC2997b42, C2729a42 c2729a42, float f, int i, Bitmap bitmap, String str, EnumC2997b42 enumC2997b43, String str2, String str3) {
        this.a = enumC6246nC1;
        this.b = enumC2997b42;
        this.c = c2729a42;
        this.d = f;
        this.e = i;
        this.f = bitmap;
        this.g = str;
        this.h = enumC2997b43;
        this.i = str2;
        this.j = str3;
    }

    public static C4335g42 a(C4335g42 c4335g42, EnumC6246nC1 enumC6246nC1, EnumC2997b42 enumC2997b42, C2729a42 c2729a42, float f, int i, Bitmap bitmap, String str, EnumC2997b42 enumC2997b43, String str2, String str3, int i2) {
        EnumC6246nC1 enumC6246nC2 = (i2 & 1) != 0 ? c4335g42.a : enumC6246nC1;
        EnumC2997b42 enumC2997b44 = (i2 & 2) != 0 ? c4335g42.b : enumC2997b42;
        C2729a42 c2729a43 = (i2 & 4) != 0 ? c4335g42.c : c2729a42;
        float f2 = (i2 & 8) != 0 ? c4335g42.d : f;
        int i3 = (i2 & 16) != 0 ? c4335g42.e : i;
        Bitmap bitmap2 = (i2 & 32) != 0 ? c4335g42.f : bitmap;
        String str4 = (i2 & 64) != 0 ? c4335g42.g : str;
        EnumC2997b42 enumC2997b45 = (i2 & 128) != 0 ? c4335g42.h : enumC2997b43;
        String str5 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c4335g42.i : str2;
        String str6 = (i2 & 512) != 0 ? c4335g42.j : str3;
        c4335g42.getClass();
        return new C4335g42(enumC6246nC2, enumC2997b44, c2729a43, f2, i3, bitmap2, str4, enumC2997b45, str5, str6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4335g42)) {
            return false;
        }
        C4335g42 c4335g42 = (C4335g42) obj;
        return this.a == c4335g42.a && this.b == c4335g42.b && AbstractC2894ag3.b(this.c, c4335g42.c) && Float.compare(this.d, c4335g42.d) == 0 && this.e == c4335g42.e && AbstractC2894ag3.b(this.f, c4335g42.f) && AbstractC2894ag3.b(this.g, c4335g42.g) && this.h == c4335g42.h && AbstractC2894ag3.b(this.i, c4335g42.i) && AbstractC2894ag3.b(this.j, c4335g42.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        EnumC2997b42 enumC2997b42 = this.b;
        int iHashCode2 = (iHashCode + (enumC2997b42 == null ? 0 : enumC2997b42.hashCode())) * 31;
        C2729a42 c2729a42 = this.c;
        int iQ = AbstractC0707Gu0.q(this.e, AbstractC1258Mc0.g(this.d, (iHashCode2 + (c2729a42 == null ? 0 : c2729a42.hashCode())) * 31, 31), 31);
        Bitmap bitmap = this.f;
        int iHashCode3 = (iQ + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str = this.g;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        EnumC2997b42 enumC2997b43 = this.h;
        int iHashCode5 = (iHashCode4 + (enumC2997b43 == null ? 0 : enumC2997b43.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelfieUi(phase=");
        sb.append(this.a);
        sb.append(", problem=");
        sb.append(this.b);
        sb.append(", face=");
        sb.append(this.c);
        sb.append(", holdProgress=");
        sb.append(this.d);
        sb.append(", countdown=");
        sb.append(this.e);
        sb.append(", shot=");
        sb.append(this.f);
        sb.append(", path=");
        sb.append(this.g);
        sb.append(", timeoutWhy=");
        sb.append(this.h);
        sb.append(", error=");
        sb.append(this.i);
        sb.append(", cameraError=");
        return NK.h(sb, this.j, ")");
    }

    public /* synthetic */ C4335g42() {
        this(EnumC6246nC1.O, null, null, 0.0f, 0, null, null, null, null, null);
    }
}
