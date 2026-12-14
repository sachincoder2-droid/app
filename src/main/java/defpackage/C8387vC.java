package defpackage;

import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: renamed from: vC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8387vC {
    public final int[] a;
    public final int[] b;
    public final boolean[] c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public C8387vC(int[] iArr, int[] iArr2, boolean[] zArr, int i, boolean z, int i2, int i3, int i4) {
        this.a = iArr;
        this.b = iArr2;
        this.c = zArr;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public final String a() {
        String strJ;
        StringBuilder sb = new StringBuilder("carrom1 turn=");
        sb.append(this.f);
        sb.append(" win=");
        int i = this.g;
        sb.append(i >= 0 ? String.valueOf(i) : "-");
        sb.append(" queen=");
        boolean[] zArr = this.c;
        if (zArr[18]) {
            strJ = "b";
        } else {
            boolean z = this.e;
            int i2 = this.d;
            strJ = z ? AbstractC6494o8.j("c", i2) : AbstractC6494o8.j("p", i2);
        }
        sb.append(strJ);
        for (int i3 = 0; i3 < 19; i3++) {
            sb.append(' ');
            sb.append(i3);
            sb.append('=');
            if (zArr[i3]) {
                sb.append(this.a[i3]);
                sb.append(',');
                sb.append(this.b[i3]);
            } else {
                sb.append('-');
            }
        }
        return sb.toString();
    }

    public final boolean b() {
        return this.g >= 0;
    }

    public final String c() {
        List list = C4906iC.a;
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(a().getBytes(SD.a));
        StringBuilder sb = new StringBuilder(16);
        int iE = 0;
        while (iE < 8) {
            byte b = bArrDigest[iE];
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            iE = AbstractC3708dj.e("0123456789abcdef", b & 15, sb, iE, 1);
        }
        return sb.toString();
    }

    public final int d(int i) {
        int i2 = 0;
        int i3 = i == 0 ? 0 : 9;
        int i4 = i3 + 9;
        while (i3 < i4) {
            if (!this.c[i3]) {
                i2++;
            }
            i3++;
        }
        return i2;
    }

    public final boolean e(int i) {
        return (this.c[18] || this.e || this.d != i) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8387vC) {
            C8387vC c8387vC = (C8387vC) obj;
            if (c8387vC.a().equals(a()) && c8387vC.h == this.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
