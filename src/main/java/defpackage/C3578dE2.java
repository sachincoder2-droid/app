package defpackage;

/* JADX INFO: renamed from: dE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3578dE2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public Object T;
    public C5183jE2 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC8620w42 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C5183jE2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3578dE2(C9424z42 c9424z42, String str, C5183jE2 c5183jE2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c9424z42;
        this.Y = str;
        this.Z = c5183jE2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3578dE2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3578dE2 c3578dE2 = new C3578dE2((C9424z42) this.X, this.Y, this.Z, interfaceC4174fU);
        c3578dE2.W = obj;
        return c3578dE2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9 A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #3 {all -> 0x00f9, blocks: (B:49:0x00d0, B:52:0x00d5, B:55:0x00da, B:58:0x00e9, B:33:0x009d, B:36:0x00a3, B:32:0x0097), top: B:73:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        WU wu;
        String str;
        C5183jE2 c5183jE2;
        InterfaceC8620w42 interfaceC8620w42;
        InterfaceC8620w42 interfaceC8620w43;
        Throwable th;
        String str2;
        Object nu1;
        InterfaceC8620w42 interfaceC8620w44;
        C0029Ag2 c0029Ag2;
        String str3;
        InterfaceC8620w42 interfaceC8620w45;
        C0029Ag2 c0029Ag3;
        Throwable th2;
        Object objG;
        Object nu2;
        InterfaceC8620w42 interfaceC8620w46;
        C0029Ag2 c0029Ag4;
        C3495cw2 c3495cw2H;
        XU xu = XU.O;
        int i = this.V;
        C5911ly1 c5911ly1 = null;
        try {
            if (i == 0) {
                Gg3.i(obj);
                wu = (WU) this.W;
                this.W = wu;
                InterfaceC8620w42 interfaceC8620w47 = this.X;
                this.S = interfaceC8620w47;
                String str4 = this.Y;
                this.T = str4;
                C5183jE2 c5183jE3 = this.Z;
                this.U = c5183jE3;
                this.V = 1;
                C9424z42 c9424z42 = (C9424z42) interfaceC8620w47;
                if (c9424z42.a(this) == xu) {
                    return xu;
                }
                str = str4;
                c5183jE2 = c5183jE3;
                interfaceC8620w42 = c9424z42;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0029Ag3 = (C0029Ag2) this.T;
                        str3 = (String) this.S;
                        interfaceC8620w45 = (InterfaceC8620w42) this.W;
                        try {
                            Gg3.i(obj);
                            interfaceC8620w45 = interfaceC8620w45;
                            nu2 = (C0029Ag2) obj;
                            interfaceC8620w43 = interfaceC8620w45;
                        } catch (Throwable th3) {
                            th2 = th3;
                            try {
                                interfaceC8620w43 = interfaceC8620w45;
                                nu2 = new NU1(th2);
                            } catch (Throwable th4) {
                                th = th4;
                                interfaceC8620w43 = interfaceC8620w45;
                                ((C9424z42) interfaceC8620w43).c();
                                throw th;
                            }
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        c0029Ag4 = (C0029Ag2) nu2;
                        if (c0029Ag4 == null) {
                            c0029Ag4 = c0029Ag3;
                        }
                        c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag3.j, c0029Ag4.f, c0029Ag4.g);
                        if (c3495cw2H == null) {
                            interfaceC8620w46 = interfaceC8620w43;
                        } else {
                            c5911ly1 = new C5911ly1(str3, new C5911ly1(c0029Ag4, c3495cw2H));
                            interfaceC8620w46 = interfaceC8620w43;
                        }
                        ((C9424z42) interfaceC8620w46).c();
                        return c5911ly1;
                    }
                    c5183jE2 = this.U;
                    str2 = (String) this.T;
                    interfaceC8620w43 = (InterfaceC8620w42) this.S;
                    try {
                        Gg3.i(obj);
                        interfaceC8620w43 = interfaceC8620w43;
                        nu1 = (C0029Ag2) obj;
                        interfaceC8620w44 = interfaceC8620w43;
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            nu1 = new NU1(th);
                            interfaceC8620w44 = interfaceC8620w43;
                        } catch (Throwable th6) {
                            th = th6;
                            ((C9424z42) interfaceC8620w43).c();
                            throw th;
                        }
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    c0029Ag2 = (C0029Ag2) nu1;
                    interfaceC8620w46 = interfaceC8620w44;
                    if (c0029Ag2 != null) {
                        try {
                            C3644dV0 c3644dV0 = c5183jE2.f;
                            this.W = interfaceC8620w44;
                            this.S = str2;
                            this.T = c0029Ag2;
                            this.U = null;
                            this.V = 3;
                            objG = c3644dV0.g(str2, this);
                            if (objG == xu) {
                                return xu;
                            }
                            c0029Ag3 = c0029Ag2;
                            obj = objG;
                            str3 = str2;
                            interfaceC8620w45 = interfaceC8620w44;
                            nu2 = (C0029Ag2) obj;
                            interfaceC8620w43 = interfaceC8620w45;
                            if (nu2 instanceof NU1) {
                                nu2 = null;
                            }
                            c0029Ag4 = (C0029Ag2) nu2;
                            if (c0029Ag4 == null) {
                                c0029Ag4 = c0029Ag3;
                            }
                            c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag3.j, c0029Ag4.f, c0029Ag4.g);
                            if (c3495cw2H == null) {
                                interfaceC8620w46 = interfaceC8620w43;
                            } else {
                                c5911ly1 = new C5911ly1(str3, new C5911ly1(c0029Ag4, c3495cw2H));
                                interfaceC8620w46 = interfaceC8620w43;
                            }
                        } catch (Throwable th7) {
                            str3 = str2;
                            interfaceC8620w45 = interfaceC8620w44;
                            c0029Ag3 = c0029Ag2;
                            th2 = th7;
                            interfaceC8620w43 = interfaceC8620w45;
                            nu2 = new NU1(th2);
                        }
                    }
                    ((C9424z42) interfaceC8620w46).c();
                    return c5911ly1;
                }
                c5183jE2 = this.U;
                str = (String) this.T;
                InterfaceC8620w42 interfaceC8620w48 = (InterfaceC8620w42) this.S;
                wu = (WU) this.W;
                Gg3.i(obj);
                interfaceC8620w42 = interfaceC8620w48;
            }
            C3644dV0 c3644dV1 = c5183jE2.f;
            this.W = wu;
            this.S = interfaceC8620w42;
            this.T = str;
            this.U = c5183jE2;
            this.V = 2;
            Object objD = c3644dV1.d(str, "6mo", this);
            if (objD == xu) {
                return xu;
            }
            String str5 = str;
            interfaceC8620w43 = interfaceC8620w42;
            obj = objD;
            str2 = str5;
            nu1 = (C0029Ag2) obj;
            interfaceC8620w44 = interfaceC8620w43;
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            c0029Ag2 = (C0029Ag2) nu1;
            interfaceC8620w46 = interfaceC8620w44;
            if (c0029Ag2 != null) {
                C3644dV0 c3644dV2 = c5183jE2.f;
                this.W = interfaceC8620w44;
                this.S = str2;
                this.T = c0029Ag2;
                this.U = null;
                this.V = 3;
                objG = c3644dV2.g(str2, this);
                if (objG == xu) {
                    return xu;
                }
                c0029Ag3 = c0029Ag2;
                obj = objG;
                str3 = str2;
                interfaceC8620w45 = interfaceC8620w44;
                nu2 = (C0029Ag2) obj;
                interfaceC8620w43 = interfaceC8620w45;
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                c0029Ag4 = (C0029Ag2) nu2;
                if (c0029Ag4 == null) {
                    c0029Ag4 = c0029Ag3;
                }
                c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag3.j, c0029Ag4.f, c0029Ag4.g);
                if (c3495cw2H == null) {
                    interfaceC8620w46 = interfaceC8620w43;
                } else {
                    c5911ly1 = new C5911ly1(str3, new C5911ly1(c0029Ag4, c3495cw2H));
                    interfaceC8620w46 = interfaceC8620w43;
                }
            }
            ((C9424z42) interfaceC8620w46).c();
            return c5911ly1;
        } catch (Throwable th8) {
            String str6 = str;
            interfaceC8620w43 = interfaceC8620w42;
            th = th8;
            str2 = str6;
            nu1 = new NU1(th);
            interfaceC8620w44 = interfaceC8620w43;
        }
    }
}
