package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: pC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6782pC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7551s50 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6782pC1(C7551s50 c7551s50, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7551s50;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6782pC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6782pC1 c6782pC1 = new C6782pC1(this.U, this.V, interfaceC4174fU);
        c6782pC1.T = obj;
        return c6782pC1;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c8 A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6 A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6 A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0172 A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0178 A[Catch: Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #4 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:6:0x0015, B:24:0x0071, B:26:0x007f, B:28:0x0091, B:36:0x00b2, B:38:0x00c8, B:42:0x00e1, B:44:0x00ea, B:43:0x00e6, B:45:0x00f6, B:48:0x00ff, B:53:0x0121, B:56:0x0128, B:58:0x0130, B:60:0x013b, B:64:0x0154, B:66:0x015d, B:65:0x0159, B:67:0x0168, B:52:0x011b, B:68:0x016e, B:70:0x0172, B:71:0x0178, B:75:0x017f, B:77:0x018a, B:78:0x0195, B:79:0x019a, B:30:0x009d, B:32:0x00a1, B:34:0x00ac, B:35:0x00b1, B:15:0x002e, B:17:0x003c, B:19:0x0044, B:21:0x0055, B:80:0x019b, B:82:0x019f, B:84:0x01aa, B:85:0x01af), top: B:94:0x000d }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        S60 s60;
        InterfaceC8830wr1 interfaceC8830wr1T;
        Object nu1;
        Object obj2;
        Long l;
        long jLongValue;
        XU xu = XU.O;
        int i = this.S;
        EnumC0616Fx1 enumC0616Fx1 = EnumC0616Fx1.O;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                InterfaceC0096Ax1 interfaceC0096Ax1A = C4545gr1.a(C4545gr1.a, this.U.O);
                if (!(interfaceC0096Ax1A instanceof C9658zx1)) {
                    if (interfaceC0096Ax1A instanceof C9390yx1) {
                        return C7551s50.b(this.U, ((C9390yx1) interfaceC0096Ax1A).a);
                    }
                    throw new C6288nN();
                }
                s60 = ((C9658zx1) interfaceC0096Ax1A).a;
                if (s60 instanceof R60) {
                    C7833t8 c7833t8 = C7833t8.a;
                    if (C7833t8.d.a(((R60) s60).a.a) != enumC0616Fx1) {
                        long jC = AbstractC9316yf3.c(this.V, 1L);
                        C6514oC1 c6514oC1 = new C6514oC1(this.U, this.V, null);
                        this.T = wu;
                        this.S = 1;
                        if (AbstractC6885pb3.q(jC, c6514oC1, this) == xu) {
                            return xu;
                        }
                    }
                }
                interfaceC8830wr1T = C8770wd3.T(this.U.O, s60.b(), C8770wd3.z(s60));
                if (interfaceC8830wr1T instanceof C8562vr1) {
                    double d = ((C8562vr1) interfaceC8830wr1T).a;
                    C7345rJ1 c7345rJ1 = C7345rJ1.a;
                    Long l2 = new Long(C7345rJ1.k);
                    l = l2.longValue() > 0 ? l2 : null;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = ((C8562vr1) interfaceC8830wr1T).c;
                    }
                    return new C2563Yq1(s60, new C6396nl2(d, jLongValue));
                }
                if (!(interfaceC8830wr1T instanceof C8026tr1)) {
                    if (interfaceC8830wr1T instanceof C8294ur1) {
                        return new C2459Xq1(1800000L, "speed_too_slow");
                    }
                    if (!(interfaceC8830wr1T instanceof C7758sr1) && interfaceC8830wr1T != null) {
                        throw new C6288nN();
                    }
                    C7551s50 c7551s50 = this.U;
                    try {
                        C0696Gr1 c0696Gr1 = C0696Gr1.a;
                        C0696Gr1.d(60000L, c7551s50.O, "standby");
                    } catch (Throwable unused) {
                    }
                    return new C2459Xq1(300000L, "speed_not_checked");
                }
                try {
                    nu1 = Boolean.valueOf(this.U.O.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                obj2 = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                if (((Boolean) nu1).booleanValue() || ((C8026tr1) interfaceC8830wr1T).a > 2.0d) {
                    return new C2459Xq1(1800000L, "speed_too_slow");
                }
                double d2 = ((C8026tr1) interfaceC8830wr1T).a;
                C7345rJ1 c7345rJ2 = C7345rJ1.a;
                Long l3 = new Long(C7345rJ1.k);
                l = l3.longValue() > 0 ? l3 : null;
                return new C2563Yq1(s60, new C6396nl2(d2, l != null ? l.longValue() : ((C8026tr1) interfaceC8830wr1T).c));
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            InterfaceC0096Ax1 interfaceC0096Ax1A2 = C4545gr1.a(C4545gr1.a, this.U.O);
            if (!(interfaceC0096Ax1A2 instanceof C9658zx1)) {
                if (interfaceC0096Ax1A2 instanceof C9390yx1) {
                    return C7551s50.b(this.U, ((C9390yx1) interfaceC0096Ax1A2).a);
                }
                throw new C6288nN();
            }
            s60 = ((C9658zx1) interfaceC0096Ax1A2).a;
            C7833t8 c7833t9 = C7833t8.a;
            EnumC0616Fx1 enumC0616Fx1A = C7833t8.d.a(s60.b());
            if (enumC0616Fx1A != enumC0616Fx1) {
                return C7551s50.b(this.U, new C1419Nq1(enumC0616Fx1A));
            }
            interfaceC8830wr1T = C8770wd3.T(this.U.O, s60.b(), C8770wd3.z(s60));
            if (interfaceC8830wr1T instanceof C8562vr1) {
                double d3 = ((C8562vr1) interfaceC8830wr1T).a;
                C7345rJ1 c7345rJ3 = C7345rJ1.a;
                Long l4 = new Long(C7345rJ1.k);
                if (l4.longValue() > 0) {
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = ((C8562vr1) interfaceC8830wr1T).c;
                }
                return new C2563Yq1(s60, new C6396nl2(d3, jLongValue));
            }
            if (!(interfaceC8830wr1T instanceof C8026tr1)) {
                nu1 = Boolean.valueOf(this.U.O.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
                obj2 = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                if (((Boolean) nu1).booleanValue()) {
                }
                return new C2459Xq1(1800000L, "speed_too_slow");
            }
            if (interfaceC8830wr1T instanceof C8294ur1) {
                return new C2459Xq1(1800000L, "speed_too_slow");
            }
            if (!(interfaceC8830wr1T instanceof C7758sr1)) {
                throw new C6288nN();
            }
            C7551s50 c7551s51 = this.U;
            C0696Gr1 c0696Gr2 = C0696Gr1.a;
            C0696Gr1.d(60000L, c7551s51.O, "standby");
            return new C2459Xq1(300000L, "speed_not_checked");
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new C2459Xq1(60000L, "gate threw ".concat(e2.getClass().getSimpleName()));
        }
    }
}
