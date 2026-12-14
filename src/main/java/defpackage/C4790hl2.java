package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: hl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4790hl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4790hl2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4790hl2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4790hl2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String strF = S72.g.d(this.S).f();
        if (strF.length() > 0) {
            return strF;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = AbstractC9162y53.b;
        if (str.length() > 0 && jCurrentTimeMillis - AbstractC9162y53.c < 300000) {
            return str;
        }
        AbstractC8380vA0 abstractC8380vA0P = C8648wA0.p(1, 300000L);
        if (abstractC8380vA0P instanceof C8112uA0) {
            C8112uA0 c8112uA0 = (C8112uA0) abstractC8380vA0P;
            AbstractC9162y53.b = c8112uA0.a;
            AbstractC9162y53.c = jCurrentTimeMillis;
            return c8112uA0.a;
        }
        if (!(abstractC8380vA0P instanceof C7844tA0)) {
            throw new C6288nN();
        }
        File file = AbstractC3806e6.a;
        C7844tA0 c7844tA0 = (C7844tA0) abstractC8380vA0P;
        String str2 = c7844tA0.a;
        String str3 = c7844tA0.b;
        if (str3.length() == 0) {
            str3 = "(no reason given)";
        }
        AbstractC3806e6.c("TTS no key — relay " + str2 + " " + ((Object) str3));
        return "";
    }
}
