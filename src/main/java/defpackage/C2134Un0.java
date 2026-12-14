package defpackage;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Un0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2134Un0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2134Un0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2134Un0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2134Un0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5911ly1 c5911ly1 = C2238Vn0.g;
        if (c5911ly1 != null) {
            boolean z = this.T;
            long jLongValue = ((Number) c5911ly1.O).longValue();
            List list = (List) c5911ly1.P;
            if (!z && System.currentTimeMillis() - jLongValue < 600000) {
                return list;
            }
        }
        try {
            C2238Vn0 c2238Vn0 = C2238Vn0.a;
            C4273fq1 c4273fq1 = (C4273fq1) C2238Vn0.b.getValue();
            KT1 kt1 = new KT1();
            kt1.f("https://getmaya.online/models/guardian/manifest.json");
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            try {
                if (!gu1F.c()) {
                    throw new IOException("HTTP " + gu1F.R);
                }
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                ArrayList arrayListA = C2342Wn0.a(strY);
                C2238Vn0.g = new C5911ly1(new Long(System.currentTimeMillis()), arrayListA);
                AbstractC8254uh3.a(gu1F, null);
                return arrayListA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (th3 instanceof CancellationException) {
                throw th3;
            }
            th3.getMessage();
            C2238Vn0 c2238Vn1 = C2238Vn0.a;
            return C2238Vn0.f(this.S);
        }
    }
}
