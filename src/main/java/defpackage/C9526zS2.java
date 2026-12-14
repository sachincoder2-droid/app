package defpackage;

import java.util.List;

/* JADX INFO: renamed from: zS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9526zS2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9526zS2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9526zS2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9526zS2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object c7115qS2;
        InterfaceC2469Xt interfaceC2469XtW;
        Gg3.i(obj);
        List list = AbstractC7226qs0.a;
        String str = this.S;
        AbstractC6958ps0 abstractC6958ps0A = AbstractC7226qs0.a(str);
        if (abstractC6958ps0A instanceof C6154ms0) {
            return new C6311nS2(((C6154ms0) abstractC6958ps0A).a);
        }
        if (abstractC6958ps0A instanceof C5618ks0) {
            return new C6311nS2(((C5618ks0) abstractC6958ps0A).a);
        }
        if (abstractC6958ps0A instanceof C6690os0) {
            return new C7115qS2(((C6690os0) abstractC6958ps0A).a);
        }
        C5350js0 c5350js0 = null;
        try {
            GU1 gu1F = FS2.a().b(FS2.b(str)).f();
            try {
                if (!gu1F.c()) {
                    C6579oS2 c6579oS2 = new C6579oS2(gu1F.R);
                    AbstractC8254uh3.a(gu1F, null);
                    return c6579oS2;
                }
                C6026mO1 c6026mO1 = gu1F.U;
                if (c6026mO1 != null && (interfaceC2469XtW = c6026mO1.w()) != null) {
                    interfaceC2469XtW.v(524289L);
                    boolean z = interfaceC2469XtW.e().P > 524288;
                    C0702Gt c0702GtE = interfaceC2469XtW.e();
                    String strP0 = AbstractC5868ln2.p0(524288, c0702GtE.O(c0702GtE.P, SD.a));
                    String strD = gu1F.T.d("Content-Type");
                    if (strD == null) {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = "";
                    }
                    c7115qS2 = new C6847pS2(strP0, AbstractC5868ln2.s0(AbstractC5868ln2.l0(strD, ';', strD)).toString(), z);
                    AbstractC8254uh3.a(gu1F, null);
                    return c7115qS2;
                }
                C7115qS2 c7115qS3 = new C7115qS2("khaali response");
                AbstractC8254uh3.a(gu1F, null);
                return c7115qS3;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            List list2 = AbstractC7226qs0.a;
            Throwable cause = e;
            for (int i = 0; cause != null && i < 6; i++) {
                if (cause instanceof C5350js0) {
                    c5350js0 = (C5350js0) cause;
                    break;
                }
                cause = cause.getCause();
            }
            if (c5350js0 != null) {
                return new C6311nS2(c5350js0.O);
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            c7115qS2 = new C7115qS2(message);
        }
    }
}
