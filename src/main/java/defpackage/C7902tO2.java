package defpackage;

/* JADX INFO: renamed from: tO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7902tO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ AO2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7902tO2(AO2 ao2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ao2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7902tO2 c7902tO2 = (C7902tO2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7902tO2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7902tO2 c7902tO2 = new C7902tO2(this.T, interfaceC4174fU);
        c7902tO2.S = obj;
        return c7902tO2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:38:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        int i;
        int i2;
        C7416rb c7416rbH;
        SV2 sv2;
        String str;
        String strD;
        String str2;
        Gg3.i(obj);
        try {
            nu1 = Ig3.e(this.T.a);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        SV2 sv3 = (SV2) nu1;
        LW1 lw1 = new LW1(sv3 == null ? new SV2() : sv3, 3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        SV2 sv4 = (SV2) lw1.P;
        if (sv4.a) {
            long j = sv4.b;
            if (jCurrentTimeMillis < j) {
                i = 0;
                lw1.P = LW1.y(lw1, sv4, jCurrentTimeMillis, 0, 0, 0, null, 60);
                c7416rbH = null;
                i2 = 2;
            } else {
                i = 0;
                int i3 = sv4.c - 1;
                i2 = 2;
                long jI = 259200000 << AbstractC9316yf3.i(i3, 0, 2);
                long j2 = jCurrentTimeMillis - j;
                if (j2 >= jI) {
                    StringBuilder sbA = AbstractC2868ab2.a(j2 / 3600000, "after_h=", " ttl_h=");
                    sbA.append(jI / 3600000);
                    c7416rbH = lw1.H("reprobe", sbA.toString());
                }
            }
            this.T.K2 = lw1;
            this.T.Y3 = true;
            if (c7416rbH != null) {
                this.T.getClass();
                AO2.N0(AO2.T0(c7416rbH, Float.NaN));
                try {
                    this.T.a.getApplicationContext().getSharedPreferences("maya_barge_words_only", i).edit().putString("state", C0715Gw0.c((SV2) lw1.P)).apply();
                } catch (Throwable unused) {
                }
            }
            sv2 = (SV2) lw1.P;
            AO2 ao2 = this.T;
            if (sv2.a) {
                str = "on";
            } else {
                str = "off";
            }
            int i4 = sv2.c;
            int i5 = sv2.d;
            int i6 = 10 << AbstractC9316yf3.i(i4 - 1, i, i2);
            int size = sv2.g.size();
            if (sv2.a) {
                strD = AbstractC6079mb1.d((jCurrentTimeMillis - sv2.b) / 3600000, " since_h=");
            } else {
                strD = "";
            }
            if (sv3 == null) {
                str2 = "none";
            } else {
                str2 = "1";
            }
            StringBuilder sbL = AbstractC1329Mu.l("BARGE words_only state=", i4, str, " entries=", " clean=");
            AbstractC0094Ax.x(sbL, i5, " need=", i6, " window=");
            sbL.append(size);
            sbL.append(strD);
            sbL.append(" stored=");
            sbL.append(str2);
            String string = sbL.toString();
            ao2.getClass();
            AO2.N0(string);
            return UG2.a;
        }
        i = 0;
        i2 = 2;
        c7416rbH = null;
        this.T.K2 = lw1;
        this.T.Y3 = true;
        if (c7416rbH != null) {
            this.T.getClass();
            AO2.N0(AO2.T0(c7416rbH, Float.NaN));
            this.T.a.getApplicationContext().getSharedPreferences("maya_barge_words_only", i).edit().putString("state", C0715Gw0.c((SV2) lw1.P)).apply();
        }
        sv2 = (SV2) lw1.P;
        AO2 ao3 = this.T;
        if (sv2.a) {
            str = "on";
        } else {
            str = "off";
        }
        int i7 = sv2.c;
        int i8 = sv2.d;
        int i9 = 10 << AbstractC9316yf3.i(i7 - 1, i, i2);
        int size2 = sv2.g.size();
        if (sv2.a) {
            strD = AbstractC6079mb1.d((jCurrentTimeMillis - sv2.b) / 3600000, " since_h=");
        } else {
            strD = "";
        }
        if (sv3 == null) {
            str2 = "none";
        } else {
            str2 = "1";
        }
        StringBuilder sbL2 = AbstractC1329Mu.l("BARGE words_only state=", i7, str, " entries=", " clean=");
        AbstractC0094Ax.x(sbL2, i8, " need=", i9, " window=");
        sbL2.append(size2);
        sbL2.append(strD);
        sbL2.append(" stored=");
        sbL2.append(str2);
        String string2 = sbL2.toString();
        ao3.getClass();
        AO2.N0(string2);
        return UG2.a;
    }
}
