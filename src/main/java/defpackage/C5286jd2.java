package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: jd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5286jd2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final String l;
    public final List m;
    public final Boolean n;
    public final long o;

    public /* synthetic */ C5286jd2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i, boolean z2, String str9, ArrayList arrayList, int i2) {
        this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, str6, (i2 & 64) != 0 ? "esp32" : str7, str8, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z, i, (i2 & 1024) != 0 ? false : z2, (i2 & 2048) != 0 ? "" : str9, arrayList, null, 0L);
    }

    public static C5286jd2 a(C5286jd2 c5286jd2, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, boolean z2, String str7, List list, Boolean bool, long j, int i2) {
        String str8 = c5286jd2.a;
        String str9 = (i2 & 2) != 0 ? c5286jd2.b : str;
        String str10 = (i2 & 4) != 0 ? c5286jd2.c : str2;
        String str11 = (i2 & 8) != 0 ? c5286jd2.d : str3;
        String str12 = (i2 & 16) != 0 ? c5286jd2.e : str4;
        String str13 = (i2 & 32) != 0 ? c5286jd2.f : str5;
        String str14 = c5286jd2.g;
        String str15 = (i2 & 128) != 0 ? c5286jd2.h : str6;
        boolean z3 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c5286jd2.i : z;
        int i3 = (i2 & 512) != 0 ? c5286jd2.j : i;
        boolean z4 = (i2 & 1024) != 0 ? c5286jd2.k : z2;
        String str16 = (i2 & 2048) != 0 ? c5286jd2.l : str7;
        List list2 = (i2 & 4096) != 0 ? c5286jd2.m : list;
        Boolean bool2 = (i2 & 8192) != 0 ? c5286jd2.n : bool;
        long j2 = (i2 & 16384) != 0 ? c5286jd2.o : j;
        c5286jd2.getClass();
        return new C5286jd2(str8, str9, str10, str11, str12, str13, str14, str15, z3, i3, z4, str16, list2, bool2, j2);
    }

    public final String b() {
        String str = this.c;
        if (AbstractC8011tn2.o(str)) {
            str = this.b;
        }
        return AbstractC8011tn2.o(str) ? this.a : str;
    }

    public final boolean c() {
        return (AbstractC8011tn2.o(this.h) ^ true) && !this.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c3, code lost:
    
        if (r1 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d() {
        /*
            r11 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = r11.h
            boolean r2 = defpackage.AbstractC8011tn2.o(r2)
            r2 = r2 ^ r1
            boolean r3 = r11.i
            if (r3 == 0) goto L10
            r1 = 2
            goto Lc7
        L10:
            if (r2 == 0) goto L14
            goto Lc7
        L14:
            r2 = 3
            int r3 = r11.j
            if (r3 < r2) goto L1c
        L19:
            r1 = r2
            goto Lc7
        L1c:
            r4 = 4
            if (r1 > r3) goto L24
            if (r3 >= r2) goto L24
        L21:
            r1 = r4
            goto Lc7
        L24:
            java.lang.String r3 = r11.f
            java.lang.CharSequence r3 = defpackage.AbstractC5868ln2.s0(r3)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "v"
            java.lang.String r3 = defpackage.AbstractC5868ln2.X(r5, r3)
            java.lang.String r5 = "V"
            java.lang.String r3 = defpackage.AbstractC5868ln2.X(r5, r3)
            char[] r5 = new char[r1]
            r6 = 46
            r5[r0] = r6
            r6 = 6
            java.util.List r3 = defpackage.AbstractC5868ln2.d0(r3, r5, r0, r6)
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r7 = defpackage.AbstractC7088qM.r(r3, r6)
            r5.<init>(r7)
            java.util.Iterator r3 = r3.iterator()
        L55:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L81
            java.lang.Object r7 = r3.next()
            java.lang.String r7 = (java.lang.String) r7
            int r8 = r7.length()
            r9 = r0
        L66:
            if (r9 >= r8) goto L79
            char r10 = r7.charAt(r9)
            boolean r10 = java.lang.Character.isDigit(r10)
            if (r10 != 0) goto L77
            java.lang.String r7 = r7.substring(r0, r9)
            goto L79
        L77:
            int r9 = r9 + r1
            goto L66
        L79:
            java.lang.Integer r7 = defpackage.AbstractC7743sn2.j(r6, r7)
            r5.add(r7)
            goto L55
        L81:
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto La5
            java.lang.Object r3 = r5.get(r0)
            if (r3 != 0) goto L8e
            goto La5
        L8e:
            int[] r3 = new int[r2]
            r6 = r0
        L91:
            if (r6 >= r2) goto La6
            java.lang.Object r7 = defpackage.AbstractC6552oM.L(r6, r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto La0
            int r7 = r7.intValue()
            goto La1
        La0:
            r7 = r0
        La1:
            r3[r6] = r7
            int r6 = r6 + r1
            goto L91
        La5:
            r3 = 0
        La6:
            if (r3 != 0) goto La9
            goto Lc3
        La9:
            r5 = 5
            int[] r5 = new int[]{r1, r5, r0}
            r6 = r0
        Laf:
            if (r6 >= r2) goto Lbe
            r7 = r3[r6]
            r8 = r5[r6]
            if (r7 == r8) goto Lbc
            int r3 = defpackage.AbstractC2894ag3.c(r7, r8)
            goto Lbf
        Lbc:
            int r6 = r6 + r1
            goto Laf
        Lbe:
            r3 = r0
        Lbf:
            if (r3 < 0) goto Lc2
            r0 = r1
        Lc2:
            r1 = r0
        Lc3:
            if (r1 == 0) goto L21
            goto L19
        Lc7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5286jd2.d():int");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5286jd2)) {
            return false;
        }
        C5286jd2 c5286jd2 = (C5286jd2) obj;
        return AbstractC2894ag3.b(this.a, c5286jd2.a) && AbstractC2894ag3.b(this.b, c5286jd2.b) && AbstractC2894ag3.b(this.c, c5286jd2.c) && AbstractC2894ag3.b(this.d, c5286jd2.d) && AbstractC2894ag3.b(this.e, c5286jd2.e) && AbstractC2894ag3.b(this.f, c5286jd2.f) && AbstractC2894ag3.b(this.g, c5286jd2.g) && AbstractC2894ag3.b(this.h, c5286jd2.h) && this.i == c5286jd2.i && this.j == c5286jd2.j && this.k == c5286jd2.k && AbstractC2894ag3.b(this.l, c5286jd2.l) && AbstractC2894ag3.b(this.m, c5286jd2.m) && AbstractC2894ag3.b(this.n, c5286jd2.n) && this.o == c5286jd2.o;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.m, AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.j, AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), 31, this.i), 31), 31, this.k), this.l, 31), 31);
        Boolean bool = this.n;
        return Long.hashCode(this.o) + ((iE + (bool == null ? 0 : bool.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartDevice(deviceId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", customName=");
        sb.append(this.c);
        sb.append(", room=");
        sb.append(this.d);
        sb.append(", lastKnownIp=");
        sb.append(this.e);
        sb.append(", firmware=");
        sb.append(this.f);
        sb.append(", model=");
        sb.append(this.g);
        sb.append(", accessKey=");
        sb.append(this.h);
        sb.append(", keyRefused=");
        sb.append(this.i);
        sb.append(", protocol=");
        sb.append(this.j);
        sb.append(", passwordDefault=");
        sb.append(this.k);
        sb.append(", bleAddress=");
        sb.append(this.l);
        sb.append(", channels=");
        sb.append(this.m);
        sb.append(", genuine=");
        sb.append(this.n);
        sb.append(", genuineCheckedAt=");
        return AbstractC3708dj.i(this.o, ")", sb);
    }

    public C5286jd2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, int i, boolean z2, String str9, List list, Boolean bool, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = z;
        this.j = i;
        this.k = z2;
        this.l = str9;
        this.m = list;
        this.n = bool;
        this.o = j;
    }
}
