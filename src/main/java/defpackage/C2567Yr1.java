package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Yr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2567Yr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ C3211bs1 W;
    public final /* synthetic */ S60 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2567Yr1(InterfaceC0035Ai0 interfaceC0035Ai0, C3211bs1 c3211bs1, S60 s60, Object obj, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = interfaceC0035Ai0;
        this.W = c3211bs1;
        this.X = s60;
        this.Y = obj;
        this.Z = str;
        this.a0 = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2567Yr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2567Yr1 c2567Yr1 = new C2567Yr1(this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c2567Yr1.U = obj;
        return c2567Yr1;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0245 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0140 A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0148 A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0160 A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0164 A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x018b A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x018f A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ab A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01af A[Catch: all -> 0x0134, Exception -> 0x0138, CancellationException -> 0x013c, TRY_LEAVE, TryCatch #16 {CancellationException -> 0x013c, Exception -> 0x0138, all -> 0x0134, blocks: (B:42:0x00d5, B:44:0x00eb, B:52:0x0140, B:54:0x0148, B:55:0x0160, B:57:0x0164, B:58:0x018b, B:60:0x018f, B:61:0x01ab, B:63:0x01af), top: B:136:0x00d5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ea  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00eb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0148, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x018f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01af, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [SD0] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        ?? r3;
        C3211bs1 c3211bs1;
        Object obj2;
        String str;
        C2020Tk2 c2020Tk2;
        CancellationException cancellationException;
        String str2;
        SD0 sd0;
        long j;
        Object objS;
        Object objE;
        C3211bs1 c3211bs2;
        Object obj3;
        String str3;
        InterfaceC6955pr1 interfaceC6955pr1;
        long jLongValue;
        C3211bs1 c3211bs3;
        String str4;
        XU xu = XU.O;
        ?? r1 = this.T;
        try {
            if (r1 == 0) {
                Gg3.i(obj);
                C2020Tk2 c2020Tk2F = AbstractC5030if3.f((WU) this.U, null, 0, new C2463Xr1(this.V, this.W, this.Y, null), 3);
                try {
                    if (((Boolean) this.V.a()).booleanValue()) {
                        try {
                            C3982ek2 c3982ek2E = C3211bs1.e(this.W, "a live session has the speaker");
                            c2020Tk2F.g(null);
                            C3211bs1 c3211bs4 = this.W;
                            Object obj4 = c3211bs4.l;
                            String str5 = this.Z;
                            synchronized (obj4) {
                            }
                            return c3982ek2E;
                        } catch (CancellationException e) {
                            e = e;
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            sd0 = c2020Tk2F;
                            cancellationException = null;
                            str2 = "threw ";
                            objE = C3211bs1.e(this.W, str2.concat(e.getClass().getSimpleName()));
                            sd0.g(cancellationException);
                            c3211bs2 = this.W;
                            obj3 = c3211bs2.l;
                            str3 = this.Z;
                            synchronized (obj3) {
                                return objE;
                            }
                        } catch (Throwable th) {
                            th = th;
                            sd0 = c2020Tk2F;
                            r1 = 0;
                            r3 = sd0;
                            r3.g(r1);
                            c3211bs1 = this.W;
                            obj2 = c3211bs1.l;
                            str = this.Z;
                            synchronized (obj2) {
                                throw th;
                            }
                        }
                    }
                    long jLongValue2 = ((Number) this.W.i.a()).longValue();
                    H53 h53 = H53.V;
                    N60 n60 = this.W.b;
                    S60 s60 = this.X;
                    Object obj5 = this.Y;
                    try {
                        String str6 = this.Z;
                        this.U = c2020Tk2F;
                        this.S = jLongValue2;
                        this.T = 1;
                        j = jLongValue2;
                        c2020Tk2 = c2020Tk2F;
                        str2 = "threw ";
                        try {
                            objS = h53.s(n60, s60, obj5, str6, "neutral", 10000L, 20000L, this);
                            if (objS == xu) {
                                return xu;
                            }
                            sd0 = c2020Tk2;
                            interfaceC6955pr1 = (InterfaceC6955pr1) objS;
                            jLongValue = ((Number) this.W.i.a()).longValue() - j;
                            if (interfaceC6955pr1 instanceof C6419nr1) {
                                byte[] bArr = ((C6419nr1) interfaceC6955pr1).a.a;
                                int i = ((C6419nr1) interfaceC6955pr1).a.b;
                                objE = new C3447ck2(bArr, i);
                                this.W.f.i(this.Z, this.a0, objE);
                                this.W.j.k("TTS ok via hunter-ondevice in " + jLongValue + "ms (" + ((((long) (bArr.length / 2)) * 1000) / ((long) i)) + "ms of audio)");
                            } else if (AbstractC2894ag3.b(interfaceC6955pr1, C5615kr1.a)) {
                                objE = C3211bs1.e(this.W, "the voice was still loading after " + jLongValue + "ms");
                            } else if (interfaceC6955pr1 instanceof C5883lr1) {
                                C3211bs1.c(this.W, ((C5883lr1) interfaceC6955pr1).a.b(), ((C5883lr1) interfaceC6955pr1).a.a().c);
                                objE = new C3982ek2(((C5883lr1) interfaceC6955pr1).a.b());
                            } else if (interfaceC6955pr1 instanceof C6687or1) {
                                objE = C3211bs1.e(this.W, "the voice would not read it (latin=" + ((C6687or1) interfaceC6955pr1).a + ")");
                            } else {
                                if (interfaceC6955pr1 instanceof C6151mr1) {
                                    cancellationException = null;
                                    throw new C6288nN();
                                }
                                objE = C3211bs1.e(this.W, "ended early (" + AbstractC5868ln2.p0(60, ((C6151mr1) interfaceC6955pr1).a) + ")");
                            }
                            sd0.g(null);
                            c3211bs3 = this.W;
                            obj3 = c3211bs3.l;
                            str4 = this.Z;
                            synchronized (obj3) {
                            }
                        } catch (CancellationException e3) {
                            e = e3;
                            throw e;
                        } catch (Exception e4) {
                            e = e4;
                            cancellationException = null;
                            sd0 = c2020Tk2;
                            objE = C3211bs1.e(this.W, str2.concat(e.getClass().getSimpleName()));
                            sd0.g(cancellationException);
                            c3211bs2 = this.W;
                            obj3 = c3211bs2.l;
                            str3 = this.Z;
                            synchronized (obj3) {
                                return objE;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r1 = 0;
                            r3 = c2020Tk2;
                            r3.g(r1);
                            c3211bs1 = this.W;
                            obj2 = c3211bs1.l;
                            str = this.Z;
                            synchronized (obj2) {
                                throw th;
                            }
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        c2020Tk2 = c2020Tk2F;
                    } catch (Exception e6) {
                        e = e6;
                        c2020Tk2 = c2020Tk2F;
                        str2 = "threw ";
                    } catch (Throwable th3) {
                        th = th3;
                        c2020Tk2 = c2020Tk2F;
                    }
                } catch (CancellationException e7) {
                    e = e7;
                    c2020Tk2 = c2020Tk2F;
                } catch (Exception e8) {
                    e = e8;
                    c2020Tk2 = c2020Tk2F;
                    cancellationException = null;
                    str2 = "threw ";
                } catch (Throwable th4) {
                    th = th4;
                    c2020Tk2 = c2020Tk2F;
                    r1 = 0;
                }
                throw e;
            }
            if (r1 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = this.S;
            sd0 = (SD0) this.U;
            try {
                Gg3.i(obj);
                j = j2;
                str2 = "threw ";
                objS = obj;
                sd0 = sd0;
                try {
                    interfaceC6955pr1 = (InterfaceC6955pr1) objS;
                    jLongValue = ((Number) this.W.i.a()).longValue() - j;
                    if (interfaceC6955pr1 instanceof C6419nr1) {
                        byte[] bArr2 = ((C6419nr1) interfaceC6955pr1).a.a;
                        int i2 = ((C6419nr1) interfaceC6955pr1).a.b;
                        objE = new C3447ck2(bArr2, i2);
                        this.W.f.i(this.Z, this.a0, objE);
                        this.W.j.k("TTS ok via hunter-ondevice in " + jLongValue + "ms (" + ((((long) (bArr2.length / 2)) * 1000) / ((long) i2)) + "ms of audio)");
                    } else if (AbstractC2894ag3.b(interfaceC6955pr1, C5615kr1.a)) {
                        objE = C3211bs1.e(this.W, "the voice was still loading after " + jLongValue + "ms");
                    } else if (interfaceC6955pr1 instanceof C5883lr1) {
                        C3211bs1.c(this.W, ((C5883lr1) interfaceC6955pr1).a.b(), ((C5883lr1) interfaceC6955pr1).a.a().c);
                        objE = new C3982ek2(((C5883lr1) interfaceC6955pr1).a.b());
                    } else if (interfaceC6955pr1 instanceof C6687or1) {
                        objE = C3211bs1.e(this.W, "the voice would not read it (latin=" + ((C6687or1) interfaceC6955pr1).a + ")");
                    } else {
                        if (interfaceC6955pr1 instanceof C6151mr1) {
                            cancellationException = null;
                            try {
                                throw new C6288nN();
                            } catch (CancellationException e9) {
                                throw e9;
                            } catch (Exception e10) {
                                e = e10;
                                objE = C3211bs1.e(this.W, str2.concat(e.getClass().getSimpleName()));
                                sd0.g(cancellationException);
                                c3211bs2 = this.W;
                                obj3 = c3211bs2.l;
                                str3 = this.Z;
                                synchronized (obj3) {
                                    return objE;
                                }
                            }
                        }
                        objE = C3211bs1.e(this.W, "ended early (" + AbstractC5868ln2.p0(60, ((C6151mr1) interfaceC6955pr1).a) + ")");
                    }
                    sd0.g(null);
                    c3211bs3 = this.W;
                    obj3 = c3211bs3.l;
                    str4 = this.Z;
                    synchronized (obj3) {
                    }
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Exception e12) {
                    e = e12;
                    cancellationException = null;
                } catch (Throwable th5) {
                    th = th5;
                    r1 = 0;
                    r3 = sd0;
                    r3.g(r1);
                    c3211bs1 = this.W;
                    obj2 = c3211bs1.l;
                    str = this.Z;
                    synchronized (obj2) {
                        throw th;
                    }
                }
            } catch (CancellationException e13) {
                e = e13;
                throw e;
            } catch (Exception e14) {
                e = e14;
                cancellationException = null;
                str2 = "threw ";
                objE = C3211bs1.e(this.W, str2.concat(e.getClass().getSimpleName()));
                sd0.g(cancellationException);
                c3211bs2 = this.W;
                obj3 = c3211bs2.l;
                str3 = this.Z;
                synchronized (obj3) {
                    return objE;
                }
            } catch (Throwable th6) {
                th = th6;
                r1 = 0;
                r3 = sd0;
                r3.g(r1);
                c3211bs1 = this.W;
                obj2 = c3211bs1.l;
                str = this.Z;
                synchronized (obj2) {
                }
                throw th;
            }
            return objE;
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
