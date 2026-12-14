package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public final class KA1 {
    public final String a;
    public final int b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final long i;
    public final EnumC0323Dc0 j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;

    public KA1(String str, int i, String str2, long j, String str3, String str4, String str5, int i2, long j2, EnumC0323Dc0 enumC0323Dc0, String str6, String str7, String str8, String str9, String str10, String str11, String str12, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = j;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = i2;
        this.i = j2;
        this.j = enumC0323Dc0;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = str10;
        this.p = str11;
        this.q = str12;
        this.r = j3;
        this.s = j4;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = z4;
    }

    public static KA1 a(KA1 ka1, long j, String str, String str2, int i, long j2, EnumC0323Dc0 enumC0323Dc0, String str3, String str4, String str5, String str6, String str7, long j3, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        String str8 = ka1.a;
        int i3 = ka1.b;
        String str9 = ka1.c;
        long j4 = (i2 & 8) != 0 ? ka1.d : j;
        String str10 = ka1.e;
        String str11 = (i2 & 32) != 0 ? ka1.f : str;
        String str12 = (i2 & 64) != 0 ? ka1.g : str2;
        int i4 = (i2 & 128) != 0 ? ka1.h : i;
        long j5 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? ka1.i : j2;
        EnumC0323Dc0 enumC0323Dc1 = (i2 & 512) != 0 ? ka1.j : enumC0323Dc0;
        String str13 = (i2 & 1024) != 0 ? ka1.k : str3;
        String str14 = (i2 & 2048) != 0 ? ka1.l : str4;
        String str15 = (i2 & 4096) != 0 ? ka1.m : str5;
        String str16 = (i2 & 8192) != 0 ? ka1.n : str6;
        String str17 = ka1.o;
        String str18 = ka1.p;
        String str19 = (i2 & 65536) != 0 ? ka1.q : str7;
        long j6 = ka1.r;
        long j7 = (i2 & 262144) != 0 ? ka1.s : j3;
        boolean z5 = (524288 & i2) != 0 ? ka1.t : z;
        boolean z6 = (1048576 & i2) != 0 ? ka1.u : z2;
        boolean z7 = (2097152 & i2) != 0 ? ka1.v : z3;
        boolean z8 = (i2 & 4194304) != 0 ? ka1.w : z4;
        ka1.getClass();
        return new KA1(str8, i3, str9, j4, str10, str11, str12, i4, j5, enumC0323Dc1, str13, str14, str15, str16, str17, str18, str19, j6, j7, z5, z6, z7, z8);
    }

    public final int b() {
        long j = this.d;
        if (j <= 0) {
            return 0;
        }
        return AbstractC9316yf3.i((int) ((this.i * ((long) 100)) / j), 0, 100);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KA1)) {
            return false;
        }
        KA1 ka1 = (KA1) obj;
        return AbstractC2894ag3.b(this.a, ka1.a) && this.b == ka1.b && AbstractC2894ag3.b(this.c, ka1.c) && this.d == ka1.d && AbstractC2894ag3.b(this.e, ka1.e) && AbstractC2894ag3.b(this.f, ka1.f) && AbstractC2894ag3.b(this.g, ka1.g) && this.h == ka1.h && this.i == ka1.i && this.j == ka1.j && AbstractC2894ag3.b(this.k, ka1.k) && AbstractC2894ag3.b(this.l, ka1.l) && AbstractC2894ag3.b(this.m, ka1.m) && AbstractC2894ag3.b(this.n, ka1.n) && AbstractC2894ag3.b(this.o, ka1.o) && AbstractC2894ag3.b(this.p, ka1.p) && AbstractC2894ag3.b(this.q, ka1.q) && this.r == ka1.r && this.s == ka1.s && this.t == ka1.t && this.u == ka1.u && this.v == ka1.v && this.w == ka1.w;
    }

    public final int hashCode() {
        int iB = PU1.b(this.i, AbstractC0707Gu0.j(this.h, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.d, AbstractC9355yo2.d(AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31), this.e, 31), this.f, 31), this.g, 31), 31), 31);
        EnumC0323Dc0 enumC0323Dc0 = this.j;
        return Boolean.hashCode(this.w) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.s, PU1.b(this.r, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((iB + (enumC0323Dc0 == null ? 0 : enumC0323Dc0.hashCode())) * 31, this.k, 31), this.l, 31), this.m, 31), this.n, 31), this.o, 31), this.p, 31), this.q, 31), 31), 31), 31, this.t), 31, this.u), 31, this.v);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("PcTransfer(id=");
        sb.append(this.a);
        sb.append(", dir=");
        int i = this.b;
        if (i != 1) {
            str = i != 2 ? "null" : "FROM_PC";
        } else {
            str = "TO_PC";
        }
        sb.append(str);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", size=");
        sb.append(this.d);
        sb.append(", mime=");
        sb.append(this.e);
        sb.append(", sha256=");
        sb.append(this.f);
        sb.append(", fileId=");
        sb.append(this.g);
        sb.append(", stage=");
        switch (this.h) {
            case 1:
                str2 = "PREPARING";
                break;
            case 2:
                str2 = "UPLOADING";
                break;
            case 3:
                str2 = "OFFERING";
                break;
            case 4:
                str2 = "OFFERED";
                break;
            case 5:
                str2 = "DELIVERED";
                break;
            case 6:
                str2 = "WAITING_DATA_SAVER";
                break;
            case 7:
                str2 = "DOWNLOADING";
                break;
            case 8:
                str2 = "SAVED";
                break;
            case 9:
                str2 = "FAILED";
                break;
            default:
                str2 = "null";
                break;
        }
        sb.append(str2);
        sb.append(", done=");
        sb.append(this.i);
        sb.append(", failure=");
        sb.append(this.j);
        sb.append(", detail=");
        sb.append(this.k);
        sb.append(", savedAs=");
        sb.append(this.l);
        sb.append(", where=");
        sb.append(this.m);
        sb.append(", openUri=");
        sb.append(this.n);
        sb.append(", note=");
        sb.append(this.o);
        sb.append(", source=");
        sb.append(this.p);
        sb.append(", from=");
        sb.append(this.q);
        sb.append(", startedAt=");
        sb.append(this.r);
        sb.append(", updatedAt=");
        sb.append(this.s);
        sb.append(", told=");
        sb.append(this.t);
        sb.append(", acked=");
        sb.append(this.u);
        sb.append(", hidden=");
        sb.append(this.v);
        sb.append(", force=");
        return PU1.e(sb, this.w, ")");
    }

    public /* synthetic */ KA1(String str, int i, String str2, long j, String str3, String str4, String str5, int i2, EnumC0323Dc0 enumC0323Dc0, String str6, String str7, String str8, long j2, long j3, int i3) {
        this(str, i, str2, j, str3, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5, i2, 0L, (i3 & 512) != 0 ? null : enumC0323Dc0, "", "", "", "", str6, (32768 & i3) != 0 ? "" : str7, (i3 & 65536) != 0 ? "" : str8, j2, j3, false, false, false, false);
    }
}
