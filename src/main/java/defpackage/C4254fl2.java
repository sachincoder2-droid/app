package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: renamed from: fl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4254fl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC0460Ek1 S;
    public C4522gl2 T;
    public S72 U;
    public int V;
    public final /* synthetic */ C4522gl2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4254fl2(C4522gl2 c4522gl2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c4522gl2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4254fl2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4254fl2(this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:27:0x0075, B:29:0x007e, B:30:0x0088, B:33:0x009e, B:35:0x00b5, B:36:0x00be, B:38:0x00ca, B:39:0x00ce, B:41:0x00d2), top: B:50:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0088 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:27:0x0075, B:29:0x007e, B:30:0x0088, B:33:0x009e, B:35:0x00b5, B:36:0x00be, B:38:0x00ca, B:39:0x00ce, B:41:0x00d2), top: B:50:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:27:0x0075, B:29:0x007e, B:30:0x0088, B:33:0x009e, B:35:0x00b5, B:36:0x00be, B:38:0x00ca, B:39:0x00ce, B:41:0x00d2), top: B:50:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:27:0x0075, B:29:0x007e, B:30:0x0088, B:33:0x009e, B:35:0x00b5, B:36:0x00be, B:38:0x00ca, B:39:0x00ce, B:41:0x00d2), top: B:50:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:27:0x0075, B:29:0x007e, B:30:0x0088, B:33:0x009e, B:35:0x00b5, B:36:0x00be, B:38:0x00ca, B:39:0x00ce, B:41:0x00d2), top: B:50:0x0013 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C4522gl2 c4522gl2;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        S72 s72;
        String str;
        String strD;
        C3348cO0 c3348cO0;
        XU xu = XU.O;
        int i = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C4522gl2 c4522gl3 = this.W;
                C0772Hk1 c0772Hk1 = c4522gl3.j;
                this.S = c0772Hk1;
                this.T = c4522gl3;
                this.V = 1;
                if (c0772Hk1.d(this, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
                c4522gl2 = c4522gl3;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s72 = this.U;
                    c4522gl2 = this.T;
                    interfaceC0460Ek2 = this.S;
                    try {
                        Gg3.i(obj);
                        str = (String) obj;
                        if (str.length() == 0) {
                            AbstractC3806e6.c("EARS no key — platform recogniser instead");
                            c4522gl2.e = "no key";
                        } else {
                            List listI = AbstractC6820pM.i("hi-IN", "en-IN");
                            strD = s72.D("deepgram_api_key");
                            if (strD == null) {
                                strD = "";
                            }
                            c3348cO0 = new C3348cO0();
                            c3348cO0.add(new C0761Hh2(str, listI, c4522gl2, 4, false));
                            if (strD.length() > 0) {
                                c3348cO0.add(new C7038q92(5, strD, c4522gl2));
                            }
                            c4522gl2.c = AbstractC6820pM.c(c3348cO0);
                            if (!c4522gl2.d()) {
                                c4522gl2.e = "no transcriber";
                            }
                            if (c4522gl2.g) {
                                c4522gl2.b();
                            }
                        }
                        interfaceC0460Ek1 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return UG2.a;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                c4522gl2 = this.T;
                interfaceC0460Ek1 = this.S;
                Gg3.i(obj);
            }
            if (!c4522gl2.f && !c4522gl2.g) {
                c4522gl2.f = true;
                c4522gl2.h = SystemClock.elapsedRealtime();
                S72 s72D = S72.g.d(c4522gl2.a);
                Context context = c4522gl2.a;
                this.S = interfaceC0460Ek1;
                this.T = c4522gl2;
                this.U = s72D;
                this.V = 2;
                Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4790hl2(context, null), this);
                if (objH == xu) {
                    return xu;
                }
                s72 = s72D;
                obj = objH;
                interfaceC0460Ek2 = interfaceC0460Ek1;
                str = (String) obj;
                if (str.length() == 0) {
                    AbstractC3806e6.c("EARS no key — platform recogniser instead");
                    c4522gl2.e = "no key";
                } else {
                    List listI2 = AbstractC6820pM.i("hi-IN", "en-IN");
                    strD = s72.D("deepgram_api_key");
                    if (strD == null) {
                        strD = "";
                    }
                    c3348cO0 = new C3348cO0();
                    c3348cO0.add(new C0761Hh2(str, listI2, c4522gl2, 4, false));
                    if (strD.length() > 0) {
                        c3348cO0.add(new C7038q92(5, strD, c4522gl2));
                    }
                    c4522gl2.c = AbstractC6820pM.c(c3348cO0);
                    if (!c4522gl2.d()) {
                        c4522gl2.e = "no transcriber";
                    }
                    if (c4522gl2.g) {
                        c4522gl2.b();
                    }
                }
                interfaceC0460Ek1 = interfaceC0460Ek2;
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return UG2.a;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }
}
