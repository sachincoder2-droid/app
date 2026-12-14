package defpackage;

import java.nio.charset.Charset;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class AS2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AS2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AS2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AS2(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00da A[Catch: all -> 0x0063, TryCatch #2 {all -> 0x0063, blocks: (B:16:0x004f, B:18:0x0055, B:25:0x0067, B:30:0x0076, B:32:0x007c, B:34:0x0084, B:36:0x008d, B:41:0x00a0, B:44:0x00a8, B:46:0x00bb, B:49:0x00c1, B:51:0x00d2, B:54:0x00dc, B:58:0x00eb, B:59:0x00ef, B:53:0x00da, B:62:0x0114), top: B:89:0x004f, outer: #1 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC2469Xt interfaceC2469XtW;
        Charset charsetA;
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = AbstractC7226qs0.a;
        String str = this.S;
        AbstractC6958ps0 abstractC6958ps0A = AbstractC7226qs0.a(str);
        if (abstractC6958ps0A instanceof C6154ms0) {
            return new C7650sS2(((C6154ms0) abstractC6958ps0A).a);
        }
        if (abstractC6958ps0A instanceof C5618ks0) {
            return new C7650sS2(((C5618ks0) abstractC6958ps0A).a);
        }
        if (abstractC6958ps0A instanceof C6690os0) {
            return new C8990xS2(((C6690os0) abstractC6958ps0A).a);
        }
        C5350js0 c5350js0 = null;
        try {
            GU1 gu1F = FS2.a().b(FS2.b(str)).f();
            String str2 = this.S;
            try {
                if (!gu1F.c()) {
                    C7918tS2 c7918tS2 = new C7918tS2(gu1F.R);
                    AbstractC8254uh3.a(gu1F, null);
                    return c7918tS2;
                }
                String strD = gu1F.T.d("Content-Type");
                if (strD == null) {
                    strD = null;
                }
                if (strD == null) {
                    strD = "";
                }
                if (strD.length() > 0 && !AbstractC5868ln2.x(strD, "html", true) && !AbstractC5868ln2.x(strD, "xml", true)) {
                    C8186uS2 c8186uS2 = new C8186uS2(AbstractC5868ln2.l0(strD, ';', strD));
                    AbstractC8254uh3.a(gu1F, null);
                    return c8186uS2;
                }
                C6026mO1 c6026mO1 = gu1F.U;
                if (c6026mO1 != null && (interfaceC2469XtW = c6026mO1.w()) != null) {
                    interfaceC2469XtW.v(3145729L);
                    if (interfaceC2469XtW.e().P > 3145728) {
                        C8722wS2 c8722wS2 = C8722wS2.a;
                        AbstractC8254uh3.a(gu1F, null);
                        return c8722wS2;
                    }
                    int i = (int) interfaceC2469XtW.e().P;
                    C0702Gt c0702GtE = interfaceC2469XtW.e();
                    C0432Ed1 c0432Ed1M = c6026mO1.m();
                    if (c0432Ed1M != null) {
                        Pattern pattern = C0432Ed1.d;
                        charsetA = c0432Ed1M.a(null);
                        if (charsetA == null) {
                            charsetA = SD.a;
                        }
                    } else {
                        charsetA = SD.a;
                    }
                    String strO = c0702GtE.O(c0702GtE.P, charsetA);
                    int i2 = 0;
                    for (GU1 gu1 = gu1F.X; gu1 != null && i2 < 10; gu1 = gu1.X) {
                        i2++;
                    }
                    C8454vS2 c8454vS2 = new C8454vS2(strO, new C8226uc0(gu1F.R, i, i2, System.currentTimeMillis() - jCurrentTimeMillis, str2, gu1F.O.a.i));
                    AbstractC8254uh3.a(gu1F, null);
                    return c8454vS2;
                }
                C8990xS2 c8990xS2 = new C8990xS2("khaali response");
                AbstractC8254uh3.a(gu1F, null);
                return c8990xS2;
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
            for (int i3 = 0; cause != null && i3 < 6; i3++) {
                if (cause instanceof C5350js0) {
                    c5350js0 = (C5350js0) cause;
                    break;
                }
                cause = cause.getCause();
            }
            if (c5350js0 != null) {
                return new C7650sS2(c5350js0.O);
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return new C8990xS2(message);
        }
    }
}
